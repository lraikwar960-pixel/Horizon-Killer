package com.lraikwar.horizonkiller.port;

import android.app.Activity;
import android.os.Bundle;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowInsetsController;
import android.view.View;

public final class JavaPortActivity extends Activity {
    private JavaPortRuntime runtime;

    @Override protected void onCreate(Bundle state) {
        super.onCreate(state);
        getWindow().setFlags(Window.FEATURE_NO_TITLE, Window.FEATURE_NO_TITLE);
        hideSystemBars();
        runtime = new JavaPortRuntime(this);
        setContentView(new PortSurface(this));
    }

    @Override protected void onResume() {
        super.onResume();
        hideSystemBars();
    }

    @Override protected void onDestroy() {
        if (runtime != null) runtime.stop();
        super.onDestroy();
    }

    private void hideSystemBars() {
        if (android.os.Build.VERSION.SDK_INT >= 30) {
            WindowInsetsController c = getWindow().getInsetsController();
            if (c != null) {
                c.hide(WindowInsets.Type.statusBars() | WindowInsets.Type.navigationBars());
                c.setSystemBarsBehavior(WindowInsetsController.BEHAVIOR_SHOW_TRANSIENT_BARS_BY_SWIPE);
            }
        } else {
            getWindow().getDecorView().setSystemUiVisibility(
                View.SYSTEM_UI_FLAG_FULLSCREEN |
                View.SYSTEM_UI_FLAG_HIDE_NAVIGATION |
                View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY);
        }
    }
}
