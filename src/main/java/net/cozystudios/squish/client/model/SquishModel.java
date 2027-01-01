package net.cozystudios.squish.client.model;

import net.minecraft.client.model.ModelPart;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.entity.model.SinglePartEntityModel;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.Identifier;

import java.util.function.Function;

public abstract class SquishModel<T extends LivingEntity> extends SinglePartEntityModel<T> {

    protected float tickDelta;

    protected final ModelPart root;

    protected SquishModel(ModelPart root) {
        this.root = root;
    }

    protected SquishModel(ModelPart root, Function<Identifier, RenderLayer> renderType) {
        super(renderType);
        this.root = root;
    }

    @Override
    public ModelPart getPart() {
        return this.root;
    }

    @Override
    public void animateModel(T entity, float limbSwing, float limbSwingAmount, float tickDelta) {
        this.tickDelta = tickDelta;
    }

    @Override
    public void setAngles(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        this.pose(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
    }

    protected abstract void pose(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch);
}
