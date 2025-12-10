package org.ubiquitousnull.neoforgetest1_21_1.registries;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import org.ubiquitousnull.neoforgetest1_21_1.Neoforgetest1_21_1;
import org.ubiquitousnull.neoforgetest1_21_1.machine.blockentity.MachineBlockEntity;

public class ModBlockEntities {
	
	public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITIES =
			DeferredRegister.create(Registries.BLOCK_ENTITY_TYPE, "neoforgetest1_21_1");
	
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<MachineBlockEntity>> MACHINE =
			BLOCK_ENTITIES.register("machine",
					() -> BlockEntityType.Builder.of(
									MachineBlockEntity::new,
									ModBlocks.MACHINE_BLOCKS.values().stream()
											.map(DeferredHolder::get)
											.toArray(Block[]::new)
							)
							      .build(null));
	
	public static void register(IEventBus modEventBus) {
		BLOCK_ENTITIES.register(modEventBus);
	}
}
