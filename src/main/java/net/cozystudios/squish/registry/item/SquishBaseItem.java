package net.cozystudios.squish.registry.item;

import net.minecraft.ChatFormatting;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.TextColor;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
//? if <1.21.2 {
import net.minecraft.world.InteractionResultHolder;
//?}

public class SquishBaseItem extends Item {
    protected static final int MAGENTA = 0xDF3C73;
    protected static final int LILAC = 0xCFBDDF;
    protected static final int POPPY_RED = 0xED1C24;
    protected static final int TNT_RED = 0xDB2E00;
    protected static final int DARK_GRAY = 0x555555;
    protected static final int ENDER_PURPLE = 0xCC00FA;
    protected static final int SKELETON_WHITE = 0xE0DED8;
    protected static final int SCULK_TEAL = 0x009295;
    protected static final int DRAGON_PURPLE = 0x9600BC;
    protected static final int WITHER_GRAY = 0x8A8A94;

    public SquishBaseItem(Properties settings) {
        super(settings);
    }

    @Override
    public Component getName(ItemStack stack) {
        return applySquishStyle(super.getName(stack));
    }

    //? if >=1.21.2 {
    /*@Override
    public final InteractionResult use(Level world, Player user, InteractionHand hand) {
        return this.onUse(world, user, hand);
    }

    protected InteractionResult onUse(Level world, Player user, InteractionHand hand) {
        return super.use(world, user, hand);
    }
    *///?} else {
    @Override
    public final InteractionResultHolder<ItemStack> use(Level world, Player user, InteractionHand hand) {
        InteractionResult result = this.onUse(world, user, hand);
        return new InteractionResultHolder<>(result, user.getItemInHand(hand));
    }

    protected InteractionResult onUse(Level world, Player user, InteractionHand hand) {
        return super.use(world, user, hand).getResult();
    }
    //?}
    

    public static boolean isEdible(ItemStack stack) {
        return stack.getItem() instanceof SquishBaseItem && stack.has(DataComponents.FOOD);
    }

    public static Component applySquishStyle(Component original) {
        String plainString = original.getString();
        String plain = plainString.toLowerCase();

        int color = MAGENTA;

        if (plain.contains("lollipop") || plain.contains("melted sugar") || plain.contains("hardened sugar")) {
            color = LILAC;
        } else if (plain.contains("squish") || plain.contains("manual")) {
            color = MAGENTA;
        } else if (plain.contains("poppy")) {
            color = POPPY_RED;
        } else if (plain.contains("explosive")) {
            color = TNT_RED;
        } else if (plain.contains("bitter")) {
            color = DARK_GRAY;
        } else if (plain.contains("dragon")) {
            color = DRAGON_PURPLE;
        } else if (plain.contains("wither")) {
            color = WITHER_GRAY;
        } else if (plain.contains("ender")) {
            color = ENDER_PURPLE;
        } else if (plain.contains("skelly")) {
            color = SKELETON_WHITE;
        } else if (plain.contains("sculk") || plain.contains("warden")) {
            color = SCULK_TEAL;
        }

        final int finalColor = color;
        return Component.literal(plainString)
                .withStyle(ChatFormatting.BOLD)
                .withStyle(style -> style.withColor(TextColor.fromRgb(finalColor)));
    }
}
