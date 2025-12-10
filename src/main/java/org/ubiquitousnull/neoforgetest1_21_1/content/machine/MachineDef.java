package org.ubiquitousnull.neoforgetest1_21_1.content.machine;

import net.minecraft.resources.ResourceLocation;

public record MachineDef (
	ResourceLocation id,
	MachineTier tier,
	MachineKind kind,
	MachineLayout layout
	// TODO Implement further definition. E.g., energy.
) {}
