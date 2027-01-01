package net.cozystudios.squish.save;

import com.mojang.serialization.Codec;
import net.minecraft.core.UUIDUtil;
import net.minecraft.server.MinecraftServer;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;

public class SquishFirstJoinBookState extends SquishState {

    private static final Codec<SquishFirstJoinBookState> CODEC = UUIDUtil.STRING_CODEC.listOf().fieldOf("gifted").codec()
            .xmap(SquishFirstJoinBookState::new, state -> List.copyOf(state.gifted));
    private static final Key<SquishFirstJoinBookState> KEY = new Key<>("first_join_book", SquishFirstJoinBookState::new, CODEC);

    private final Set<UUID> gifted = new HashSet<>();

    private SquishFirstJoinBookState() {}

    private SquishFirstJoinBookState(List<UUID> gifted) {
        this.gifted.addAll(gifted);
    }

    public static SquishFirstJoinBookState get(MinecraftServer server) {
        return KEY.get(server);
    }

    public boolean markIfNew(UUID player) {
        boolean added = this.gifted.add(player);
        if (added) this.setDirty();
        return added;
    }
}
