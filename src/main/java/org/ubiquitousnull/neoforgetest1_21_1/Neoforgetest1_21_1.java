package org.ubiquitousnull.neoforgetest1_21_1;

import com.mojang.logging.LogUtils;
import net.minecraft.client.Minecraft;
import net.minecraft.world.item.CreativeModeTabs;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.event.server.ServerStartingEvent;
import org.slf4j.Logger;
import org.ubiquitousnull.neoforgetest1_21_1.registries.*;


@Mod(Neoforgetest1_21_1.MODID)
public class Neoforgetest1_21_1 {
	public static final String MODID = "neoforgetest1_21_1";
	private static final Logger LOGGER = LogUtils.getLogger();
	
	public Neoforgetest1_21_1(IEventBus modEventBus, ModContainer modContainer) {
		// Register the commonSetup method for modloading
		modEventBus.addListener(this::commonSetup);
		
		// Register blocks
		ModBlocks.register(modEventBus);
		// Register block entities
		ModBlockEntities.register(modEventBus);
		// Register items
		ModItems.register(modEventBus);
		// Register creative mode tabs
		ModCreativeTabs.register(modEventBus);
		// Register menus
		ModMenus.register(modEventBus);
		
		
		NeoForge.EVENT_BUS.register(this);
		
		// Register the item to a creative tab
		modEventBus.addListener(this::addCreative);
		
		// Register our mod's ModConfigSpec so that FML can create and load the config file for us
		modContainer.registerConfig(ModConfig.Type.COMMON, Config.SPEC);
	}
	
	private void commonSetup(final FMLCommonSetupEvent event) {
		// Some common setup code
		// LOGGER.info("HELLO FROM COMMON SETUP");
		
		// if (Config.logDirtBlock) LOGGER.info("DIRT BLOCK >> {}", BuiltInRegistries.BLOCK.getKey(Blocks.DIRT));
		
		// LOGGER.info(Config.magicNumberIntroduction + Config.magicNumber);
		
		// Config.items.forEach((item) -> LOGGER.info("ITEM >> {}", item.toString()));
	}
	
	// Add the example block item to the building blocks tab
	private void addCreative(BuildCreativeModeTabContentsEvent event) {
		if (event.getTabKey() == CreativeModeTabs.BUILDING_BLOCKS) event.accept(ModItems.EXAMPLE_BLOCK_ITEM.get());
	}
	
	// You can use SubscribeEvent and let the Event Bus discover methods to call
	@SubscribeEvent
	public void onServerStarting(ServerStartingEvent event) {
		// Do something when the server starts
		LOGGER.info("HELLO from server starting");
	}
	
	// You can use EventBusSubscriber to automatically register all static methods in the class annotated with @SubscribeEvent
	@EventBusSubscriber(modid = MODID, value = Dist.CLIENT)
	public static class ClientModEvents {
		@SubscribeEvent
		public static void onClientSetup(FMLClientSetupEvent event) {
			// Some client setup code
			LOGGER.info("HELLO FROM CLIENT SETUP");
			LOGGER.info("MINECRAFT NAME >> {}", Minecraft.getInstance().getUser().getName());
		}
	}
}
