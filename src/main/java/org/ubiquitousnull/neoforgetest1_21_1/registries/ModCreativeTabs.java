package org.ubiquitousnull.neoforgetest1_21_1.registries;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import org.ubiquitousnull.neoforgetest1_21_1.Neoforgetest1_21_1;

public class ModCreativeTabs {
	
	// Register
	public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_MOD_TABS =
			DeferredRegister.create(Registries.CREATIVE_MODE_TAB, Neoforgetest1_21_1.MODID);
	
	// Mod blocks
	@SuppressWarnings("unused")
	public static final DeferredHolder<CreativeModeTab, CreativeModeTab> TEST_MOD_TAB = CREATIVE_MODE_MOD_TABS.register("test_mod_tab", () -> CreativeModeTab.builder().title(Component.translatable("itemGroup.neoforgetest1_21_1")).withTabsBefore(CreativeModeTabs.COMBAT).icon(() -> ModItems.EXAMPLE_ITEM.get().getDefaultInstance()).displayItems((parameters, output) -> {
		output.accept(ModItems.EXAMPLE_ITEM.get());
		output.accept(ModItems.EXAMPLE_BLOCK_ITEM.get());
	}).build());
	
	public static void register(IEventBus modEventBus) {
		CREATIVE_MODE_MOD_TABS.register(modEventBus);
	}
}
