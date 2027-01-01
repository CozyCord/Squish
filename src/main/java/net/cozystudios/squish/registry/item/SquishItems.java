package net.cozystudios.squish.registry.item;

import net.cozystudios.squish.registry.block.SquishBlocks;
import net.cozystudios.squish.registry.entity.CandyEssence;
import net.cozystudios.squish.util.SquishId;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;

import java.util.function.BiFunction;
import java.util.function.Function;
//? if >=1.21.2 {
/*import net.minecraft.world.item.component.Consumables;
*///?}

public final class SquishItems {

    public static final Item SQUISH_CANDY = registerCandy("squish_candy", 4, 2.0f, SquishCandyItem::new);
    public static final Item LOLLIPOP = registerCandy("lollipop", 2, 1.0f, SquishBaseItem::new);
    public static final Item SQUISH_ESSENCE = register("squish_essence", settings -> new SquishEssenceItem(settings.stacksTo(16)));
    public static final Item HARDENED_SUGAR_SHARD = register("hardened_sugar_shard", SquishBaseItem::new);
    public static final Item SQUISH_GUIDEBOOK = register("squish_guidebook", settings -> new SquishGuidebookItem(settings.stacksTo(1)));
    public static final Item BITTER_SUGAR_SHARD = register("bitter_sugar_shard", SquishBaseItem::new);
    public static final Item BITTER_CANDY = registerCandy("bitter_candy", 1, 0.5f, BitterCandyItem::new);
    public static final Item EXPLOSIVE_ESSENCE = registerEssence("explosive_essence", CandyEssence.EXPLOSIVE);
    public static final Item EXPLOSIVE_CANDY = registerCandy("explosive_candy", 2, 1.0f, ExplosiveCandyItem::new);
    public static final Item POPPY_ESSENCE = registerEssence("poppy_essence", CandyEssence.POPPY);
    public static final Item POPPY_CANDY = registerCandy("poppy_candy", 3, 1.5f, PoppyCandyItem::new);
    public static final Item ENDER_ESSENCE = registerEssence("ender_essence", CandyEssence.ENDER);
    public static final Item ENDER_CANDY = registerCandy("ender_candy", 3, 1.5f, EnderCandyItem::new);
    public static final Item SKELLY_ESSENCE = registerEssence("skelly_essence", CandyEssence.SKELLY);
    public static final Item SKELLY_CANDY = registerCandy("skelly_candy", 3, 1.5f, SkellyCandyItem::new);
    public static final Item SCULK_ESSENCE = registerEssence("sculk_essence", CandyEssence.SCULK);
    public static final Item SCULK_CANDY = registerCandy("sculk_candy", 3, 1.5f, SculkCandyItem::new);
    public static final Item DRAGON_ESSENCE = registerEssence("dragon_essence", CandyEssence.DRAGON);
    public static final Item DRAGON_CANDY = registerCandy("dragon_candy", 3, 1.5f, DragonCandyItem::new);
    public static final Item WITHER_ESSENCE = registerEssence("wither_essence", CandyEssence.WITHER);
    public static final Item WITHER_CANDY = registerCandy("wither_candy", 3, 1.5f, WitherCandyItem::new);
    public static final Item WARDEN_HEART = register("warden_heart", settings -> new SquishBaseItem(settings.fireResistant()));

    private SquishItems() {}

    private static Item.Properties createItemSettings(String name) {
        Item.Properties settings = new Item.Properties();
        //? if >=1.21.2 {
        /*settings.setId(ResourceKey.create(Registries.ITEM, SquishId.of(name)));
        *///?}
        return settings;
    }

    private static Item register(String name, Function<Item.Properties, Item> item) {
        return Registry.register(BuiltInRegistries.ITEM, SquishId.of(name), item.apply(createItemSettings(name)));
    }

    private static Item registerEssence(String name, CandyEssence essence) {
        return register(name, settings -> new CandyEssenceItem(essence, settings.stacksTo(16)));
    }

    private static Item registerCandy(String name, int nutrition, float saturation, Function<Item.Properties, Item> item) {
        FoodProperties.Builder food = new FoodProperties.Builder().nutrition(nutrition).saturationModifier(saturation).alwaysEdible();
        //? if >=1.21.2 {
        /*return register(name, settings -> item.apply(settings.food(food.build(), Consumables.DRIED_KELP)));
        *///?} else {
        return register(name, settings -> item.apply(settings.food(food.fast().build())));
        //?}
    }

    private static void registerBlock(String name, Block block, BiFunction<Block, Item.Properties, Item> item) {
        Item.Properties settings = createItemSettings(name);
        //? if >=1.21.2 {
        /*settings.useBlockDescriptionPrefix();
        *///?}
        Registry.register(BuiltInRegistries.ITEM, SquishId.of(name), item.apply(block, settings));
    }

    public static void register() {
        registerBlock("melted_sugar", SquishBlocks.MELTED_SUGAR_BLOCK, MeltedSugarBlockItem::new);
        registerBlock("hardened_sugar", SquishBlocks.HARDENED_SUGAR_BLOCK, SquishBaseBlockItem::new);
        registerBlock("baby_dragon_egg", SquishBlocks.BABY_DRAGON_EGG, (block, settings) -> new SquishBaseBlockItem(block, settings.fireResistant()));
        registerBlock("baby_wither_skull", SquishBlocks.BABY_WITHER_SKULL, (block, settings) -> new SquishBaseBlockItem(block, settings.fireResistant()));
    }
}
