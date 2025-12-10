package org.ubiquitousnull.neoforgetest1_21_1.machine.menu;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import org.ubiquitousnull.neoforgetest1_21_1.machine.blockentity.MachineBlockEntity;
import org.ubiquitousnull.neoforgetest1_21_1.registries.ModMenus;

import javax.annotation.ParametersAreNonnullByDefault;

public class MachineMenuGeneric extends AbstractContainerMenu {
	private final MachineBlockEntity be;
	
	public MachineMenuGeneric(int windowId, Inventory playerInv, FriendlyByteBuf buf) {
		this(windowId, playerInv, getBlockEntity(playerInv.player, buf));
	}
	
	public MachineMenuGeneric(int windowId, Inventory playerInv, MachineBlockEntity be) {
		super(ModMenus.MACHINE.get(), windowId);
		this.be = be;
		
		// TODO: add machine slots + player inventory slots here
	}
	
	private static MachineBlockEntity getBlockEntity(Player player, FriendlyByteBuf buf) {
		BlockPos pos = buf.readBlockPos();
		Level level = player.level();
		BlockEntity be = level.getBlockEntity(pos);
		if (be instanceof MachineBlockEntity machine) {
			return machine;
		}
		throw new IllegalStateException("MachineBlockEntity not found at " + pos);
	}
	
	@Override
	public ItemStack quickMoveStack(Player playerIn, int pIndex) {
		return new ItemStack((Holder<Item>) null);
	}
	
	@Override
	@ParametersAreNonnullByDefault
	public boolean stillValid(Player player) {
		return true; // tighten later
	}
	// TODO Implement generic menu
}
