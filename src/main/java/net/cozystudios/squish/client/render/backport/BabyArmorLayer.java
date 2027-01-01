package net.cozystudios.squish.client.render.backport;

import net.cozystudios.squish.client.model.backport.BabyArmorModel;
import net.cozystudios.squish.client.model.backport.BabyHumanoidModel;
import net.cozystudios.squish.client.render.RenderCanvas;
import net.cozystudios.squish.client.render.SquishMobRenderer;
import net.cozystudios.squish.client.render.SquishRenderTypes;
import net.cozystudios.squish.client.render.layer.SquishLayer;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.DyedItemColor;

import java.util.EnumMap;
import java.util.Map;
import java.util.function.Function;

public class BabyArmorLayer<T extends Mob, M extends BabyHumanoidModel<T>> extends SquishLayer<T, M> {
    private static final int LEATHER = 0xFFA06540;

    private final Map<EquipmentSlot, M> models = new EnumMap<>(EquipmentSlot.class);

    public BabyArmorLayer(SquishMobRenderer<T, M> renderer, Function<ModelPart, M> model, boolean piglin) {
        super(renderer);
        for (EquipmentSlot slot : BabyArmor.SLOTS) this.models.put(slot, model.apply(BabyArmorModel.create(slot, piglin)));
    }

    @Override
    protected void draw(T mob, RenderCanvas<T> canvas) {
        for (EquipmentSlot slot : BabyArmor.SLOTS) {
            ItemStack stack = mob.getItemBySlot(slot);
            ResourceLocation material = BabyArmor.getMaterial(stack, slot);
            ResourceLocation texture = material == null ? null : BackportTextures.armor(material);
            if (texture != null) this.drawPiece(canvas, this.models.get(slot), texture, stack);
        }
    }

    private void drawPiece(RenderCanvas<T> canvas, M model, ResourceLocation texture, ItemStack stack) {
        boolean leather = texture.getPath().endsWith("/leather.png");
        int color = leather ? DyedItemColor.getOrDefault(stack, LEATHER) : 0xFFFFFFFF;
        canvas.pose(model);
        canvas.model(model, SquishRenderTypes.armor(texture), OverlayTexture.NO_OVERLAY, color);
        if (leather) {
            canvas.model(model, SquishRenderTypes.armor(BackportTextures.of("equipment/humanoid_baby/leather_overlay")), OverlayTexture.NO_OVERLAY, 0xFFFFFFFF);
        }
        if (stack.hasFoil()) canvas.model(model, SquishRenderTypes.armorGlint(), OverlayTexture.NO_OVERLAY, 0xFFFFFFFF);
    }
}
