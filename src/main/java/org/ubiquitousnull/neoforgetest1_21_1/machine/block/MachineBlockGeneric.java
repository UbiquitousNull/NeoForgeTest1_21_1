package org.ubiquitousnull.neoforgetest1_21_1.machine.block;

import net.minecraft.MethodsReturnNonnullByDefault;
import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.ItemInteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import org.ubiquitousnull.neoforgetest1_21_1.content.machine.MachineDef;
import org.ubiquitousnull.neoforgetest1_21_1.machine.blockentity.MachineBlockEntity;

public class MachineBlockGeneric extends Block {
	private final MachineDef def;
	
	public MachineBlockGeneric(MachineDef def, Properties props) {
		super(props);
		this.def = def;
	}

	public MachineDef def() {
		return def;
	}
	
	private InteractionResult openMachineMenu(BlockState state,
	                                          Level level,
	                                          BlockPos pos,
	                                          Player player,
	                                          BlockHitResult hit) {
		if (!level.isClientSide) {
			BlockEntity be = level.getBlockEntity(pos);
			if (be instanceof MachineBlockEntity machine) {
				player.openMenu(machine);
			}
		}
		return InteractionResult.sidedSuccess(level.isClientSide);
	}
	
	@Override
	@MethodsReturnNonnullByDefault
	public InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player,
	                                        BlockHitResult hit) {
		return openMachineMenu(state, level, pos, player, hit);
	}
	
	@Override
	@MethodsReturnNonnullByDefault
	public ItemInteractionResult useItemOn(ItemStack stack, BlockState state, Level level, BlockPos pos, Player player,
	                                       InteractionHand hand, BlockHitResult hit) {
		InteractionResult result = openMachineMenu(state, level, pos, player, hit);
		// Map the InteractionResult to ItemInteractionResult so items don't do extra stuff
		return ItemInteractionResult.sidedSuccess(level.isClientSide);
		// If you want to respect "pass" vs "success", you could branch on `result` instead.
	}
}
