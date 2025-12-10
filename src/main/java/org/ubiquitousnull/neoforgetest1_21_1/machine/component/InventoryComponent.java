package org.ubiquitousnull.neoforgetest1_21_1.machine.component;

import net.minecraft.core.NonNullList;
import net.minecraft.world.item.ItemStack;

public class InventoryComponent {
	private final NonNullList<ItemStack> items;
	
	public InventoryComponent(int size) {
		this.items = NonNullList.withSize(size, ItemStack.EMPTY);
	}
	
	public ItemStack get(int slot) { return items.get(slot); }
	public void set(int slot, ItemStack stack) { items.set(slot, stack); }
	public int size() { return items.size(); }
	
	// TODO expose as IItemHandler or Container as needed
}
