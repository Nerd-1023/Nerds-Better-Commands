package name.bettercommands;

import net.fabricmc.api.ModInitializer;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class BetterCommands implements ModInitializer {
	public static final String MOD_ID = "nerds-better-commands";

	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);
	@Override
	public void onInitialize() {
		CommandRegister.registerCommands();
		LOGGER.info("Registered mod commands successfully");
	}
}
