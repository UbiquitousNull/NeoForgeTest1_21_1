package org.ubiquitousnull.neoforgetest1_21_1.machine.blockentity;

import net.minecraft.MethodsReturnNonnullByDefault;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import org.ubiquitousnull.neoforgetest1_21_1.content.machine.MachineDef;
import org.ubiquitousnull.neoforgetest1_21_1.machine.block.MachineBlockGeneric;
import org.ubiquitousnull.neoforgetest1_21_1.machine.component.InventoryComponent;
import org.ubiquitousnull.neoforgetest1_21_1.machine.component.ProgressComponent;
import org.ubiquitousnull.neoforgetest1_21_1.machine.menu.MachineMenuGeneric;
import org.ubiquitousnull.neoforgetest1_21_1.registries.ModBlockEntities;

public class MachineBlockEntity extends BlockEntity implements MenuProvider {
	private final MachineDef def;
	private final InventoryComponent inventory = new InventoryComponent(2);
	private final ProgressComponent progress = new ProgressComponent();
	
	private ItemStack lastInput = ItemStack.EMPTY;
	
	public MachineBlockEntity(BlockPos pos, BlockState state) {
		super(ModBlockEntities.MACHINE.get(), pos, state);
		this.def = ((MachineBlockGeneric) state.getBlock()).def();
	}
	
	public InventoryComponent getInventory() { return inventory; }
	public ProgressComponent getProgressComponent() { return progress; }
	
	public ItemStack getLastInput() { return lastInput; }
	public void setLastInput(ItemStack stack) { this.lastInput = stack; }
	
	// called from a level ticker
	public static void serverTick(Level level, BlockPos pos, BlockState state, MachineBlockEntity be) {
		be.progress.tick(be);
	}
	
	@Override
	@MethodsReturnNonnullByDefault
	public Component getDisplayName() {
		return Component.translatable("block.neoforgetest1_21_1." + def.id().getPath());
	}
	
	@Override
	public AbstractContainerMenu createMenu(int id, Inventory inv, Player player) {
		return new MachineMenuGeneric(id, inv, this);
	}
	
	// TODO Implement save/load inventory + progress in NBT
}
