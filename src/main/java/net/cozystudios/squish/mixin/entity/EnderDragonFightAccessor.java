package net.cozystudios.squish.mixin.entity;

import net.minecraft.entity.boss.dragon.EnderDragonFight;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

import java.util.UUID;

@Mixin(EnderDragonFight.class)
public interface EnderDragonFightAccessor {

    @Accessor("dragonKilled")
    boolean squish$isDragonKilled();

    @Accessor("dragonUuid")
    UUID squish$getDragonUuid();
}
