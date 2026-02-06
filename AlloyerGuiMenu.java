package net.mcreator.metallurgy.world.inventory;

import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.inventory.Slot;

import net.minecraftforge.items.ItemStackHandler;
import net.minecraftforge.items.SlotItemHandler;

import net.mcreator.metallurgy.block.entity.AlloyFurnaceBlockEntity;
import net.mcreator.metallurgy.init.MetallurgyModMenus;

public class AlloyerGuiMenu extends AbstractContainerMenu {

	private final AlloyFurnaceBlockEntity be;
	private final ContainerData data;

	public AlloyerGuiMenu(
			int id,
			Inventory playerInv,
			AlloyFurnaceBlockEntity be,
			ContainerData data
	) {
		super(MetallurgyModMenus.ALLOYER_GUI.get(), id);
		this.be = be;
		this.data = data;

		ItemStackHandler items = be.getItemHandler();

		/* === MACHINE SLOTS === */
		addSlot(new SlotItemHandler(items, 0, 30, 35)); // Input A
		addSlot(new SlotItemHandler(items, 1, 48, 35)); // Input B
		addSlot(new SlotItemHandler(items, 2, 39, 63)); // Fuel
		addSlot(new SlotItemHandler(items, 3, 116, 35)); // Output

		/* === PLAYER INVENTORY === */
		for (int row = 0; row < 3; ++row) {
			for (int col = 0; col < 9; ++col) {
				addSlot(new Slot(
						playerInv,
						col + row * 9 + 9,
						8 + col * 18,
						84 + row * 18
				));
			}
		}

		for (int col = 0; col < 9; ++col) {
			addSlot(new Slot(playerInv, col, 8 + col * 18, 142));
		}

		addDataSlots(data); // 🔥 REQUIRED
	}

	/* ================= GUI HELPERS ================= */

	public boolean isBurning() {
		return data.get(1) > 0;
	}

	public int getBurnScaled(int pixels) {
		int burn = data.get(1);
		int total = data.get(2);
		return total == 0 ? 0 : burn * pixels / total;
	}

	public int getProgressScaled(int pixels) {
		int progress = data.get(0);
		int max = 200; // recipe smelt time baseline
		return progress * pixels / max;
	}

	/* ================= REQUIRED OVERRIDES ================= */

	@Override
	public boolean stillValid(Player player) {
		return true;
	}

	@Override
	public net.minecraft.world.item.ItemStack quickMoveStack(Player player, int index) {
		return net.minecraft.world.item.ItemStack.EMPTY;
	}
}
