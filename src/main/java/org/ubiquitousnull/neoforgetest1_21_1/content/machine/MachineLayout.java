package org.ubiquitousnull.neoforgetest1_21_1.content.machine;

import java.util.List;

public record MachineLayout(
		List<SlotDef> itemSlots,
		boolean showEnergyBar,
		int progressX, int progressY
) {}
