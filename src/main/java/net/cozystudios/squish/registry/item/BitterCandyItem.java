package net.cozystudios.squish.registry.item;

import net.cozystudios.squish.registry.entity.BabyCreeperEntity;
import net.cozystudios.squish.registry.entity.BabyWitherEntity;
import net.cozystudios.squish.registry.entity.companion.FlyingCompanionEntity;
import net.cozystudios.squish.registry.entity.BabyEndermanEntity;
import net.cozystudios.squish.registry.entity.BabyIronGolemEntity;
import net.cozystudios.squish.registry.entity.BabySkeletonEntity;
import net.cozystudios.squish.registry.entity.BabyWardenEntity;
import net.cozystudios.squish.util.CandyTargeting;
import net.cozystudios.squish.util.MobSwap;
import net.cozystudios.squish.util.SquishBabies;
import net.cozystudios.squish.util.Squishable;
import net.cozystudios.squish.util.WardenHeart;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.mob.SkeletonEntity;
import net.minecraft.entity.passive.AnimalEntity;
import net.minecraft.entity.passive.IronGolemEntity;
import net.minecraft.entity.passive.TameableEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.TypedActionResult;
import net.minecraft.world.World;
import org.jetbrains.annotations.Nullable;

public class BitterCandyItem extends SquishBaseItem {
    public BitterCandyItem(Settings settings) {
        super(settings);
    }

    @Override
    public ItemStack finishUsing(ItemStack stack, World world, LivingEntity user) {
        if (!world.isClient && user instanceof PlayerEntity player) {
            player.addStatusEffect(new StatusEffectInstance(StatusEffects.NAUSEA, 100, 0));
            player.addStatusEffect(new StatusEffectInstance(StatusEffects.INSTANT_DAMAGE, 1, 0));
        }
        return super.finishUsing(stack, world, user);
    }

    @Override
    public TypedActionResult<ItemStack> use(World world, PlayerEntity user, Hand hand) {
        ItemStack stack = user.getStackInHand(hand);

        if (!user.isSneaking()) {
            user.setCurrentHand(hand);
            return TypedActionResult.consume(stack);
        }

        if (world.isClient) {
            return TypedActionResult.pass(stack);
        }

        LivingEntity closest = CandyTargeting.find(user, e -> e instanceof Squishable s && s.squish$isSquished() || SquishBabies.isBaby(e));
        if (closest != null) {
            ActionResult result = applyUnsquish(user, closest, stack);
            if (result.isAccepted()) {
                return TypedActionResult.success(stack);
            }
        }

        return TypedActionResult.pass(stack);
    }

    @Override
    public ActionResult useOnEntity(ItemStack stack, PlayerEntity user, LivingEntity entity, Hand hand) {
        if (!user.isSneaking()) {
            return ActionResult.PASS;
        }

        ActionResult result = applyUnsquish(user, entity, stack);
        return (result == ActionResult.SUCCESS || result == ActionResult.FAIL) ? ActionResult.SUCCESS : ActionResult.PASS;
    }

    private ActionResult applyUnsquish(PlayerEntity user, LivingEntity entity, ItemStack stack) {
        if (user.isSpectator() || !entity.isAlive()) return ActionResult.PASS;

        World world = user.getWorld();

        if (entity instanceof BabyWardenEntity babyWarden) {
            if (babyWarden.isEmerging() || babyWarden.isTamed() && !babyWarden.isOwner(user)) return ActionResult.PASS;

            if (!world.isClient) {
                WardenHeart.drop(babyWarden);
                babyWarden.discard();

                playUnsquishEffects(world, babyWarden.getX(), babyWarden.getY(), babyWarden.getZ());
                world.playSound(null, babyWarden.getX(), babyWarden.getY(), babyWarden.getZ(),
                        SoundEvents.ENTITY_WARDEN_HEARTBEAT, SoundCategory.NEUTRAL, 1.0F, 1.5F);
                if (world instanceof ServerWorld serverWorld) {
                    serverWorld.spawnParticles(ParticleTypes.SCULK_SOUL,
                            babyWarden.getX(), babyWarden.getBodyY(0.5), babyWarden.getZ(),
                            8, 0.3, 0.3, 0.3, 0.03);
                }

                if (!user.getAbilities().creativeMode) {
                    stack.decrement(1);
                }
            }
            return ActionResult.success(world.isClient);
        }

        if (entity instanceof FlyingCompanionEntity companion) {
            if (companion.isHatching() || companion.isTamed() && !companion.isOwner(user)) return ActionResult.PASS;

            if (!world.isClient) {
                companion.dropKeepsake();
                companion.discard();

                playUnsquishEffects(world, companion.getX(), companion.getY(), companion.getZ());
                if (world instanceof ServerWorld serverWorld) {
                    serverWorld.spawnParticles(companion instanceof BabyWitherEntity ? ParticleTypes.SOUL : ParticleTypes.DRAGON_BREATH,
                            companion.getX(), companion.getBodyY(0.5), companion.getZ(),
                            20, 0.3, 0.3, 0.3, 0.03);
                }

                if (!user.getAbilities().creativeMode) {
                    stack.decrement(1);
                }
            }
            return ActionResult.success(world.isClient);
        }

        if (entity instanceof TameableEntity pet && pet.isTamed() && !pet.isOwner(user) && grownType(pet) != null) {
            return ActionResult.PASS;
        }

        EntityType<? extends MobEntity> grownType = grownType(entity);
        if (grownType != null) {
            if (!world.isClient) {
                MobEntity grown = grownType.create(world);
                if (grown == null) return ActionResult.FAIL;

                if (grown instanceof IronGolemEntity golem && entity instanceof BabyIronGolemEntity babyGolem) {
                    golem.setPlayerCreated(babyGolem.isPlayerCreated() || babyGolem.isTamed());
                }

                if (grown instanceof SkeletonEntity) grown.equipStack(EquipmentSlot.MAINHAND, new ItemStack(Items.BOW));

                MobSwap.replace((MobEntity) entity, grown);
                playUnsquishEffects(world, grown.getX(), grown.getY(), grown.getZ());

                if (!user.getAbilities().creativeMode) {
                    stack.decrement(1);
                }
            }
            return ActionResult.success(world.isClient);
        }

        if (entity instanceof AnimalEntity animal && animal instanceof Squishable squishable) {
            if (squishable.squish$isSquished()) {
                if (!world.isClient) {
                    squishable.squish$setSquished(false);
                    squishable.squish$setUnsquishing(true);
                    animal.setBreedingAge(0);
                    squishable.squish$setUnsquishing(false);

                    playUnsquishEffects(world, animal.getX(), animal.getY(), animal.getZ());

                    if (!user.getAbilities().creativeMode) {
                        stack.decrement(1);
                    }
                }
                return ActionResult.success(world.isClient);
            }
        }

        if (entity instanceof Squishable squishable && squishable.squish$isSquished()) {
            if (!world.isClient) {
                squishable.squish$setSquished(false);

                playUnsquishEffects(world, entity.getX(), entity.getY(), entity.getZ());

                if (!user.getAbilities().creativeMode) {
                    stack.decrement(1);
                }
            }
            return ActionResult.success(world.isClient);
        }

        return ActionResult.PASS;
    }

    @Nullable
    private static EntityType<? extends MobEntity> grownType(LivingEntity entity) {
        if (entity instanceof BabyCreeperEntity) return EntityType.CREEPER;
        if (entity instanceof BabyIronGolemEntity) return EntityType.IRON_GOLEM;
        if (entity instanceof BabyEndermanEntity) return EntityType.ENDERMAN;
        if (entity instanceof BabySkeletonEntity) return EntityType.SKELETON;
        return null;
    }

    private void playUnsquishEffects(World world, double x, double y, double z) {
        world.playSound(null, x, y, z,
                SoundEvents.BLOCK_AMETHYST_BLOCK_BREAK, SoundCategory.NEUTRAL,
                1.0F, 0.8F);

        if (world instanceof ServerWorld serverWorld) {
            serverWorld.spawnParticles(ParticleTypes.SMOKE,
                    x, y + 0.5, z,
                    20, 0.3, 0.3, 0.3, 0.02);
        }
    }
}
