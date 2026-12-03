package com.lraikwar.horizonkiller.port;

import android.content.Context;

/**
 * Android-facing bridge for filesystem, display, input, audio and lifecycle.
 */
public final class AndroidGameBridge {
    private final Context context;

    public AndroidGameBridge(Context context) {
        this.context = context.getApplicationContext();
    }

    public Context getContext() {
        return context;
    }

    public int getDisplayApiLevel() {
        return android.os.Build.VERSION.SDK_INT;
    }
}
