package net.cozystudios.squish.client.render.backport;

import net.cozystudios.squish.client.model.SquishModel;
import net.cozystudios.squish.client.model.backport.WearsHead;
import net.cozystudios.squish.client.render.RenderCanvas;
import net.cozystudios.squish.client.render.SquishMobRenderer;
import net.cozystudios.squish.client.render.SquishRenderLayers;
import net.cozystudios.squish.client.render.layer.SquishLayer;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.util.Identifier;
import net.minecraft.village.VillagerDataContainer;

import java.util.Set;

public class BabyVillagerTypeLayer<T extends MobEntity & VillagerDataContainer, M extends SquishModel<T> & WearsHead> extends SquishLayer<T, M> {
    private static final Set<String> HATS = Set.of("librarian", "shepherd", "farmer", "fisherman", "fletcher");
    private static final Set<String> HOODED_TYPES = Set.of("desert", "snow");

    private final String folder;
    private final M hatless;

    public BabyVillagerTypeLayer(SquishMobRenderer<T, M> renderer, String folder, M hatless) {
        super(renderer);
        this.folder = folder;
        this.hatless = hatless;
        hatless.getHead().visible = false;
    }

    @Override
    protected void draw(T villager, RenderCanvas<T> canvas) {
        Identifier texture = villager.isInvisible() ? null : BackportTextures.villagerType(this.folder, villager);
        if (texture == null) return;
        M model = this.showsHat(villager, texture) ? this.getContextModel() : this.hatless;
        if (model == this.hatless) canvas.pose(model);
        canvas.model(model, SquishRenderLayers.cutout(texture), canvas.hurtOverlay, 0xFFFFFFFF);
    }

    private boolean showsHat(T villager, Identifier texture) {
        String profession = BackportTextures.getProfession(villager);
        if (!profession.equals("butcher")) return !HATS.contains(profession);
        if (!this.folder.equals("villager")) return true;
        String type = texture.getPath();
        return !HOODED_TYPES.contains(type.substring(type.lastIndexOf('/') + 1, type.length() - 4));
    }
}
