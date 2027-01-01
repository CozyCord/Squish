package net.cozystudios.squish.registry.item;

import net.cozystudios.squish.registry.entity.BabyCreeperEntity;
import net.cozystudios.squish.registry.entity.BabyEndermanEntity;
import net.cozystudios.squish.registry.entity.BabyIronGolemEntity;
import net.cozystudios.squish.registry.entity.BabySkeletonEntity;
import net.cozystudios.squish.registry.entity.BabyWardenEntity;
import net.cozystudios.squish.registry.entity.BabyWitherEntity;
import net.cozystudios.squish.registry.entity.companion.FlyingCompanionEntity;
import net.cozystudios.squish.util.CandyTargeting;
import net.cozystudios.squish.util.GameCompat;
import net.cozystudios.squish.util.MobSwap;
import net.cozystudios.squish.util.SquishBabies;
import net.cozystudios.squish.util.Squishable;
import net.cozystudios.squish.util.WardenHeart;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.TamableAnimal;
import net.minecraft.world.entity.animal.IronGolem;
import net.minecraft.world.entity.monster.Skeleton;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;
//? if >=26.2 {
/*import net.minecraft.world.entity.EntityTypes;
*///?}

public class BitterCandyItem extends SquishBaseItem {
    public BitterCandyItem(Properties settings) {
        super(settings);
    }

    @Override
    public ItemStack finishUsingItem(ItemStack stack, Level world, LivingEntity user) {
        if (!world.isClientSide() && user instanceof Player player) {
            player.addEffect(new MobEffectInstance(MobEffects.CONFUSION, 100, 0));
            player.addEffect(new MobEffectInstance(MobEffects.HARM, 1, 0));
        }
        return super.finishUsingItem(stack, world, user);
    }

    @Override
    protected InteractionResult onUse(Level world, Player user, InteractionHand hand) {
        ItemStack stack = user.getItemInHand(hand);

        if (!user.isShiftKeyDown()) {
            user.startUsingItem(hand);
            return InteractionResult.CONSUME;
        }

        if (world.isClientSide()) {
            return InteractionResult.PASS;
        }

        LivingEntity closest = CandyTargeting.find(user, e -> e instanceof Squishable s && s.squish$isSquished() || SquishBabies.isBaby(e));
        if (closest != null) {
            InteractionResult result = applyUnsquish(user, closest, stack);
            if (result.consumesAction()) {
                return InteractionResult.SUCCESS;
            }
        }

        return InteractionResult.PASS;
    }

    @Override
    public InteractionResult interactLivingEntity(ItemStack stack, Player user, LivingEntity entity, InteractionHand hand) {
        if (!user.isShiftKeyDown()) {
            return InteractionResult.PASS;
        }

        InteractionResult result = applyUnsquish(user, entity, stack);
        return result == InteractionResult.PASS ? InteractionResult.PASS : InteractionResult.SUCCESS;
    }

    private InteractionResult applyUnsquish(Player user, LivingEntity entity, ItemStack stack) {
        if (user.isSpectator() || !entity.isAlive()) return InteractionResult.PASS;

        Level world = user.level();

        if (entity instanceof BabyWardenEntity babyWarden) {
            if (babyWarden.isEmerging() || babyWarden.isTame() && !babyWarden.isOwnedBy(user)) return InteractionResult.PASS;

            if (!world.isClientSide()) {
                WardenHeart.drop(babyWarden);
                babyWarden.discard();

                playUnsquishEffects(world, babyWarden.getX(), babyWarden.getY(), babyWarden.getZ());
                world.playSound(null, babyWarden.getX(), babyWarden.getY(), babyWarden.getZ(),
                        SoundEvents.WARDEN_HEARTBEAT, SoundSource.NEUTRAL, 1.0F, 1.5F);
                if (world instanceof ServerLevel serverWorld) {
                    serverWorld.sendParticles(ParticleTypes.SCULK_SOUL,
                            babyWarden.getX(), babyWarden.getY(0.5), babyWarden.getZ(),
                            8, 0.3, 0.3, 0.3, 0.03);
                }

                stack.consume(1, user);
            }
            return GameCompat.success(world);
        }

        if (entity instanceof FlyingCompanionEntity companion) {
            if (companion.isHatching() || companion.isTame() && !companion.isOwnedBy(user)) return InteractionResult.PASS;

            if (!world.isClientSide()) {
                companion.dropKeepsake();
                companion.discard();

                playUnsquishEffects(world, companion.getX(), companion.getY(), companion.getZ());
                if (world instanceof ServerLevel serverWorld) {
                    serverWorld.sendParticles(companion instanceof BabyWitherEntity ? ParticleTypes.SOUL : GameCompat.DRAGON_BREATH,
                            companion.getX(), companion.getY(0.5), companion.getZ(),
                            20, 0.3, 0.3, 0.3, 0.03);
                }

                stack.consume(1, user);
            }
            return GameCompat.success(world);
        }

        if (entity instanceof TamableAnimal pet && pet.isTame() && !pet.isOwnedBy(user) && grownType(pet) != null) {
            return InteractionResult.PASS;
        }

        EntityType<? extends Mob> grownType = grownType(entity);
        if (grownType != null) {
            if (!world.isClientSide()) {
                Mob grown = GameCompat.create(grownType, world);
                if (grown == null) return InteractionResult.FAIL;

                if (grown instanceof IronGolem golem && entity instanceof BabyIronGolemEntity babyGolem) {
                    golem.setPlayerCreated(babyGolem.isPlayerCreated() || babyGolem.isTame());
                }

                if (grown instanceof Skeleton) grown.setItemSlot(EquipmentSlot.MAINHAND, new ItemStack(Items.BOW));

                MobSwap.replace((Mob) entity, grown);
                playUnsquishEffects(world, grown.getX(), grown.getY(), grown.getZ());

                stack.consume(1, user);
            }
            return GameCompat.success(world);
        }

        if (entity instanceof Squishable squishable && squishable.squish$isSquished()) {
            if (!world.isClientSide()) {
                squishable.squish$setSquished(false);
                if (entity instanceof AgeableMob ageable) {
                    squishable.squish$setUnsquishing(true);
                    ageable.setAge(0);
                    squishable.squish$setUnsquishing(false);
                }
                playUnsquishEffects(world, entity.getX(), entity.getY(), entity.getZ());
                stack.consume(1, user);
            }
            return GameCompat.success(world);
        }

        return InteractionResult.PASS;
    }

    @Nullable
    private static EntityType<? extends Mob> grownType(LivingEntity entity) {
        if (entity instanceof BabyCreeperEntity) return EntityType.CREEPER;
        if (entity instanceof BabyIronGolemEntity) return EntityType.IRON_GOLEM;
        if (entity instanceof BabyEndermanEntity) return EntityType.ENDERMAN;
        if (entity instanceof BabySkeletonEntity) return EntityType.SKELETON;
        return null;
    }

    private void playUnsquishEffects(Level world, double x, double y, double z) {
        world.playSound(null, x, y, z,
                GameCompat.AMETHYST_BLOCK_BREAK, SoundSource.NEUTRAL,
                1.0F, 0.8F);

        if (world instanceof ServerLevel serverWorld) {
            serverWorld.sendParticles(ParticleTypes.SMOKE,
                    x, y + 0.5, z,
                    20, 0.3, 0.3, 0.3, 0.02);
        }
    }
}
