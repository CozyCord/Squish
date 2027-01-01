package net.cozystudios.squish.client.guidebook;

import net.cozystudios.squish.loader.Platform;
import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import net.cozystudios.squish.Squish;
import net.cozystudios.squish.util.SquishId;
import net.minecraft.client.MinecraftClient;
import org.jetbrains.annotations.Nullable;

import java.io.IOException;
import java.io.Reader;
import java.util.List;

public final class Guidebook {

    private static final Gson GSON = new Gson();

    public String title = "";
    public String subtitle = "";
    public String intro = "";
    public List<Page> pages = List.of();

    public static Guidebook load() {
        try (Reader reader = MinecraftClient.getInstance().getResourceManager().openAsReader(SquishId.of("squish", "guidebook.json"))) {
            Guidebook book = GSON.fromJson(reader, Guidebook.class);
            book.pages = book.pages.stream().filter(Page::isAvailable).toList();
            return book;
        } catch (IOException e) {
            Squish.LOGGER.error("Failed to load the guidebook", e);
            return new Guidebook();
        }
    }

    public static final class Page {
        public String type = "";
        public String title = "";
        public String text = "";
        public String item = "";
        public String entity = "";
        public String result = "";
        public List<String> ingredients = List.of();
        public float scale = 1.0F;
        @Nullable
        public String chapter;
        @Nullable
        public String icon;
        @Nullable
        public String mod;
        @SerializedName("without_mod")
        @Nullable
        public String withoutMod;

        private boolean isAvailable() {
            return (this.mod == null || Platform.isModLoaded(this.mod))
                    && (this.withoutMod == null || !Platform.isModLoaded(this.withoutMod));
        }
    }
}
