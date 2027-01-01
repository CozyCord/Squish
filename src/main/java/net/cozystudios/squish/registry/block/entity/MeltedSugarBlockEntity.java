package net.cozystudios.squish.registry.block.entity;

import net.cozystudios.squish.registry.block.SquishBlocks;
import net.cozystudios.squish.registry.block.MeltedSugarBlock;
import net.cozystudios.squish.util.GameCompat;
import net.cozystudios.squish.util.SavedValues;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
//? if >=1.21.6 {
/*import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
*///?}

public class MeltedSugarBlockEntity extends BlockEntity {

    private static final int HARDEN_TICKS = 1200;

    private int age;

    public MeltedSugarBlockEntity(BlockPos pos, BlockState state) {
        super(SquishBlockEntities.MELTED_SUGAR_BE, pos, state);
    }

    public static void tickServer(Level world, BlockPos pos, BlockState state, MeltedSugarBlockEntity be) {
        if (world.isClientSide() || state.getValue(MeltedSugarBlock.PRESERVED)) return;
        if (++be.age < HARDEN_TICKS) return;
        world.setBlock(pos, SquishBlocks.HARDENED_SUGAR_BLOCK.defaultBlockState(), 3);
        world.playSound(null, pos, GameCompat.AMETHYST_BLOCK_PLACE, SoundSource.BLOCKS, 0.8f, 1.2f);
    }

    //? if >=1.21.6 {
    /*@Override
    protected void saveAdditional(ValueOutput output) {
        super.saveAdditional(output);
        new SavedValues(output).putInt("Age", this.age);
    }

    @Override
    protected void loadAdditional(ValueInput input) {
        super.loadAdditional(input);
        this.age = new SavedValues(input).getInt("Age");
    }
    *///?} else {
    @Override
    protected void saveAdditional(CompoundTag nbt, HolderLookup.Provider registries) {
        super.saveAdditional(nbt, registries);
        new SavedValues(nbt).putInt("Age", this.age);
    }

    @Override
    protected void loadAdditional(CompoundTag nbt, HolderLookup.Provider registries) {
        super.loadAdditional(nbt, registries);
        this.age = new SavedValues(nbt).getInt("Age");
    }
    //?}
}
