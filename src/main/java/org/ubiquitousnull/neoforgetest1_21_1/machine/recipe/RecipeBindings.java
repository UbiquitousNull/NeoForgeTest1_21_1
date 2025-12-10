package org.ubiquitousnull.neoforgetest1_21_1.machine.recipe;

import net.minecraft.world.SimpleContainer;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.*;
import net.minecraft.world.level.Level;

import java.util.Optional;

public class RecipeBindings {
	public static Optional<MachineRecipe> vanillaSmelting(Level level, ItemStack input) {
		if (input.isEmpty()) return Optional.empty();
		
		// Furnace-style RecipeInput for a single stack
		SingleRecipeInput recipeInput = new SingleRecipeInput(input);
		
		Optional<RecipeHolder<SmeltingRecipe>> holder =
				level.getRecipeManager().getRecipeFor(
						RecipeType.SMELTING,   // RecipeType<SmeltingRecipe>
						recipeInput,           // I extends RecipeInput
						level
				);
		
		return holder
				       .map(RecipeHolder::value)  // unwrap to SmeltingRecipe
				       .map(recipe -> new MachineRecipe(
						       recipe.getResultItem(level.registryAccess()),
						       recipe.getCookingTime(),
						       recipe.getExperience()
				       ));
	}
}
