package net.cozystudios.squish.mixin.entity;

import net.minecraft.world.level.dimension.end.EndDragonFight;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

import java.util.UUID;

@Mixin(EndDragonFight.class)
public interface DragonFightAccessor {

    @Accessor("dragonKilled")
    boolean squish$isDragonKilled();

    @Accessor("dragonUUID")
    UUID squish$getDragonUuid();
}
