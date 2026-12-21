package chunkrise;

import net.fabricmc.api.ClientModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ChunkRiseClient implements ClientModInitializer {
    public static final Logger LOGGER = LoggerFactory.getLogger("chunkrise");

    @Override
    public void onInitializeClient() {
        LOGGER.info("Chunk Rise loaded (alpha, animation hook not added yet)");
    }
}
