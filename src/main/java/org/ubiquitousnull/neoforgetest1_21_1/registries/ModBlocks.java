package org.ubiquitousnull.neoforgetest1_21_1.registries;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import org.ubiquitousnull.neoforgetest1_21_1.Neoforgetest1_21_1;
import org.ubiquitousnull.neoforgetest1_21_1.machine.block.MachineBlockGeneric;

import java.util.HashMap;
import java.util.Map;

public class ModBlocks {
	
	// Register
	public static final DeferredRegister.Blocks MOD_BLOCKS =
			DeferredRegister.createBlocks(Neoforgetest1_21_1.MODID);
	
	public static final Map<ResourceLocation, DeferredHolder<Block, MachineBlockGeneric>> MACHINE_BLOCKS =
			new HashMap<>();
	
	// Mod blocks
	public static final DeferredBlock<Block> EXAMPLE_BLOCK = MOD_BLOCKS.register(
			"example_block", () -> new Block(BlockBehaviour.Properties.of()
			));
	
	public static void register(IEventBus modEventBus) {
		MOD_BLOCKS.register(modEventBus);
	}
}
