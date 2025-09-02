package de.minhperry.fixaltgr;

import com.github.kwhat.jnativehook.GlobalScreen;
import com.github.kwhat.jnativehook.NativeHookException;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Mod(value = FixAltGrClient.MODID, dist = Dist.CLIENT)
public class FixAltGrClient {
	public static final String MODID = "fixaltgr";
	public static final Logger LOGGER = LoggerFactory.getLogger(MODID);
	public static final GlobalKeyboardListener listener = new GlobalKeyboardListener();

	// Client init
	public FixAltGrClient(IEventBus modBus) {
		modBus.addListener(this::onClientSetup);
	}

	@SubscribeEvent
	public void onClientSetup(final FMLClientSetupEvent ev) {
		try {
			GlobalScreen.registerNativeHook();
		} catch (NativeHookException nhex) {
			LOGGER.error("There was a problem registering the native hook.");
			LOGGER.error(nhex.getMessage());
			System.exit(1);
		}

		GlobalScreen.addNativeKeyListener(listener);
		LOGGER.info("Registered native key listener");
	}
}
