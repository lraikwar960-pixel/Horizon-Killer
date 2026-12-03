package com.lraikwar.horizonkiller.port;

import android.content.Context;
import android.view.SurfaceView;

public final class PortSurface extends SurfaceView {
    public PortSurface(Context context) {
        super(context);
        setFocusable(true);
        setFocusableInTouchMode(true);
    }
}
