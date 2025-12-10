package org.ubiquitousnull.neoforgetest1_21_1.content.machine;

import net.minecraft.resources.ResourceLocation;

import java.util.List;

public final class Machines {
	
	public static final MachineDef TEST_HEATER =
			new MachineDef(
					new ResourceLocation("neoforgetest1_21_1", "test_heater"),
					MachineTier.LOW,
					MachineKind.FURNACE,
					Layouts.TEST_HEATER
			);
	
	public static final List<MachineDef> ALL = List.of(
			TEST_HEATER
	);
}
