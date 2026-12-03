package com.lraikwar.horizonkiller.port;

/**
 * Runtime boundary for the Android Java Edition compatibility layer.
 *
 * The runtime deliberately has no bundled Minecraft assets/code. A later
 * implementation can connect a compatible Java runtime, renderer, audio,
 * input and filesystem adapters here.
 */
public final class JavaPortRuntime {
    public enum State { STOPPED, STARTING, RUNNING, ERROR }

    private State state = State.STOPPED;

    public synchronized State getState() {
        return state;
    }

    public synchronized void start() {
        if (state == State.RUNNING || state == State.STARTING) return;
        state = State.STARTING;
        // Native/runtime bridge will be attached in the next implementation stage.
    }

    public synchronized void markRunning() {
        state = State.RUNNING;
    }

    public synchronized void stop() {
        state = State.STOPPED;
    }

    public synchronized void fail() {
        state = State.ERROR;
    }
}
