package org.ubiquitousnull.neoforgetest1_21_1.registries;

import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.common.extensions.IMenuTypeExtension;
import net.neoforged.neoforge.network.IContainerFactory;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import org.ubiquitousnull.neoforgetest1_21_1.Neoforgetest1_21_1;
import org.ubiquitousnull.neoforgetest1_21_1.machine.block.MachineBlockGeneric;
import org.ubiquitousnull.neoforgetest1_21_1.machine.blockentity.MachineBlockEntity;
import org.ubiquitousnull.neoforgetest1_21_1.machine.menu.MachineMenuGeneric;

public class ModMenus {
	
	public static final DeferredRegister<MenuType<?>> MOD_MENUS =
			DeferredRegister.create(Registries.MENU, "neoforgetest1_21_1");
	
	public static final DeferredHolder<MenuType<?>, MenuType<MachineMenuGeneric>> MACHINE =
			MOD_MENUS.register("machine",
					() -> IMenuTypeExtension.create((windowId, inv, buf) ->
							                                new MachineMenuGeneric(windowId, inv, buf)
					));
	
	private static <T extends AbstractContainerMenu>DeferredHolder<MenuType<?>, MenuType<T>> registerMenuType(String name, IContainerFactory<T> factory) {
		return MOD_MENUS.register(name, () -> IMenuTypeExtension.create(factory));
	}
	
	public static void register(IEventBus modEventBus) {
		MOD_MENUS.register(modEventBus);
	}
}
