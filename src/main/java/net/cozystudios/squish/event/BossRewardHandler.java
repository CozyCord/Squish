package net.cozystudios.squish.event;

import net.cozystudios.squish.save.BossRewardState;
import net.cozystudios.squish.util.BossReward;
import net.cozystudios.squish.util.GameCompat;
import net.cozystudios.squish.util.WardenHeart;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.Nullable;

import java.util.Map;
import java.util.UUID;

public final class BossRewardHandler {
    private static final int DELIVERY_INTERVAL = 20;
    private static final float REQUIRED_DAMAGE = 30.0F;

    @Nullable
    private static Player bedBomber;

    private BossRewardHandler() {}

    public static void setBedBomber(@Nullable Player player) {
        bedBomber = player;
    }

    @Nullable
    public static ServerPlayer getFighter(MinecraftServer server, DamageSource source) {
        Entity attacker = source.getEntity();
        if (attacker == null) attacker = bedBomber;
        if (!(attacker instanceof ServerPlayer player)) return null;
        return server.getPlayerList().getPlayer(player.getUUID()) == player ? player : null;
    }

    public static void creditDragonFighter(MinecraftServer server, UUID dragon, DamageSource source) {
        ServerPlayer fighter = getFighter(server, source);
        if (fighter != null) BossRewardState.get(server).addDragonFighter(dragon, fighter.getUUID());
    }

    public static void rewardFighters(MinecraftServer server, Map<UUID, Float> damage, BossReward reward, DamageSource finalBlow) {
        ServerPlayer killer = getFighter(server, finalBlow);
        boolean killerHasHeart = reward == BossReward.WARDEN_HEART && WardenHeart.usesHeartOfTheDeep();
        BossRewardState state = BossRewardState.get(server);
        damage.forEach((player, amount) -> {
            if (amount < REQUIRED_DAMAGE) return;
            if (killerHasHeart && killer != null && killer.getUUID().equals(player)) return;
            state.owe(player, reward);
        });
    }

    public static void tick(MinecraftServer server) {
        if (server.getTickCount() % DELIVERY_INTERVAL != 0) return;
        BossRewardState state = BossRewardState.get(server);
        if (state.isEmpty()) return;

        for (ServerPlayer player : server.getPlayerList().getPlayers()) {
            if (!player.isAlive() || player.isSpectator() || player.wonGame) continue;
            for (BossReward reward : state.getOwed(player.getUUID())) deliver(state, player, reward);
        }
    }

    private static void deliver(BossRewardState state, ServerPlayer player, BossReward reward) {
        ItemStack stack = reward.createStack();
        Inventory inventory = player.getInventory();
        if (inventory.getFreeSlot() == -1 && inventory.getSlotWithRemainingSpace(stack) == -1) {
            GameCompat.showMessage(player, reward.getNoRoomMessage());
            return;
        }

        state.settle(player.getUUID(), reward);
        inventory.add(stack);
        GameCompat.showMessage(player, reward.getEarnedMessage());
        player.level().playSound(null, player.getX(), player.getY(), player.getZ(),
                SoundEvents.ITEM_PICKUP, SoundSource.PLAYERS, 0.4F, 1.2F);
    }
}
