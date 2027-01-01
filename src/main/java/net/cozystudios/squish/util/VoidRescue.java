package net.cozystudios.squish.util;

import com.mojang.serialization.Codec;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.TamableAnimal;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

public final class VoidRescue {
    private final TamableAnimal pet;
    @Nullable
    private BlockPos safeGround;

    public VoidRescue(TamableAnimal pet) {
        this.pet = pet;
    }

    public void tick() {
        if (this.pet.tickCount % 20 != 0) return;
        BlockPos floor = this.pet.onGround() ? this.pet.getOnPos() : this.pet.blockPosition().below();
        if (this.pet.level().getBlockState(floor).entityCanStandOn(this.pet.level(), floor, this.pet)) {
            this.safeGround = floor.above();
        }
    }

    public boolean rescue(ServerLevel world) {
        this.pet.fallDistance = 0.0F;
        LivingEntity owner = this.pet.getOwner();
        boolean ownerIsSafe = owner != null && owner.isAlive() && !owner.isSpectator() && owner.level() == world
                && owner.getY() > GameCompat.getBottom(world) && (owner.onGround() || owner.isPassenger() || owner.isFallFlying());

        if (ownerIsSafe && this.reappearAt(world, owner.position())) return true;
        if (this.safeGround != null && isGround(world, this.safeGround) && this.reappearAt(world, Vec3.atBottomCenterOf(this.safeGround))) return true;

        BlockPos center = world.dimension() == Level.END ? BlockPos.ZERO : GameCompat.getSpawn(world);
        world.getChunk(center);
        BlockPos surface = world.getHeightmapPos(Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, center);
        return isGround(world, surface) && this.reappearAt(world, Vec3.atBottomCenterOf(surface));
    }

    private boolean isGround(ServerLevel world, BlockPos pos) {
        return world.getBlockState(pos.below()).entityCanStandOn(world, pos.below(), this.pet);
    }

    private boolean reappearAt(ServerLevel world, Vec3 pos) {
        world.getChunk(BlockPos.containing(pos));
        if (!teleport(this.pet, pos)) return false;
        this.pet.playSound(SoundEvents.ENDERMAN_TELEPORT, 0.5F, 1.8F);
        world.sendParticles(ParticleTypes.PORTAL, pos.x, pos.y + 0.5, pos.z, 30, 0.3, 0.4, 0.3, 0.2);
        return true;
    }

    public static boolean teleport(TamableAnimal pet, Vec3 pos) {
        Level world = pet.level();
        AABB box = pet.getDimensions(pet.getPose()).makeBoundingBox(pos).deflate(1.0E-4);
        if (!world.getWorldBorder().isWithinBounds(BlockPos.containing(pos)) || !world.hasChunkAt(BlockPos.containing(pos))) return false;
        if (!world.noCollision(pet, box) || world.containsAnyLiquid(box)) return false;

        GameCompat.place(pet, pos.x, pos.y, pos.z, pet.getYRot(), pet.getXRot());
        pet.getNavigation().stop();
        pet.setDeltaMovement(Vec3.ZERO);
        return true;
    }

    public void save(SavedValues values) {
        if (this.safeGround == null) return;
        values.put("SafeGround", Codec.LONG, this.safeGround.asLong());
        values.put("SafeDimension", Level.RESOURCE_KEY_CODEC, this.pet.level().dimension());
    }

    public void load(SavedValues values) {
        boolean sameDimension = values.get("SafeDimension", Level.RESOURCE_KEY_CODEC).filter(this.pet.level().dimension()::equals).isPresent();
        this.safeGround = sameDimension ? values.get("SafeGround", Codec.LONG).map(BlockPos::of).orElse(null) : null;
    }
}
