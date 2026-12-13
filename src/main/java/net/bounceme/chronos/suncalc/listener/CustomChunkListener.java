package net.bounceme.chronos.suncalc.listener;

import org.springframework.batch.core.listener.ChunkListener;
import org.springframework.batch.infrastructure.item.Chunk;
import org.springframework.stereotype.Component;

import lombok.extern.slf4j.Slf4j;

/**
 * @deprecated
 */
@Component
@Slf4j
@Deprecated(since = "1.0.7", forRemoval = true)
public class CustomChunkListener implements ChunkListener {

	@Override
	public void beforeChunk(Chunk chunk) {
		log.debug("Before chunk");
	}

	@Override
	public void afterChunk(Chunk chunk) {
		log.debug("After chunk");
	}

	@Override
    public void onChunkError(Exception e, Chunk chunk) {
        log.debug("After chunk: error");
    }

}
