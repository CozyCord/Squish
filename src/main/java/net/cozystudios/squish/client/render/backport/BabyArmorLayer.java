package net.cozystudios.squish.client.render.backport;

import net.cozystudios.squish.client.model.backport.BabyArmorModel;
import net.cozystudios.squish.client.model.backport.BabyHumanoidModel;
import net.cozystudios.squish.client.render.RenderCanvas;
import net.cozystudios.squish.client.render.SquishMobRenderer;
import net.cozystudios.squish.client.render.SquishRenderLayers;
import net.cozystudios.squish.client.render.layer.SquishLayer;
import net.minecraft.client.model.ModelPart;
import net.minecraft.client.render.OverlayTexture;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.item.DyeableItem;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Identifier;

import java.util.EnumMap;
import java.util.Map;
import java.util.function.Function;

public class BabyArmorLayer<T extends MobEntity, M extends BabyHumanoidModel<T>> extends SquishLayer<T, M> {

    private final Map<EquipmentSlot, M> models = new EnumMap<>(EquipmentSlot.class);

    public BabyArmorLayer(SquishMobRenderer<T, M> renderer, Function<ModelPart, M> model, boolean piglin) {
        super(renderer);
        for (EquipmentSlot slot : BabyArmor.SLOTS) this.models.put(slot, model.apply(BabyArmorModel.create(slot, piglin)));
    }

    @Override
    protected void draw(T mob, RenderCanvas<T> canvas) {
        for (EquipmentSlot slot : BabyArmor.SLOTS) {
            ItemStack stack = mob.getEquippedStack(slot);
            Identifier material = BabyArmor.getMaterial(stack, slot);
            Identifier texture = material == null ? null : BackportTextures.armor(material);
            if (texture != null) this.drawPiece(canvas, this.models.get(slot), texture, stack);
        }
    }

    private void drawPiece(RenderCanvas<T> canvas, M model, Identifier texture, ItemStack stack) {
        boolean leather = texture.getPath().endsWith("/leather.png");
        int color = leather && stack.getItem() instanceof DyeableItem dyed ? 0xFF000000 | dyed.getColor(stack) : 0xFFFFFFFF;
        canvas.pose(model);
        canvas.model(model, SquishRenderLayers.armor(texture), OverlayTexture.DEFAULT_UV, color);
        if (leather) {
            canvas.model(model, SquishRenderLayers.armor(BackportTextures.of("equipment/humanoid_baby/leather_overlay")), OverlayTexture.DEFAULT_UV, 0xFFFFFFFF);
        }
        if (stack.hasGlint()) canvas.model(model, SquishRenderLayers.armorGlint(), OverlayTexture.DEFAULT_UV, 0xFFFFFFFF);
    }
}
