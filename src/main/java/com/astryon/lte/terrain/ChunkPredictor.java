/*
 * Decompiled with CFR.
 */
package com.astryon.lte.terrain;

import com.astryon.lte.terrain.GenerationManager;
import net.minecraft.server.level.ServerPlayer;

public class ChunkPredictor {
    private static final int PREDICTION_DISTANCE = 8;

    public static void predict(ServerPlayer player, int chunkX, int chunkZ) {
        System.out.println("[LTE] Predicting future chunks for " + player.getName().getString());
        for (int i = 1; i <= 8; ++i) {
            int futureX = chunkX + i;
            GenerationManager.queueChunk(futureX, chunkZ);
        }
    }
}

