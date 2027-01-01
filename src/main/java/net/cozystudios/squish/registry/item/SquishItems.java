package net.cozystudios.squish.registry.item;

import net.cozystudios.squish.loader.Platform;
import net.cozystudios.squish.registry.block.SquishBlocks;
import net.cozystudios.squish.util.SquishId;
//? if >1.20.4 {
/*import net.minecraft.component.type.FoodComponent;
*///?} else {
import net.minecraft.item.FoodComponent;
//?}
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;

public final class SquishItems {

    //? if >1.20.4 {
    /*public static final FoodComponent LOLLIPOP_FOOD = new FoodComponent.Builder()
            .nutrition(2).saturationModifier(1.0f).snack().alwaysEdible().build();

    public static final FoodComponent SQUISH_CANDY_FOOD = new FoodComponent.Builder()
            .nutrition(4).saturationModifier(2.0f).snack().alwaysEdible().build();

    public static final FoodComponent BITTER_CANDY_FOOD = new FoodComponent.Builder()
            .nutrition(1).saturationModifier(0.5f).snack().alwaysEdible().build();

    public static final FoodComponent EXPLOSIVE_CANDY_FOOD = new FoodComponent.Builder()
            .nutrition(2).saturationModifier(1.0f).snack().alwaysEdible().build();

    public static final FoodComponent POPPY_CANDY_FOOD = new FoodComponent.Builder()
            .nutrition(3).saturationModifier(1.5f).snack().alwaysEdible().build();

    public static final FoodComponent ENDER_CANDY_FOOD = new FoodComponent.Builder()
            .nutrition(3).saturationModifier(1.5f).snack().alwaysEdible().build();

    public static final FoodComponent SKELLY_CANDY_FOOD = new FoodComponent.Builder()
            .nutrition(3).saturationModifier(1.5f).snack().alwaysEdible().build();

    public static final FoodComponent SCULK_CANDY_FOOD = new FoodComponent.Builder()
            .nutrition(3).saturationModifier(1.5f).snack().alwaysEdible().build();

    public static final FoodComponent DRAGON_CANDY_FOOD = new FoodComponent.Builder()
            .nutrition(3).saturationModifier(1.5f).snack().alwaysEdible().build();

    public static final FoodComponent WITHER_CANDY_FOOD = new FoodComponent.Builder()
            .nutrition(3).saturationModifier(1.5f).snack().alwaysEdible().build();
    *///?} else {
    public static final FoodComponent LOLLIPOP_FOOD = new FoodComponent.Builder()
            .hunger(2).saturationModifier(1.0f).snack().alwaysEdible().build();

    public static final FoodComponent SQUISH_CANDY_FOOD = new FoodComponent.Builder()
            .hunger(4).saturationModifier(2.0f).snack().alwaysEdible().build();

    public static final FoodComponent BITTER_CANDY_FOOD = new FoodComponent.Builder()
            .hunger(1).saturationModifier(0.5f).snack().alwaysEdible().build();

    public static final FoodComponent EXPLOSIVE_CANDY_FOOD = new FoodComponent.Builder()
            .hunger(2).saturationModifier(1.0f).snack().alwaysEdible().build();

    public static final FoodComponent POPPY_CANDY_FOOD = new FoodComponent.Builder()
            .hunger(3).saturationModifier(1.5f).snack().alwaysEdible().build();

    public static final FoodComponent ENDER_CANDY_FOOD = new FoodComponent.Builder()
            .hunger(3).saturationModifier(1.5f).snack().alwaysEdible().build();

    public static final FoodComponent SKELLY_CANDY_FOOD = new FoodComponent.Builder()
            .hunger(3).saturationModifier(1.5f).snack().alwaysEdible().build();

    public static final FoodComponent SCULK_CANDY_FOOD = new FoodComponent.Builder()
            .hunger(3).saturationModifier(1.5f).snack().alwaysEdible().build();

    public static final FoodComponent DRAGON_CANDY_FOOD = new FoodComponent.Builder()
            .hunger(3).saturationModifier(1.5f).snack().alwaysEdible().build();

    public static final FoodComponent WITHER_CANDY_FOOD = new FoodComponent.Builder()
            .hunger(3).saturationModifier(1.5f).snack().alwaysEdible().build();
    //?}

    public static final Item SQUISH_CANDY = register("squish_candy", new SquishCandyItem(new Item.Settings().maxCount(64).food(SQUISH_CANDY_FOOD)));
    public static final Item LOLLIPOP = register("lollipop", new BlankLollipopItem(new Item.Settings().maxCount(64).food(LOLLIPOP_FOOD)));
    public static final Item SQUISH_ESSENCE = register("squish_essence", new SquishEssenceItem(new Item.Settings().maxCount(16)));
    public static final Item HARDENED_SUGAR_SHARD = register("hardened_sugar_shard", new SquishBaseItem(new Item.Settings()));
    public static final Item SQUISH_GUIDEBOOK = register("squish_guidebook", new SquishGuidebookItem(new Item.Settings().maxCount(1)));
    public static final Item BITTER_SUGAR_SHARD = register("bitter_sugar_shard", new BitterSugarShardItem(new Item.Settings()));
    public static final Item BITTER_CANDY = register("bitter_candy", new BitterCandyItem(new Item.Settings().maxCount(64).food(BITTER_CANDY_FOOD)));
    public static final Item EXPLOSIVE_ESSENCE = register("explosive_essence", new ExplosiveEssenceItem(new Item.Settings().maxCount(16)));
    public static final Item EXPLOSIVE_CANDY = register("explosive_candy", new ExplosiveCandyItem(new Item.Settings().maxCount(64).food(EXPLOSIVE_CANDY_FOOD)));
    public static final Item POPPY_ESSENCE = register("poppy_essence", new PoppyEssenceItem(new Item.Settings().maxCount(16)));
    public static final Item POPPY_CANDY = register("poppy_candy", new PoppyCandyItem(new Item.Settings().maxCount(64).food(POPPY_CANDY_FOOD)));
    public static final Item ENDER_ESSENCE = register("ender_essence", new EnderEssenceItem(new Item.Settings().maxCount(16)));
    public static final Item ENDER_CANDY = register("ender_candy", new EnderCandyItem(new Item.Settings().maxCount(64).food(ENDER_CANDY_FOOD)));
    public static final Item SKELLY_ESSENCE = register("skelly_essence", new SkellyEssenceItem(new Item.Settings().maxCount(16)));
    public static final Item SKELLY_CANDY = register("skelly_candy", new SkellyCandyItem(new Item.Settings().maxCount(64).food(SKELLY_CANDY_FOOD)));
    public static final Item SCULK_ESSENCE = register("sculk_essence", new SculkEssenceItem(new Item.Settings().maxCount(16)));
    public static final Item SCULK_CANDY = register("sculk_candy", new SculkCandyItem(new Item.Settings().maxCount(64).food(SCULK_CANDY_FOOD)));
    public static final Item DRAGON_ESSENCE = register("dragon_essence", new DragonEssenceItem(new Item.Settings().maxCount(16)));
    public static final Item DRAGON_CANDY = register("dragon_candy", new DragonCandyItem(new Item.Settings().maxCount(64).food(DRAGON_CANDY_FOOD)));
    public static final Item WITHER_ESSENCE = register("wither_essence", new WitherEssenceItem(new Item.Settings().maxCount(16)));
    public static final Item WITHER_CANDY = register("wither_candy", new WitherCandyItem(new Item.Settings().maxCount(64).food(WITHER_CANDY_FOOD)));
    public static final Item WARDEN_HEART = register("warden_heart", new SquishBaseItem(new Item.Settings().fireproof()));

    private SquishItems() {}

    private static Item register(String name, Item item) {
        return Platform.register(Registries.ITEM, SquishId.of(name), item);
    }

    public static void register() {
        register("melted_sugar", new MeltedSugarBlockItem(SquishBlocks.MELTED_SUGAR_BLOCK, new Item.Settings()));
        register("hardened_sugar", new SquishBaseBlockItem(SquishBlocks.HARDENED_SUGAR_BLOCK, new Item.Settings()));
        register("baby_dragon_egg", new FireproofBlockItem(SquishBlocks.BABY_DRAGON_EGG, new Item.Settings()));
        register("baby_wither_skull", new FireproofBlockItem(SquishBlocks.BABY_WITHER_SKULL, new Item.Settings()));
    }
}
