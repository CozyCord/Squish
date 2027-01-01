package net.cozystudios.squish.registry.item;

import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.stats.Stats;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.ThrowableItemProjectile;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

public abstract class EssenceItem extends SquishBaseItem {

    private final SoundEvent throwSound;

    protected EssenceItem(SoundEvent throwSound, Properties settings) {
        super(settings);
        this.throwSound = throwSound;
    }

    protected abstract ThrowableItemProjectile createProjectile(Level world);

    @Override
    protected InteractionResult onUse(Level world, Player user, InteractionHand hand) {
        ItemStack stack = user.getItemInHand(hand);
        world.playSound(null, user.getX(), user.getY(), user.getZ(),
                this.throwSound, SoundSource.PLAYERS, 0.5F, 0.8F + world.getRandom().nextFloat() * 0.4F);

        if (!world.isClientSide()) {
            ThrowableItemProjectile projectile = this.createProjectile(world);
            projectile.setOwner(user);
            projectile.setPos(user.getX(), user.getEyeY() - 0.1, user.getZ());
            projectile.setItem(stack.copyWithCount(1));
            throwFrom(user, projectile);
            world.addFreshEntity(projectile);
        }

        user.awardStat(Stats.ITEM_USED.get(this));
        stack.consume(1, user);
        return InteractionResult.SUCCESS;
    }

    private static void throwFrom(Player user, ThrowableItemProjectile projectile) {
        float yaw = user.getYRot() * Mth.DEG_TO_RAD;
        float pitch = user.getXRot() * Mth.DEG_TO_RAD;
        projectile.shoot(-Mth.sin(yaw) * Mth.cos(pitch), -Mth.sin(pitch - 20.0F * Mth.DEG_TO_RAD), Mth.cos(yaw) * Mth.cos(pitch), 0.5F, 1.0F);
        Vec3 motion = user.getDeltaMovement();
        projectile.setDeltaMovement(projectile.getDeltaMovement().add(motion.x, user.onGround() ? 0.0 : motion.y, motion.z));
    }
}
