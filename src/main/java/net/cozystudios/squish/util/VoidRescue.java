package net.cozystudios.squish.util;

import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.passive.TameableEntity;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.Heightmap;
import net.minecraft.world.World;
import org.jetbrains.annotations.Nullable;

public final class VoidRescue {
    private final TameableEntity pet;
    @Nullable
    private BlockPos safeGround;

    public VoidRescue(TameableEntity pet) {
        this.pet = pet;
    }

    public void tick() {
        if (this.pet.age % 20 != 0) return;
        BlockPos floor = this.pet.isOnGround() ? this.pet.getSteppingPos() : this.pet.getBlockPos().down();
        if (this.pet.getWorld().getBlockState(floor).hasSolidTopSurface(this.pet.getWorld(), floor, this.pet)) {
            this.safeGround = floor.up();
        }
    }

    public boolean rescue(ServerWorld world) {
        this.pet.fallDistance = 0.0F;
        LivingEntity owner = this.pet.getOwner();
        boolean ownerIsSafe = owner != null && owner.isAlive() && !owner.isSpectator() && owner.getWorld() == world
                && owner.getY() > world.getBottomY() && (owner.isOnGround() || owner.hasVehicle() || owner.isFallFlying());

        if (ownerIsSafe && this.reappearAt(world, owner.getPos())) return true;
        if (this.safeGround != null && isGround(world, this.safeGround) && this.reappearAt(world, Vec3d.ofBottomCenter(this.safeGround))) return true;

        BlockPos center = world.getRegistryKey() == World.END ? BlockPos.ORIGIN : world.getSpawnPos();
        world.getChunk(center);
        BlockPos surface = world.getTopPosition(Heightmap.Type.MOTION_BLOCKING_NO_LEAVES, center);
        return isGround(world, surface) && this.reappearAt(world, Vec3d.ofBottomCenter(surface));
    }

    private boolean isGround(ServerWorld world, BlockPos pos) {
        return world.getBlockState(pos.down()).hasSolidTopSurface(world, pos.down(), this.pet);
    }

    private boolean reappearAt(ServerWorld world, Vec3d pos) {
        world.getChunk(BlockPos.ofFloored(pos));
        if (!teleport(this.pet, pos)) return false;
        this.pet.playSound(SoundEvents.ENTITY_ENDERMAN_TELEPORT, 0.5F, 1.8F);
        world.spawnParticles(ParticleTypes.PORTAL, pos.x, pos.y + 0.5, pos.z, 30, 0.3, 0.4, 0.3, 0.2);
        return true;
    }

    public static boolean teleport(TameableEntity pet, Vec3d pos) {
        World world = pet.getWorld();
        Box box = pet.getDimensions(pet.getPose()).getBoxAt(pos).contract(1.0E-4);
        if (!world.getWorldBorder().contains(BlockPos.ofFloored(pos)) || !world.isChunkLoaded(BlockPos.ofFloored(pos))) return false;
        if (!world.isSpaceEmpty(pet, box) || world.containsFluid(box)) return false;

        pet.refreshPositionAndAngles(pos.x, pos.y, pos.z, pet.getYaw(), pet.getPitch());
        pet.getNavigation().stop();
        pet.setVelocity(Vec3d.ZERO);
        return true;
    }

    public void writeNbt(NbtCompound nbt) {
        if (this.safeGround == null) return;
        nbt.putLong("SafeGround", this.safeGround.asLong());
        nbt.putString("SafeDimension", this.pet.getWorld().getRegistryKey().getValue().toString());
    }

    public void readNbt(NbtCompound nbt) {
        boolean sameDimension = this.pet.getWorld().getRegistryKey().getValue().toString().equals(nbt.getString("SafeDimension"));
        this.safeGround = sameDimension ? BlockPos.fromLong(nbt.getLong("SafeGround")) : null;
    }
}
