/*
 * Decompiled with CFR.
 */
package com.astryon.lte.chunk;

import com.astryon.lte.chunk.ChunkQueue;
import com.astryon.lte.chunk.ChunkState;
import com.astryon.lte.chunk.ChunkTask;
import com.astryon.lte.chunk.CompletedChunkCache;
import com.astryon.lte.core.LTEStats;

public class ChunkProcessor {
    private static final int MAX_CHUNKS_PER_TICK = 4;

    public static void process() {
        for (int processed = 0; processed < 4; ++processed) {
            ChunkTask task = ChunkQueue.getNextChunk();
            if (task == null) {
                return;
            }
            System.out.println("[LTE] Preparing chunk: " + task.x + ", " + task.z);
            task.state = ChunkState.PREPARING_CPU;
            System.out.println("[LTE] CPU preparation started: " + task.x + ", " + task.z);
            task.state = ChunkState.PROCESSING_GPU;
            System.out.println("[LTE] GPU processing started: " + task.x + ", " + task.z);
            task.state = ChunkState.COMPLETE;
            CompletedChunkCache.markCompleted(task.x, task.z);
            LTEStats.chunkCompleted();
            System.out.println("[LTE] Chunk completed: " + task.x + ", " + task.z);
            try {
                Thread.sleep(5L);
                continue;
            }
            catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }
}

