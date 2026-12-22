package chunkrise;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.loader.api.FabricLoader;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ChunkRiseClient implements ClientModInitializer {
    public static final Logger LOGGER = LoggerFactory.getLogger("chunkrise");

    @Override
    public void onInitializeClient() {
        boolean sodium = FabricLoader.getInstance().isModLoaded("sodium");
        LOGGER.info("ChunkRise 0.2.0-alpha loaded. Sodium present: {}", sodium);
    }
}
