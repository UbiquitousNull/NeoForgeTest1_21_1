package org.ubiquitousnull.neoforgetest1_21_1.content.machine;

import java.util.List;

public final class Layouts {
	public static final MachineLayout TEST_HEATER = new MachineLayout(
			List.of(
					new SlotDef(56, 35, SlotDef.SlotKind.INPUT, 0),
					new SlotDef(116, 35, SlotDef.SlotKind.OUTPUT, 0)
			),
			true,
			80, 34
	);
}
