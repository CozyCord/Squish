package net.cozystudios.squish.save;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.cozystudios.squish.util.BossReward;
import net.minecraft.core.UUIDUtil;
import net.minecraft.server.MinecraftServer;

import java.util.ArrayList;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

public class BossRewardState extends SquishState {

    private static final Codec<BossRewardState> CODEC = RecordCodecBuilder.create(instance -> instance.group(
            DragonFight.CODEC.listOf().optionalFieldOf("DragonFights", List.of()).forGetter(BossRewardState::getDragonFights),
            Debt.CODEC.listOf().optionalFieldOf("Owed", List.of()).forGetter(BossRewardState::getDebts)
    ).apply(instance, BossRewardState::new));
    private static final Key<BossRewardState> KEY = new Key<>("boss_rewards", BossRewardState::new, CODEC);

    private final Map<UUID, Set<UUID>> dragonFighters = new HashMap<>();
    private final Map<UUID, Map<BossReward, Integer>> owed = new HashMap<>();

    private BossRewardState() {}

    private BossRewardState(List<DragonFight> fights, List<Debt> debts) {
        for (DragonFight fight : fights) this.dragonFighters.put(fight.dragon, new HashSet<>(fight.players));
        for (Debt debt : debts) {
            if (!debt.rewards.isEmpty()) this.owed.put(debt.player, new EnumMap<>(debt.rewards));
        }
    }

    public static BossRewardState get(MinecraftServer server) {
        return KEY.get(server);
    }

    private List<DragonFight> getDragonFights() {
        List<DragonFight> fights = new ArrayList<>();
        this.dragonFighters.forEach((dragon, players) -> fights.add(new DragonFight(dragon, List.copyOf(players))));
        return fights;
    }

    private List<Debt> getDebts() {
        List<Debt> debts = new ArrayList<>();
        this.owed.forEach((player, rewards) -> debts.add(new Debt(player, Map.copyOf(rewards))));
        return debts;
    }

    public void addDragonFighter(UUID dragon, UUID player) {
        if (this.dragonFighters.computeIfAbsent(dragon, id -> new HashSet<>()).add(player)) this.setDirty();
    }

    public void forgetDragonFight(UUID dragon) {
        if (this.dragonFighters.remove(dragon) != null) this.setDirty();
    }

    public void rewardDragonFighters(UUID dragon) {
        Set<UUID> players = this.dragonFighters.remove(dragon);
        if (players == null) return;
        for (UUID player : players) this.owe(player, BossReward.DRAGON_EGG);
        this.setDirty();
    }

    public void owe(UUID player, BossReward reward) {
        this.owed.computeIfAbsent(player, id -> new EnumMap<>(BossReward.class)).merge(reward, 1, Integer::sum);
        this.setDirty();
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
        this.setDirty();
    }

    public boolean isEmpty() {
        return this.owed.isEmpty();
    }

    private record DragonFight(UUID dragon, List<UUID> players) {

        private static final Codec<DragonFight> CODEC = RecordCodecBuilder.create(instance -> instance.group(
                UUIDUtil.CODEC.fieldOf("Dragon").forGetter(DragonFight::dragon),
                UUIDUtil.CODEC.listOf().fieldOf("Players").forGetter(DragonFight::players)
        ).apply(instance, DragonFight::new));
    }

    private record Debt(UUID player, Map<BossReward, Integer> rewards) {

        private static final Codec<Debt> CODEC = RecordCodecBuilder.create(instance -> instance.group(
                UUIDUtil.CODEC.fieldOf("Player").forGetter(Debt::player),
                count(BossReward.DRAGON_EGG),
                count(BossReward.WITHER_SKULL),
                count(BossReward.WARDEN_HEART)
        ).apply(instance, Debt::of));

        private static RecordCodecBuilder<Debt, Integer> count(BossReward reward) {
            return Codec.INT.optionalFieldOf(reward.getSerializedName(), 0).forGetter(debt -> debt.rewards.getOrDefault(reward, 0));
        }

        private static Debt of(UUID player, int eggs, int skulls, int hearts) {
            Map<BossReward, Integer> rewards = new EnumMap<>(BossReward.class);
            if (eggs > 0) rewards.put(BossReward.DRAGON_EGG, eggs);
            if (skulls > 0) rewards.put(BossReward.WITHER_SKULL, skulls);
            if (hearts > 0) rewards.put(BossReward.WARDEN_HEART, hearts);
            return new Debt(player, rewards);
        }
    }
}
