/*
 * Decompiled with CFR.
 */
package com.astryon.lte.core;

import com.astryon.lte.chunk.ChunkProcessor;

public class LTEWorker
extends Thread {
    private volatile boolean running = true;

    public LTEWorker() {
        super("LTE-Worker");
    }

    @Override
    public void run() {
        System.out.println("[LTE] Worker thread started.");
        while (this.running) {
            ChunkProcessor.process();
            try {
                Thread.sleep(50L);
            }
            catch (InterruptedException e) {
                this.interrupt();
            }
        }
        System.out.println("[LTE] Worker thread stopped.");
    }

    public void shutdown() {
        this.running = false;
    }
}

