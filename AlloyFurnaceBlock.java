package net.mcreator.metallurgy.block;

import net.mcreator.metallurgy.block.entity.AlloyFurnaceBlockEntity;
import net.mcreator.metallurgy.init.MetallurgyModBlockEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.phys.BlockHitResult;

public class AlloyFurnaceBlock extends BaseEntityBlock {

	public AlloyFurnaceBlock() {
		super(Properties.of()
				.strength(3.5F)
				.requiresCorrectToolForDrops()
				.lightLevel(state -> state.getValue(BlockStateProperties.LIT) ? 13 : 0)
		);
		registerDefaultState(this.stateDefinition.any()
				.setValue(BlockStateProperties.LIT, false)
				.setValue(BlockStateProperties.HORIZONTAL_FACING, Direction.NORTH)
		);
	} // ✅ CONSTRUCTOR CLOSED PROPERLY

	@Override
	public RenderShape getRenderShape(BlockState state) {
		return RenderShape.MODEL;
	}

	@Override
	protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
		builder.add(BlockStateProperties.LIT, BlockStateProperties.HORIZONTAL_FACING);
	}

	@Override
	public BlockState getStateForPlacement(BlockPlaceContext context) {
		return this.defaultBlockState()
				.setValue(
						BlockStateProperties.HORIZONTAL_FACING,
						context.getHorizontalDirection().getOpposite()
				);
	}

	@Override
	public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
		return new AlloyFurnaceBlockEntity(pos, state);
	}

	@Override
	public InteractionResult use(
			BlockState state,
			Level level,
			BlockPos pos,
			Player player,
			InteractionHand hand,
			BlockHitResult hit
	) {
		if (!level.isClientSide) {
			BlockEntity be = level.getBlockEntity(pos);
			if (be instanceof MenuProvider provider) {
				player.openMenu(provider);
			}
		}
		return InteractionResult.sidedSuccess(level.isClientSide);
	}

	@Override
	public <T extends BlockEntity> BlockEntityTicker<T> getTicker(
			Level level,
			BlockState state,
			BlockEntityType<T> type
	) {
		return level.isClientSide
				? null
				: createTickerHelper(
				type,
				MetallurgyModBlockEntities.ALLOY_FURNACE.get(),
				AlloyFurnaceBlockEntity::tick
		);
	}
}
