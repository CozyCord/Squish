package net.cozystudios.squish.event;

import net.cozystudios.squish.save.BossRewardState;
import net.cozystudios.squish.util.BossReward;
import net.cozystudios.squish.util.WardenHeart;
import net.minecraft.entity.Entity;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import org.jetbrains.annotations.Nullable;

import java.util.Map;
import java.util.UUID;

public final class BossRewardHandler {
    private static final int DELIVERY_INTERVAL = 20;
    private static final float REQUIRED_DAMAGE = 30.0F;

    @Nullable
    private static PlayerEntity bedBomber;

    private BossRewardHandler() {}

    public static void setBedBomber(@Nullable PlayerEntity player) {
        bedBomber = player;
    }

    @Nullable
    public static ServerPlayerEntity getFighter(MinecraftServer server, DamageSource source) {
        Entity attacker = source.getAttacker();
        if (attacker == null) attacker = bedBomber;
        if (!(attacker instanceof ServerPlayerEntity player)) return null;
        return server.getPlayerManager().getPlayer(player.getUuid()) == player ? player : null;
    }

    public static void creditDragonFighter(MinecraftServer server, UUID dragon, DamageSource source) {
        ServerPlayerEntity fighter = getFighter(server, source);
        if (fighter != null) BossRewardState.get(server).addDragonFighter(dragon, fighter.getUuid());
    }

    public static void rewardFighters(MinecraftServer server, Map<UUID, Float> damage, BossReward reward, DamageSource finalBlow) {
        ServerPlayerEntity killer = getFighter(server, finalBlow);
        boolean killerHasHeart = reward == BossReward.WARDEN_HEART && WardenHeart.usesHeartOfTheDeep();
        BossRewardState state = BossRewardState.get(server);
        damage.forEach((player, amount) -> {
            if (amount < REQUIRED_DAMAGE) return;
            if (killerHasHeart && killer != null && killer.getUuid().equals(player)) return;
            state.owe(player, reward);
        });
    }

    public static void tick(MinecraftServer server) {
        if (server.getTicks() % DELIVERY_INTERVAL != 0) return;
        BossRewardState state = BossRewardState.get(server);
        if (state.isEmpty()) return;

        for (ServerPlayerEntity player : server.getPlayerManager().getPlayerList()) {
            if (!player.isAlive() || player.isSpectator() || player.notInAnyWorld) continue;
            for (BossReward reward : state.getOwed(player.getUuid())) deliver(state, player, reward);
        }
    }

    private static void deliver(BossRewardState state, ServerPlayerEntity player, BossReward reward) {
        ItemStack stack = reward.createStack();
        PlayerInventory inventory = player.getInventory();
        if (inventory.getEmptySlot() == -1 && inventory.getOccupiedSlotWithRoomForStack(stack) == -1) {
            player.sendMessage(reward.getNoRoomMessage(), true);
            return;
        }

        state.settle(player.getUuid(), reward);
        inventory.insertStack(stack);
        player.sendMessage(reward.getEarnedMessage(), true);
        player.getWorld().playSound(null, player.getX(), player.getY(), player.getZ(),
                SoundEvents.ENTITY_ITEM_PICKUP, SoundCategory.PLAYERS, 0.4F, 1.2F);
    }
}
