package net.cozystudios.squish.client.render.backport;

import net.cozystudios.squish.client.model.SquishModel;
import net.cozystudios.squish.client.render.RenderCanvas;
import net.cozystudios.squish.client.render.SquishMobRenderer;
import net.cozystudios.squish.client.render.SquishRenderLayers;
import net.cozystudios.squish.client.render.layer.SquishLayer;
import net.cozystudios.squish.util.SquishId;
import net.minecraft.client.model.Dilation;
import net.minecraft.client.model.ModelData;
import net.minecraft.client.model.ModelPart;
import net.minecraft.client.model.ModelPartBuilder;
import net.minecraft.client.model.ModelTransform;
import net.minecraft.client.model.TexturedModelData;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.item.Items;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.MathHelper;

public class BabyElytraLayer<T extends MobEntity, M extends SquishModel<T>> extends SquishLayer<T, M> {
    private static final float SCALE = 0.5F;
    private static final float SPREAD = MathHelper.PI / 12.0F;

    private static final Identifier TEXTURE = SquishId.of("minecraft", "textures/entity/elytra.png");

    private final ModelPart wings = createWings();

    public BabyElytraLayer(SquishMobRenderer<T, M> renderer) {
        super(renderer);
    }

    private static ModelPart createWings() {
        ModelData mesh = new ModelData();
        Dilation size = new Dilation(1.0F);
        mesh.getRoot().addChild("left_wing",
                ModelPartBuilder.create().uv(22, 0).cuboid(-10.0F, 0.0F, 0.0F, 10.0F, 20.0F, 2.0F, size),
                ModelTransform.of(5.0F, 0.0F, 0.0F, SPREAD, 0.0F, -SPREAD));
        mesh.getRoot().addChild("right_wing",
                ModelPartBuilder.create().uv(22, 0).mirrored().cuboid(0.0F, 0.0F, 0.0F, 10.0F, 20.0F, 2.0F, size),
                ModelTransform.of(-5.0F, 0.0F, 0.0F, SPREAD, 0.0F, SPREAD));
        return TexturedModelData.of(mesh, 64, 32).createModel();
    }

    @Override
    protected void draw(T mob, RenderCanvas<T> canvas) {
        if (!mob.getEquippedStack(EquipmentSlot.CHEST).isOf(Items.ELYTRA)) return;
        canvas.matrices.push();
        canvas.matrices.translate(0.0F, 1.501F * (1.0F - SCALE), 0.125F);
        canvas.matrices.scale(SCALE, SCALE, SCALE);
        canvas.part(this.wings, SquishRenderLayers.armor(TEXTURE));
        canvas.matrices.pop();
    }
}
