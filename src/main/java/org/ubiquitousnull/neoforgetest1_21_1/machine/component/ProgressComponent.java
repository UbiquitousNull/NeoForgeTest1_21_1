package org.ubiquitousnull.neoforgetest1_21_1.machine.component;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import org.ubiquitousnull.neoforgetest1_21_1.machine.blockentity.MachineBlockEntity;
import org.ubiquitousnull.neoforgetest1_21_1.machine.recipe.MachineRecipe;
import org.ubiquitousnull.neoforgetest1_21_1.machine.recipe.RecipeBindings;

public class ProgressComponent {
	private int progress;
	private int maxProgress;
	private MachineRecipe currentRecipe;
	
	public void tick(MachineBlockEntity be) {
		Level level = be.getLevel();
		if (level == null || level.isClientSide) return;
		
		// very hardcoded: input=slot0, output=slot1
		InventoryComponent inv = be.getInventory();
		ItemStack input = inv.get(0);
		
		if (currentRecipe == null || !ItemStack.isSameItemSameComponents(input, be.getLastInput())) {
			currentRecipe = RecipeBindings.vanillaSmelting(level, input).orElse(null);
			progress = 0;
			maxProgress = currentRecipe == null ? 0 : currentRecipe.time();
			be.setLastInput(input.copy());
		}
		
		if (currentRecipe == null) return;
		
		if (progress++ >= maxProgress) {
			// complete recipe (no stacking checks here yet – you’ll want to add them)
			inv.set(0, ItemStack.EMPTY);
			inv.set(1, currentRecipe.output().copy());
			progress = 0;
		}
		
		be.setChanged();
	}
	
	public int getProgress() { return progress; }
	public int getMaxProgress() { return maxProgress; }
	// TODO Possible further implementations in ProgressComponent
}
