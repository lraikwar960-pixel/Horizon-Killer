package com.lraikwar.horizonkiller;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;

public final class JavaEditionManager {
    private JavaEditionManager() {}

    public static boolean isPojavInstalled(Context context) {
        try {
            context.getPackageManager().getPackageInfo("net.kdt.pojavlaunch", 0);
            return true;
        } catch (PackageManager.NameNotFoundException ignored) {
            return false;
        }
    }

    public static boolean launchInstalledJavaLauncher(Context context) {
        Intent launch = context.getPackageManager().getLaunchIntentForPackage("net.kdt.pojavlaunch");
        if (launch == null) return false;
        launch.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
        context.startActivity(launch);
        return true;
    }
}
