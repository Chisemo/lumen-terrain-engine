/*
 * Decompiled with CFR.
 */
package com.astryon.lte.chunk;

import com.astryon.lte.chunk.ChunkState;

public class ChunkTask {
    public final int x;
    public final int z;
    public ChunkState state;

    public ChunkTask(int x, int z) {
        this.x = x;
        this.z = z;
        this.state = ChunkState.PREDICTED;
    }
}

