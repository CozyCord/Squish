package net.cozystudios.squish.save;

import net.cozystudios.squish.util.BossReward;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.nbt.NbtElement;
import net.minecraft.nbt.NbtHelper;
import net.minecraft.nbt.NbtList;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.PersistentState;

import java.util.EnumMap;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

public class BossRewardState extends PersistentState {
    private static final String KEY = "squish_boss_rewards";

    private final Map<UUID, Set<UUID>> dragonFighters = new HashMap<>();
    private final Map<UUID, Map<BossReward, Integer>> owed = new HashMap<>();

    public static BossRewardState get(MinecraftServer server) {
        return server.getOverworld().getPersistentStateManager().getOrCreate(BossRewardState::fromNbt, BossRewardState::new, KEY);
    }

    public static BossRewardState fromNbt(NbtCompound nbt) {
        BossRewardState state = new BossRewardState();
        for (NbtElement element : nbt.getList("DragonFights", NbtElement.COMPOUND_TYPE)) {
            NbtCompound fight = (NbtCompound) element;
            Set<UUID> players = new HashSet<>();
            for (NbtElement player : fight.getList("Players", NbtElement.INT_ARRAY_TYPE)) players.add(NbtHelper.toUuid(player));
            state.dragonFighters.put(fight.getUuid("Dragon"), players);
        }
        for (NbtElement element : nbt.getList("Owed", NbtElement.COMPOUND_TYPE)) {
            NbtCompound entry = (NbtCompound) element;
            Map<BossReward, Integer> rewards = new EnumMap<>(BossReward.class);
            for (BossReward reward : BossReward.values()) {
                int count = entry.getInt(reward.getName());
                if (count > 0) rewards.put(reward, count);
            }
            if (!rewards.isEmpty()) state.owed.put(entry.getUuid("Player"), rewards);
        }
        return state;
    }

    @Override
    public NbtCompound writeNbt(NbtCompound nbt) {
        NbtList fights = new NbtList();
        this.dragonFighters.forEach((dragon, players) -> {
            NbtList list = new NbtList();
            for (UUID player : players) list.add(NbtHelper.fromUuid(player));
            NbtCompound fight = new NbtCompound();
            fight.putUuid("Dragon", dragon);
            fight.put("Players", list);
            fights.add(fight);
        });
        nbt.put("DragonFights", fights);

        NbtList list = new NbtList();
        this.owed.forEach((player, rewards) -> {
            NbtCompound entry = new NbtCompound();
            entry.putUuid("Player", player);
            rewards.forEach((reward, count) -> entry.putInt(reward.getName(), count));
            list.add(entry);
        });
        nbt.put("Owed", list);
        return nbt;
    }

    public void addDragonFighter(UUID dragon, UUID player) {
        if (this.dragonFighters.computeIfAbsent(dragon, id -> new HashSet<>()).add(player)) this.markDirty();
    }

    public void forgetDragonFight(UUID dragon) {
        if (this.dragonFighters.remove(dragon) != null) this.markDirty();
    }

    public void rewardDragonFighters(UUID dragon) {
        Set<UUID> players = this.dragonFighters.remove(dragon);
        if (players == null) return;
        for (UUID player : players) this.owe(player, BossReward.DRAGON_EGG);
        this.markDirty();
    }

    public void owe(UUID player, BossReward reward) {
        this.owed.computeIfAbsent(player, id -> new EnumMap<>(BossReward.class)).merge(reward, 1, Integer::sum);
        this.markDirty();
    }

    public Set<BossReward> getOwed(UUID player) {
        Map<BossReward, Integer> rewards = this.owed.get(player);
        return rewards == null ? Set.of() : Set.copyOf(rewards.keySet());
    }

    public void settle(UUID player, BossReward reward) {
        Map<BossReward, Integer> rewards = this.owed.get(player);
        if (rewards == null) return;
        rewards.computeIfPresent(reward, (key, count) -> count > 1 ? count - 1 : null);
        if (rewards.isEmpty()) this.owed.remove(player);
        this.markDirty();
    }

    public boolean isEmpty() {
        return this.owed.isEmpty();
    }
}
