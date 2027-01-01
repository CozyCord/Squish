package net.cozystudios.squish.registry.item;

import net.cozystudios.squish.event.SugarRushScaleHandler;
import net.cozystudios.squish.registry.effect.SquishEffects;
import net.cozystudios.squish.registry.entity.BabyIronGolemEntity;
import net.cozystudios.squish.registry.entity.SquishEntities;
import net.cozystudios.squish.registry.sound.SquishSounds;
import net.cozystudios.squish.util.CandyInfusion;
import net.cozystudios.squish.util.CandyTargeting;
import net.cozystudios.squish.util.MobSwap;
import net.cozystudios.squish.util.SquishBabies;
import net.cozystudios.squish.util.Squishable;
//? if <=1.20.4 {
import net.minecraft.client.item.TooltipContext;
//?} else {
/*import net.minecraft.item.Item.TooltipContext;
import net.minecraft.item.tooltip.TooltipType;
*///?}
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.mob.CreeperEntity;
import net.minecraft.entity.mob.EndermanEntity;
import net.minecraft.entity.boss.WitherEntity;
import net.minecraft.entity.boss.dragon.EnderDragonEntity;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.mob.SkeletonEntity;
import net.minecraft.entity.mob.WardenEntity;
import net.minecraft.entity.mob.WaterCreatureEntity;
import net.minecraft.entity.passive.AnimalEntity;
import net.minecraft.entity.passive.IronGolemEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.particle.DustParticleEffect;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.text.Text;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Formatting;
import net.minecraft.util.Hand;
import net.minecraft.util.TypedActionResult;
import net.minecraft.world.World;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector3f;

import java.awt.Color;
import java.util.List;

public class SquishCandyItem extends SquishBaseItem {
    public SquishCandyItem(Settings settings) {
        super(settings);
    }

    //? if <=1.20.4 {
    @Override
    public void appendTooltip(ItemStack stack, @Nullable World world, List<Text> tooltip, TooltipContext context) {
        super.appendTooltip(stack, world, tooltip, context);

        int level = CandyInfusion.getLevel(stack);
        tooltip.add(Text.literal("Infusion: " + level + "/5").formatted(Formatting.LIGHT_PURPLE));
    }
    //?} else {
    /*@Override
    public void appendTooltip(ItemStack stack, TooltipContext context, List<Text> tooltip, TooltipType type) {
        super.appendTooltip(stack, context, tooltip, type);

        int level = CandyInfusion.getLevel(stack);
        tooltip.add(Text.literal("Infusion: " + level + "/5").formatted(Formatting.LIGHT_PURPLE));
    }
    *///?}

    @Override
    public ActionResult useOnEntity(ItemStack stack, PlayerEntity user, LivingEntity entity, Hand hand) {
        if (!user.isSneaking()) {
            return ActionResult.PASS;
        }

        ActionResult result = applySquish(user, entity, stack);

        return (result == ActionResult.SUCCESS || result == ActionResult.FAIL) ? ActionResult.SUCCESS : ActionResult.PASS;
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

        LivingEntity closest = CandyTargeting.find(user, SquishCandyItem::isSquishTarget);
        if (closest != null) {
            ActionResult result = applySquish(user, closest, stack);
            if (result.isAccepted()) {
                return TypedActionResult.success(stack);
            }
            return TypedActionResult.pass(stack);
        }

        return TypedActionResult.pass(stack);
    }

    @Override
    public void inventoryTick(ItemStack stack, World world, Entity entity, int slot, boolean selected) {
        if (CandyInfusion.getLevel(stack) == CandyInfusion.MIN) CandyInfusion.setLevel(stack, CandyInfusion.MIN);
    }

    @Override
    public ItemStack finishUsing(ItemStack stack, World world, LivingEntity user) {
        ItemStack result = super.finishUsing(stack, world, user);

        if (!world.isClient && user instanceof PlayerEntity player) {

            int infusionLevel = CandyInfusion.getLevel(stack);

            int addedTicks = 20 * 60 * infusionLevel;

            int newAmplifier = 0;

            StatusEffectInstance existing = player.getStatusEffect(SquishEffects.SUGAR_RUSH);

            int finalDuration = addedTicks;
            int finalAmplifier = newAmplifier;

            if (existing != null) {
                finalDuration = existing.getDuration() + addedTicks;

                finalAmplifier = Math.max(existing.getAmplifier(), newAmplifier);
            }

            player.addStatusEffect(new StatusEffectInstance(
                    SquishEffects.SUGAR_RUSH,
                    finalDuration,
                    finalAmplifier,
                    false,
                    true,
                    true
            ));

            float hue = (System.currentTimeMillis() % 3000L) / 3000f;
            int rgb = Color.HSBtoRGB(hue, 0.9f, 1.0f) & 0xFFFFFF;
            float r = ((rgb >> 16) & 0xFF) / 255f;
            float g = ((rgb >> 8) & 0xFF) / 255f;
            float b = (rgb & 0xFF) / 255f;

            ServerWorld server = (ServerWorld) world;
            server.playSound(
                    null,
                    player.getBlockPos(),
                    SquishSounds.SUGAR_POP,
                    SoundCategory.PLAYERS,
                    0.7f,
                    1.6f
            );

            server.spawnParticles(
                    new DustParticleEffect(new Vector3f(r, g, b), 1.0f),
                    player.getX(),
                    player.getBodyY(0.5),
                    player.getZ(),
                    50,
                    0.5, 0.5, 0.5,
                    0.02
            );

            SugarRushScaleHandler.shrink(player);
        }

        return result;
    }

    private ActionResult applySquish(PlayerEntity user, LivingEntity entity, ItemStack stack) {
        if (!user.isSneaking() || user.isSpectator() || !entity.isAlive()) return ActionResult.PASS;

        World world = entity.getWorld();
        if (world.isClient) return ActionResult.SUCCESS;

        if (entity instanceof WardenEntity || entity instanceof WitherEntity || entity instanceof EnderDragonEntity) {
            user.sendMessage(Text.translatable("message.squish.too_angry"), true);
            return ActionResult.FAIL;
        }

        if (SquishBabies.isBaby(entity) || entity instanceof Squishable squished && squished.squish$isSquished()) {
            user.sendMessage(Text.literal("That mob is already squished!"), true);
            return ActionResult.FAIL;
        }

        if (entity instanceof CreeperEntity creeper) {
            return replaceWithBaby(user, creeper, SquishEntities.BABY_CREEPER.create(world), stack, 35, 0.4, 0.4, 0.7f, 1.6f);
        }

        if (entity instanceof IronGolemEntity golem) {
            BabyIronGolemEntity baby = SquishEntities.BABY_IRON_GOLEM.create(world);
            if (baby != null) baby.setPlayerCreated(golem.isPlayerCreated());
            return replaceWithBaby(user, golem, baby, stack, 45, 0.5, 0.5, 0.8f, 1.35f);
        }

        if (entity instanceof EndermanEntity enderman) {
            return replaceWithBaby(user, enderman, SquishEntities.BABY_ENDERMAN.create(world), stack, 45, 0.5, 0.6, 0.8f, 1.35f);
        }

        if (entity instanceof SkeletonEntity skeleton) {
            return replaceWithBaby(user, skeleton, SquishEntities.BABY_SKELETON.create(world), stack, 45, 0.5, 0.5, 0.8f, 1.35f);
        }

        if (!(entity instanceof Squishable) && !(entity instanceof AnimalEntity)) {
            return ActionResult.PASS;
        }

        boolean squished = isSquishTarget(entity);
        if (squished && entity instanceof AnimalEntity animal) {
            int age = animal.getBreedingAge();
            animal.setBreedingAge(-24000);
            squished = animal.isBaby();
            if (!squished) animal.setBreedingAge(age);
        }

        if (!squished) {
            user.sendMessage(Text.literal("That mob can't be squished!"), true);
            return ActionResult.FAIL;
        }

        if (entity instanceof Squishable squishable) {
            squishable.squish$setSquished(true);
        }

        ServerWorld server = (ServerWorld) world;
        server.spawnParticles(
                new DustParticleEffect(randomColor(), 1.0f),
                entity.getX(), entity.getBodyY(0.5), entity.getZ(),
                25, 0.4, 0.4, 0.4, 0.01
        );
        server.playSound(null, entity.getBlockPos(),
                SquishSounds.SUGAR_POP,
                SoundCategory.PLAYERS,
                0.6f, 1.8f);
        if (!user.getAbilities().creativeMode) stack.decrement(1);
        return ActionResult.SUCCESS;
    }

    private static ActionResult replaceWithBaby(PlayerEntity user, MobEntity mob, @Nullable MobEntity baby, ItemStack stack,
                                                int particles, double spread, double spreadY, float volume, float pitch) {
        if (baby == null) return ActionResult.FAIL;

        ServerWorld server = (ServerWorld) mob.getWorld();
        baby.setAiDisabled(mob.isAiDisabled());
        MobSwap.dropCarried(mob);
        MobSwap.replace(mob, baby);

        server.spawnParticles(
                new DustParticleEffect(randomColor(), 1.0f),
                baby.getX(), baby.getBodyY(0.5), baby.getZ(),
                particles, spread, spreadY, spread, 0.01
        );
        server.playSound(null, baby.getBlockPos(),
                SquishSounds.SUGAR_POP,
                SoundCategory.PLAYERS,
                volume, pitch);

        if (!user.getAbilities().creativeMode) stack.decrement(1);
        user.sendMessage(Text.literal("...it worked?"), true);
        return ActionResult.SUCCESS;
    }

    private static boolean isSquishTarget(LivingEntity entity) {
        return entity instanceof AnimalEntity || entity instanceof WaterCreatureEntity && entity instanceof Squishable;
    }

    private static Vector3f randomColor() {
        int rgb = Color.HSBtoRGB((System.currentTimeMillis() % 3000L) / 3000f, 0.9f, 1.0f);
        return new Vector3f(((rgb >> 16) & 0xFF) / 255f, ((rgb >> 8) & 0xFF) / 255f, (rgb & 0xFF) / 255f);
    }
}
