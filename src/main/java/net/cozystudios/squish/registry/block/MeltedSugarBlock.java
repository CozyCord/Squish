package net.cozystudios.squish.registry.block;

import com.mojang.serialization.MapCodec;
import net.cozystudios.squish.registry.block.entity.MeltedSugarBlockEntity;
import net.cozystudios.squish.registry.block.entity.SquishBlockEntities;
import net.cozystudios.squish.util.GameCompat;
import net.cozystudios.squish.util.StackNbt;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.ItemTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.storage.loot.LootParams;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jetbrains.annotations.Nullable;
//? if <1.21.2 {
import net.minecraft.world.ItemInteractionResult;
//?}
//? if >=1.21.5 {
/*import net.minecraft.world.entity.InsideBlockEffectApplier;
*///?}

import java.util.List;

public class MeltedSugarBlock extends BaseEntityBlock {

    private static final VoxelShape COLLISION = Shapes.box(0.0, 0.0, 0.0, 1.0, 0.9375, 1.0);
    public static final BooleanProperty PRESERVED = BooleanProperty.create("preserved");
    //? if >=1.21.2 {
    /*private static final InteractionResult USED = InteractionResult.SUCCESS;
    *///?} else {
    private static final ItemInteractionResult USED = ItemInteractionResult.SUCCESS;
    //?}

    //? if <26.3 {
    public static final MapCodec<MeltedSugarBlock> CODEC = simpleCodec(MeltedSugarBlock::new);

    @Override
    protected MapCodec<? extends BaseEntityBlock> codec() {
        return CODEC;
    }
    //?}

    public MeltedSugarBlock(Properties settings) {
        super(settings);
        this.registerDefaultState(this.stateDefinition.any().setValue(PRESERVED, false));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(PRESERVED);
    }

    @Override
    public RenderShape getRenderShape(BlockState state) {
        return RenderShape.MODEL;
    }

    @Nullable
    @Override
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new MeltedSugarBlockEntity(pos, state);
    }

    @Nullable
    @Override
    public <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level world, BlockState state, BlockEntityType<T> type) {
        return (!state.getValue(PRESERVED) && !world.isClientSide())
                ? createTickerHelper(type, SquishBlockEntities.MELTED_SUGAR_BE, MeltedSugarBlockEntity::tickServer)
                : null;
        
    }

    @Override
    public VoxelShape getCollisionShape(BlockState state, BlockGetter world, BlockPos pos, CollisionContext context) {
        return COLLISION;
    }

    @Override
    public void stepOn(Level world, BlockPos pos, BlockState state, Entity entity) {
        if (!entity.isShiftKeyDown()) {
            entity.setDeltaMovement(entity.getDeltaMovement().multiply(0.4, 1.0, 0.4));
        }
        super.stepOn(world, pos, state, entity);
    }

    @Override
    //? if >=1.21.9 {
    /*protected void entityInside(BlockState state, Level world, BlockPos pos, Entity entity, InsideBlockEffectApplier effects, boolean touching) {
    *///?} elif >=1.21.5 {
    /*protected void entityInside(BlockState state, Level world, BlockPos pos, Entity entity, InsideBlockEffectApplier effects) {
    *///?} else {
    protected void entityInside(BlockState state, Level world, BlockPos pos, Entity entity) {
    //?}
        if (isTouchingSide(pos, entity)) {
            if (entity.getDeltaMovement().y < -0.08D) {
                entity.setDeltaMovement(entity.getDeltaMovement().x * 0.9, -0.05D, entity.getDeltaMovement().z * 0.9);
                entity.resetFallDistance();

                if (world.isClientSide() && world.getRandom().nextFloat() < 0.1F) {
                    world.addParticle(ParticleTypes.LANDING_HONEY, entity.getX(), entity.getY() + 0.1, entity.getZ(), 0.0, 0.0, 0.0);
                }
                if (!world.isClientSide() && world.getRandom().nextFloat() < 0.02F) {
                    world.playSound(null, pos, SoundEvents.HONEY_BLOCK_SLIDE, SoundSource.BLOCKS, 0.2F, 1.0F);
                }
            }
        }
    }

    @Override
    //? if >=1.21.5 {
    /*public void fallOn(Level world, BlockState state, BlockPos pos, Entity entity, double fallDistance) {
    *///?} else {
    public void fallOn(Level world, BlockState state, BlockPos pos, Entity entity, float fallDistance) {
    //?}
        entity.causeFallDamage(fallDistance * 0.2F, 0.0F, world.damageSources().fall());
    }

    @Override
    public void animateTick(BlockState state, Level world, BlockPos pos, RandomSource random) {
        if (!world.isClientSide()) return;

        double x = pos.getX() + 0.5;
        double y = pos.getY() + 0.8;
        double z = pos.getZ() + 0.5;

        if (random.nextFloat() < 0.12f) {
            world.addParticle(ParticleTypes.BUBBLE_POP, x, y + 0.1, z, 0.0, 0.05, 0.0);
        }
        if (random.nextFloat() < 0.03f) {
            world.playLocalSound(x, y, z, GameCompat.HONEY_BLOCK_HIT, SoundSource.BLOCKS, 0.15f, 1.05f + random.nextFloat() * 0.2f, false);
        }
    }

    @Override
    //? if >=1.21.2 {
    /*protected InteractionResult useItemOn(ItemStack stack, BlockState state, Level world, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hit) {
    *///?} else {
    protected ItemInteractionResult useItemOn(ItemStack stack, BlockState state, Level world, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hit) {
    //?}
        if (!state.getValue(PRESERVED) && stack.is(Items.HONEYCOMB)) {
            this.setPreserved(state, world, pos, true);
            stack.consume(1, player);
            return USED;
        }

        if (state.getValue(PRESERVED) && stack.is(ItemTags.AXES)) {
            this.setPreserved(state, world, pos, false);
            if (!world.isClientSide()) stack.hurtAndBreak(1, player, hand == InteractionHand.MAIN_HAND ? EquipmentSlot.MAINHAND : EquipmentSlot.OFFHAND);
            return USED;
        }

        return super.useItemOn(stack, state, world, pos, player, hand, hit);
    }

    private void setPreserved(BlockState state, Level world, BlockPos pos, boolean preserved) {
        world.setBlock(pos, state.setValue(PRESERVED, preserved), 3);
        world.playSound(null, pos, preserved ? GameCompat.WAX_ON : GameCompat.SCRAPE, SoundSource.BLOCKS, 1.0F, 1.0F);
        if (world instanceof ServerLevel server) spawnWaxParticles(server, pos);
    }

    @Override
    protected List<ItemStack> getDrops(BlockState state, LootParams.Builder builder) {
        List<ItemStack> drops = super.getDrops(state, builder);
        if (state.getValue(PRESERVED)) {
            for (ItemStack s : drops) {
                if (s.is(this.asItem())) {
                    StackNbt.putBoolean(s, "Preserved", true);
                }
            }
        }
        return drops;
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext ctx) {
        BlockState base = this.defaultBlockState();
        ItemStack stack = ctx.getItemInHand();
        boolean preserved = StackNbt.getBoolean(stack, "Preserved");
        return base.setValue(PRESERVED, preserved);
    }

    private static void spawnWaxParticles(ServerLevel world, BlockPos pos) {

        double x = pos.getX() + 0.5;
        double y = pos.getY() + 0.5;
        double z = pos.getZ() + 0.5;

        world.sendParticles(GameCompat.dust(0xCFBDDF), x, y, z, 20, 0.5, 0.5, 0.5, 0.05);
    }

    private static boolean isTouchingSide(BlockPos pos, Entity entity) {
        var box = entity.getBoundingBox();
        boolean verticallyOverlaps = box.maxY > pos.getY() && box.minY < pos.getY() + 1.0;
        if (!verticallyOverlaps) return false;

        double cx = entity.getX() - pos.getX();
        double cz = entity.getZ() - pos.getZ();

        return (cx < 0.2 || cx > 0.8 || cz < 0.2 || cz > 0.8);
    }
}
