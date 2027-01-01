package net.cozystudios.squish.client.render.backport;

import net.cozystudios.squish.client.model.SquishModel;
import net.cozystudios.squish.client.render.RenderCanvas;
import net.cozystudios.squish.client.render.SquishMobRenderer;
import net.cozystudios.squish.client.render.SquishRenderTypes;
import net.cozystudios.squish.client.render.layer.SquishLayer;
import net.cozystudios.squish.util.SquishId;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.item.Items;

public class BabyElytraLayer<T extends Mob, M extends SquishModel<T>> extends SquishLayer<T, M> {
    private static final float SCALE = 0.5F;
    private static final float SPREAD = Mth.PI / 12.0F;
    //? if >=1.21.2 {
    /*private static final ResourceLocation TEXTURE = SquishId.of("minecraft", "textures/entity/equipment/wings/elytra.png");
    *///?} else {
    private static final ResourceLocation TEXTURE = SquishId.of("minecraft", "textures/entity/elytra.png");
    //?}

    private final ModelPart wings = createWings();

    public BabyElytraLayer(SquishMobRenderer<T, M> renderer) {
        super(renderer);
    }

    private static ModelPart createWings() {
        MeshDefinition mesh = new MeshDefinition();
        CubeDeformation size = new CubeDeformation(1.0F);
        mesh.getRoot().addOrReplaceChild("left_wing",
                CubeListBuilder.create().texOffs(22, 0).addBox(-10.0F, 0.0F, 0.0F, 10.0F, 20.0F, 2.0F, size),
                PartPose.offsetAndRotation(5.0F, 0.0F, 0.0F, SPREAD, 0.0F, -SPREAD));
        mesh.getRoot().addOrReplaceChild("right_wing",
                CubeListBuilder.create().texOffs(22, 0).mirror().addBox(0.0F, 0.0F, 0.0F, 10.0F, 20.0F, 2.0F, size),
                PartPose.offsetAndRotation(-5.0F, 0.0F, 0.0F, SPREAD, 0.0F, SPREAD));
        return LayerDefinition.create(mesh, 64, 32).bakeRoot();
    }

    @Override
    protected void draw(T mob, RenderCanvas<T> canvas) {
        if (!mob.getItemBySlot(EquipmentSlot.CHEST).is(Items.ELYTRA)) return;
        canvas.matrices.pushPose();
        canvas.matrices.translate(0.0F, 1.501F * (1.0F - SCALE), 0.125F);
        canvas.matrices.scale(SCALE, SCALE, SCALE);
        canvas.part(this.wings, SquishRenderTypes.armor(TEXTURE));
        canvas.matrices.popPose();
    }
}
