package org.ubiquitousnull.neoforgetest1_21_1.content.machine;

public record SlotDef(int x, int y, SlotKind kind, int index) {
	public enum SlotKind { INPUT, OUTPUT }
}
