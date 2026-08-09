/*
 * Decompiled with CFR.
 */
package com.astryon.lte.core;

public class LTEStats {
    public static int chunksProcessed = 0;

    public static void chunkCompleted() {
        ++chunksProcessed;
    }

    public static int getProcessed() {
        return chunksProcessed;
    }
}

