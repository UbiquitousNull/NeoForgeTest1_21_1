package org.ubiquitousnull.neoforgetest1_21_1.registries;

import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import org.ubiquitousnull.neoforgetest1_21_1.Neoforgetest1_21_1;
import org.ubiquitousnull.neoforgetest1_21_1.content.machine.MachineDef;
import org.ubiquitousnull.neoforgetest1_21_1.content.machine.Machines;

public final class ModItems {
	
	// Deferred Register
	public static final DeferredRegister.Items MOD_ITEMS =
			DeferredRegister.createItems(Neoforgetest1_21_1.MODID);
	
	// Items
	static {
		for (MachineDef def : Machines.ALL) {
			MOD_ITEMS.register(def.id().getPath(),
					() -> new BlockItem(
							(Block) ModBlocks.MACHINE_BLOCKS.get(def.id()).get(),
							new Item.Properties()
					));
		}
	}
	
	public static final DeferredItem<Item> EXAMPLE_ITEM = MOD_ITEMS.register(
			"example_item", () -> new Item(new Item.Properties()
			));
	
	// Block Items
	public static final DeferredItem<BlockItem> EXAMPLE_BLOCK_ITEM = MOD_ITEMS.register(
			"example_block", () -> new BlockItem(ModBlocks.EXAMPLE_BLOCK.get(), new Item.Properties()
			));
	
	public static void register(IEventBus modEventBus) {
		MOD_ITEMS.register(modEventBus);
	}
}
