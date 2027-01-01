package net.cozystudios.squish.client.model;

import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.LivingEntity;
//? if <1.21.2 {
import net.minecraft.client.model.HierarchicalModel;
//?}
//? if >=1.21.2 {
/*import net.cozystudios.squish.client.render.SquishRenderState;
*///?}

import java.util.function.Function;

public abstract class SquishModel<T extends LivingEntity>
        //? if >=1.21.2 {
        /*extends EntityModel<SquishRenderState<T>> {
        *///?} else {
        extends HierarchicalModel<T> {
        //?}

    protected float tickDelta;

    //? if >=1.21.2 {
    /*protected SquishModel(ModelPart root) {
        super(root);
    }

    protected SquishModel(ModelPart root, Function<ResourceLocation, RenderType> renderType) {
        super(root, renderType);
    }

    @Override
    public void setupAnim(SquishRenderState<T> state) {
        super.setupAnim(state);
        this.tickDelta = state.tickDelta;
        if (state.entity == null) {
            this.poseIdle(state.ageInTicks);
        } else {
            this.pose(state.entity, state.walkAnimationPos, state.walkAnimationSpeed, state.ageInTicks, state.yRot, state.xRot);
        }
    }
    *///?} else {
    protected final ModelPart root;

    protected SquishModel(ModelPart root) {
        this.root = root;
    }

    protected SquishModel(ModelPart root, Function<ResourceLocation, RenderType> renderType) {
        super(renderType);
        this.root = root;
    }

    @Override
    public ModelPart root() {
        return this.root;
    }

    @Override
    public void prepareMobModel(T entity, float limbSwing, float limbSwingAmount, float tickDelta) {
        this.tickDelta = tickDelta;
    }

    @Override
    public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        this.pose(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
    }
    //?}

    protected abstract void pose(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch);

    public void poseIdle(float ageInTicks) {
    }
}
