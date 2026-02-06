package net.mcreator.metallurgy.block.entity;

import net.mcreator.metallurgy.init.MetallurgyModBlockEntities;
import net.mcreator.metallurgy.init.MetallurgyModRecipeTypes;
import net.mcreator.metallurgy.recipe.AlloyRecipe;
import net.mcreator.metallurgy.world.inventory.AlloyerGuiMenu;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraftforge.common.ForgeHooks;
import net.minecraftforge.items.ItemStackHandler;

public class AlloyFurnaceBlockEntity extends BlockEntity implements MenuProvider {

	/* ===== CONSTANTS ===== */
	public static final int MAX_PROGRESS = 200;

	/* ===== SLOTS ===== */
	public static final int SLOT_A    = 0;
	public static final int SLOT_B    = 1;
	public static final int SLOT_FUEL = 2;
	public static final int SLOT_OUT  = 3;

	/* ===== INVENTORY ===== */
	private final ItemStackHandler items = new ItemStackHandler(4) {
		@Override
		protected void onContentsChanged(int slot) {
			setChanged();
		}
	};

	/* ===== STATE ===== */
	private int burnTime;
	private int burnTimeTotal;
	private int progress;

	/* ===== DATA SYNC ===== */
	private final ContainerData data = new ContainerData() {
		@Override
		public int get(int index) {
			return switch (index) {
				case 0 -> progress;
				case 1 -> burnTime;
				case 2 -> burnTimeTotal;
				default -> 0;
			};
		}

		@Override
		public void set(int index, int value) {
			switch (index) {
				case 0 -> progress = value;
				case 1 -> burnTime = value;
				case 2 -> burnTimeTotal = value;
			}
		}

		@Override
		public int getCount() {
			return 3;
		}
	};

	public AlloyFurnaceBlockEntity(BlockPos pos, BlockState state) {
		super(MetallurgyModBlockEntities.ALLOY_FURNACE.get(), pos, state);
	}

	/* ===== TICK ===== */

	public static void tick(Level level, BlockPos pos, BlockState state, AlloyFurnaceBlockEntity be) {
		if (!level.isClientSide) {
			be.tickServer();
		}
	}

	private void tickServer() {
		if (level == null) return;

		boolean wasBurning = burnTime > 0;

		if (burnTime > 0) {
			burnTime--;
		}

		AlloyRecipe recipe = getRecipe();

		if (recipe == null || !canSmelt(recipe)) {
			progress = 0;
		} else {
			if (burnTime <= 0) {
				tryConsumeFuel();
			}

			if (burnTime > 0) {
				progress++;
				if (progress >= MAX_PROGRESS) {
					smelt(recipe);
					progress = 0;
				}
			}
		}

		if (wasBurning != (burnTime > 0)) {
			level.setBlock(
					worldPosition,
					getBlockState().setValue(BlockStateProperties.LIT, burnTime > 0),
					3
			);
		}

		if (burnTime > 0) {
			playBurnEffects();
		}
	}

	/* ===== SMELT RULES ===== */

	private boolean canSmelt(AlloyRecipe recipe) {
		if (recipe == null) return false;

		ItemStack output = items.getStackInSlot(SLOT_OUT);
		ItemStack result = recipe.getResult();

		if (output.isEmpty()) return true;
		if (!ItemStack.isSameItemSameTags(output, result)) return false;

		return output.getCount() + result.getCount() <= output.getMaxStackSize();
	}

	private void smelt(AlloyRecipe recipe) {
		items.getStackInSlot(SLOT_A).shrink(recipe.getCountA());
		items.getStackInSlot(SLOT_B).shrink(recipe.getCountB());
		items.insertItem(SLOT_OUT, recipe.getResult().copy(), false);
	}

	/* ===== FUEL ===== */

	private void tryConsumeFuel() {
		ItemStack fuel = items.getStackInSlot(SLOT_FUEL);
		int burn = ForgeHooks.getBurnTime(fuel, RecipeType.SMELTING);

		if (burn > 0) {
			burnTime = burnTimeTotal = burn;
			fuel.shrink(1);
			items.setStackInSlot(SLOT_FUEL, fuel);
		}
	}

	/* ===== RECIPE ===== */

	private AlloyRecipe getRecipe() {
		if (level == null) return null;

		SimpleContainer inv = new SimpleContainer(2);
		inv.setItem(0, items.getStackInSlot(SLOT_A));
		inv.setItem(1, items.getStackInSlot(SLOT_B));

		return level.getRecipeManager()
				.getRecipeFor(MetallurgyModRecipeTypes.ALLOYING.get(), inv, level)
				.orElse(null);
	}

	/* ===== EFFECTS ===== */

	private void playBurnEffects() {
		if (level == null || !level.isClientSide) return;

		if (level.random.nextInt(10) == 0) {
			level.playLocalSound(
					worldPosition.getX() + 0.5,
					worldPosition.getY(),
					worldPosition.getZ() + 0.5,
					SoundEvents.FURNACE_FIRE_CRACKLE,
					SoundSource.BLOCKS,
					0.5F,
					1.0F,
					false
			);
		}

		double x = worldPosition.getX() + 0.5;
		double y = worldPosition.getY() + 1.0;
		double z = worldPosition.getZ() + 0.5;

		level.addParticle(ParticleTypes.SMOKE, x, y, z, 0, 0.02, 0);
		level.addParticle(ParticleTypes.FLAME, x, y, z, 0, 0.01, 0);
	}

	/* ===== MENU ===== */

	@Override
	public AbstractContainerMenu createMenu(int id, Inventory inv, Player player) {
		return new AlloyerGuiMenu(id, inv, this, data);
	}

	@Override
	public Component getDisplayName() {
		return Component.translatable("container.metallurgy.alloy_furnace");
	}

	public ItemStackHandler getItemHandler() {
		return items;
	}

	public ContainerData getData() {
		return data;
	}

	/* ===== NBT ===== */

	@Override
	protected void saveAdditional(CompoundTag tag) {
		super.saveAdditional(tag);
		tag.put("Items", items.serializeNBT());
		tag.putInt("BurnTime", burnTime);
		tag.putInt("BurnTotal", burnTimeTotal);
		tag.putInt("Progress", progress);
	}

	@Override
	public void load(CompoundTag tag) {
		super.load(tag);
		items.deserializeNBT(tag.getCompound("Items"));
		burnTime = tag.getInt("BurnTime");
		burnTimeTotal = tag.getInt("BurnTotal");
		progress = tag.getInt("Progress");
	}
}
