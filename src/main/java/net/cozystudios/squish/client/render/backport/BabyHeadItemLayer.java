package net.cozystudios.squish.client.render.backport;

import net.cozystudios.squish.client.model.SquishModel;
import net.cozystudios.squish.client.model.backport.WearsHead;
import net.cozystudios.squish.client.render.RenderCanvas;
import net.cozystudios.squish.client.render.SquishMobRenderer;
import net.cozystudios.squish.client.render.layer.SquishLayer;
import net.minecraft.block.AbstractSkullBlock;
import net.minecraft.client.render.model.json.ModelTransformationMode;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.item.BlockItem;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.RotationAxis;

public class BabyHeadItemLayer<T extends MobEntity, M extends SquishModel<T> & WearsHead> extends SquishLayer<T, M> {
    private static final float SKULL_SCALE = 1.1875F;

    private final float itemOffset;
    private final float skullOffset;

    public BabyHeadItemLayer(SquishMobRenderer<T, M> renderer, float itemOffset, float skullOffset) {
        super(renderer);
        this.itemOffset = itemOffset;
        this.skullOffset = skullOffset;
    }

    @Override
    protected void draw(T mob, RenderCanvas<T> canvas) {
        ItemStack stack = mob.getEquippedStack(EquipmentSlot.HEAD);
        if (stack.isEmpty() || BabyArmor.getMaterial(stack, EquipmentSlot.HEAD) != null) return;
        M model = this.getContextModel();
        MatrixStack matrices = canvas.matrices;
        matrices.push();
        model.getHead().rotate(matrices);
        matrices.scale(model.getHeadItemScale(), model.getHeadItemScale(), model.getHeadItemScale());
        if (stack.getItem() instanceof BlockItem item && item.getBlock() instanceof AbstractSkullBlock) {
            matrices.translate(0.0F, this.skullOffset, 0.0F);
            matrices.scale(SKULL_SCALE, -SKULL_SCALE, -SKULL_SCALE);
            matrices.translate(0.0F, 0.5F, 0.0F);
            canvas.item(mob, stack, ModelTransformationMode.NONE);
        } else {
            matrices.translate(0.0F, this.itemOffset - 0.25F, 0.0F);
            RenderCanvas.turn(matrices, RotationAxis.POSITIVE_Y, 180.0F);
            matrices.scale(0.625F, -0.625F, -0.625F);
            canvas.item(mob, stack, ModelTransformationMode.HEAD);
        }
        matrices.pop();
    }
}
