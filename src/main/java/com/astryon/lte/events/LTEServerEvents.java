/*
 * Decompiled with CFR.
 */
package com.astryon.lte.events;

import com.astryon.lte.chunk.ChunkPredictor;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.server.level.ServerPlayer;

public class LTEServerEvents {
    public static void register() {
        ServerTickEvents.END_SERVER_TICK.register(server -> {
            for (ServerPlayer player : server.getPlayerList().getPlayers()) {
                ChunkPredictor.predictPlayer(player);
            }
        });
    }
}

