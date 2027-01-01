package net.cozystudios.squish.registry.item;

import net.cozystudios.squish.registry.effect.SquishEffects;
import net.cozystudios.squish.registry.entity.BabyIronGolemEntity;
import net.cozystudios.squish.registry.entity.SquishEntities;
import net.cozystudios.squish.registry.sound.SquishSounds;
import net.cozystudios.squish.util.CandyInfusion;
import net.cozystudios.squish.util.CandyTargeting;
import net.cozystudios.squish.util.GameCompat;
import net.cozystudios.squish.util.MobSwap;
import net.cozystudios.squish.util.SquishBabies;
import net.cozystudios.squish.util.Squishable;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.animal.Dolphin;
import net.minecraft.world.entity.animal.IronGolem;
import net.minecraft.world.entity.animal.Squid;
import net.minecraft.world.entity.boss.enderdragon.EnderDragon;
import net.minecraft.world.entity.boss.wither.WitherBoss;
import net.minecraft.world.entity.monster.Creeper;
import net.minecraft.world.entity.monster.EnderMan;
import net.minecraft.world.entity.monster.Skeleton;
import net.minecraft.world.entity.monster.warden.Warden;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;
//? if >=1.21.5 {
/*import java.util.function.Consumer;
*///?} else {
import java.util.List;
//?}
//? if >=1.21.5 {
/*import net.minecraft.world.item.component.TooltipDisplay;
*///?}

import java.awt.Color;
import java.util.function.Consumer;

public class SquishCandyItem extends SquishBaseItem {
    public SquishCandyItem(Properties settings) {
        super(settings);
    }

    @Override
    //? if >=1.21.5 {
    /*public void appendHoverText(ItemStack stack, TooltipContext context, TooltipDisplay display, Consumer<Component> tooltip, TooltipFlag type) {
        super.appendHoverText(stack, context, display, tooltip, type);
        tooltip.accept(getInfusionText(stack));
    }
    *///?} else {
    public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag type) {
        super.appendHoverText(stack, context, tooltip, type);
        tooltip.add(getInfusionText(stack));
    }
    //?}

    private static Component getInfusionText(ItemStack stack) {
        return Component.literal("Infusion: " + CandyInfusion.getLevel(stack) + "/5").withStyle(ChatFormatting.LIGHT_PURPLE);
    }
    

    @Override
    public InteractionResult interactLivingEntity(ItemStack stack, Player user, LivingEntity entity, InteractionHand hand) {
        if (!user.isShiftKeyDown()) {
            return InteractionResult.PASS;
        }

        InteractionResult result = applySquish(user, entity, stack);

        return result == InteractionResult.PASS ? InteractionResult.PASS : InteractionResult.SUCCESS;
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

        LivingEntity closest = CandyTargeting.find(user, SquishCandyItem::isSquishTarget);
        if (closest != null) {
            InteractionResult result = applySquish(user, closest, stack);
            if (result.consumesAction()) {
                return InteractionResult.SUCCESS;
            }
            return InteractionResult.PASS;
        }

        return InteractionResult.PASS;
    }

    @Override
    //? if >=1.21.5 {
    /*public void inventoryTick(ItemStack stack, ServerLevel world, Entity entity, @Nullable EquipmentSlot slot) {
    *///?} else {
    public void inventoryTick(ItemStack stack, Level world, Entity entity, int slot, boolean selected) {
    //?}
        if (CandyInfusion.getLevel(stack) == CandyInfusion.MIN) CandyInfusion.setLevel(stack, CandyInfusion.MIN);
    }

    @Override
    public ItemStack finishUsingItem(ItemStack stack, Level world, LivingEntity user) {
        int infusionLevel = CandyInfusion.getLevel(stack);
        ItemStack result = super.finishUsingItem(stack, world, user);

        if (!world.isClientSide() && user instanceof Player player) {


            int addedTicks = 20 * 60 * infusionLevel;

            int newAmplifier = 0;

            MobEffectInstance existing = player.getEffect(SquishEffects.SUGAR_RUSH);

            int finalDuration = addedTicks;
            int finalAmplifier = newAmplifier;

            if (existing != null) {
                finalDuration = existing.getDuration() + addedTicks;

                finalAmplifier = Math.max(existing.getAmplifier(), newAmplifier);
            }

            player.addEffect(new MobEffectInstance(
                    SquishEffects.SUGAR_RUSH,
                    finalDuration,
                    finalAmplifier,
                    false,
                    true,
                    true
            ));


            ServerLevel server = (ServerLevel) world;
            server.playSound(
                    null,
                    player.blockPosition(),
                    SquishSounds.SUGAR_POP,
                    SoundSource.PLAYERS,
                    0.7f,
                    1.6f
            );

            server.sendParticles(
                    GameCompat.dust(randomColor()),
                    player.getX(),
                    player.getY(0.5),
                    player.getZ(),
                    50,
                    0.5, 0.5, 0.5,
                    0.02
            );

        }

        return result;
    }

    private InteractionResult applySquish(Player user, LivingEntity entity, ItemStack stack) {
        if (!user.isShiftKeyDown() || user.isSpectator() || !entity.isAlive()) return InteractionResult.PASS;

        Level world = entity.level();
        if (world.isClientSide()) return InteractionResult.SUCCESS;

        if (entity instanceof Warden || entity instanceof WitherBoss || entity instanceof EnderDragon) {
            GameCompat.showMessage(user, Component.translatable("message.squish.too_angry"));
            return InteractionResult.FAIL;
        }

        if (SquishBabies.isBaby(entity) || entity instanceof Squishable squished && squished.squish$isSquished()) {
            GameCompat.showMessage(user, Component.literal("That mob is already squished!"));
            return InteractionResult.FAIL;
        }

        if (entity instanceof Creeper creeper) {
            return replaceWithBaby(user, creeper, GameCompat.create(SquishEntities.BABY_CREEPER, world), stack, 35, 0.4, 0.4, 0.7f, 1.6f);
        }

        if (entity instanceof IronGolem golem) {
            BabyIronGolemEntity baby = GameCompat.create(SquishEntities.BABY_IRON_GOLEM, world);
            if (baby != null) baby.setPlayerCreated(golem.isPlayerCreated());
            return replaceWithBaby(user, golem, baby, stack, 45, 0.5, 0.5, 0.8f, 1.35f);
        }

        if (entity instanceof EnderMan enderman) {
            return replaceWithBaby(user, enderman, GameCompat.create(SquishEntities.BABY_ENDERMAN, world), stack, 45, 0.5, 0.6, 0.8f, 1.35f);
        }

        if (entity instanceof Skeleton skeleton) {
            return replaceWithBaby(user, skeleton, GameCompat.create(SquishEntities.BABY_SKELETON, world), stack, 45, 0.5, 0.5, 0.8f, 1.35f);
        }

        if (!(entity instanceof Squishable) && !(entity instanceof Animal)) {
            return InteractionResult.PASS;
        }

        boolean squished = isSquishTarget(entity);
        if (squished && entity instanceof AgeableMob ageable) {
            int age = ageable.getAge();
            ageable.setAge(-24000);
            squished = ageable.isBaby();
            if (!squished) ageable.setAge(age);
        }

        if (!squished) {
            GameCompat.showMessage(user, Component.literal("That mob can't be squished!"));
            return InteractionResult.FAIL;
        }

        if (entity instanceof Squishable squishable) {
            squishable.squish$setSquished(true);
        }

        ServerLevel server = (ServerLevel) world;
        server.sendParticles(
                GameCompat.dust(randomColor()),
                entity.getX(), entity.getY(0.5), entity.getZ(),
                25, 0.4, 0.4, 0.4, 0.01
        );
        server.playSound(null, entity.blockPosition(),
                SquishSounds.SUGAR_POP,
                SoundSource.PLAYERS,
                0.6f, 1.8f);
        stack.consume(1, user);
        return InteractionResult.SUCCESS;
    }

    private static InteractionResult replaceWithBaby(Player user, Mob mob, @Nullable Mob baby, ItemStack stack,
                                                int particles, double spread, double spreadY, float volume, float pitch) {
        if (baby == null) return InteractionResult.FAIL;

        ServerLevel server = (ServerLevel) mob.level();
        baby.setNoAi(mob.isNoAi());
        MobSwap.dropCarried(mob);
        MobSwap.replace(mob, baby);

        server.sendParticles(
                GameCompat.dust(randomColor()),
                baby.getX(), baby.getY(0.5), baby.getZ(),
                particles, spread, spreadY, spread, 0.01
        );
        server.playSound(null, baby.blockPosition(),
                SquishSounds.SUGAR_POP,
                SoundSource.PLAYERS,
                volume, pitch);

        stack.consume(1, user);
        GameCompat.showMessage(user, Component.literal("...it worked?"));
        return InteractionResult.SUCCESS;
    }

    public static boolean isSquishTarget(LivingEntity entity) {
        return entity instanceof Animal || entity instanceof Squid || entity instanceof Dolphin;
    }

    private static int randomColor() {
        return Color.HSBtoRGB((System.currentTimeMillis() % 3000L) / 3000f, 0.9f, 1.0f) & 0xFFFFFF;
    }
}
