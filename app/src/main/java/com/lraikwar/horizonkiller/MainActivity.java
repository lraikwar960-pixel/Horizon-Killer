package com.lraikwar.horizonkiller;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.view.Gravity;
import android.view.View;
import android.widget.*;

public class MainActivity extends Activity {
    private LinearLayout root;
    private TextView status;
    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        root = new LinearLayout(this); root.setOrientation(LinearLayout.VERTICAL); root.setPadding(24,28,24,24); root.setBackgroundColor(Color.rgb(16,19,24));
        TextView title = text("Horizon Killer", 28); root.addView(title);
        TextView sub = text("Low-RAM Minecraft Java launcher", 15); root.addView(sub);
        Space sp = new Space(this); root.addView(sp,new LinearLayout.LayoutParams(1,24));
        Button instances = button("Java Edition — Instances"); root.addView(instances); instances.setOnClickListener(v -> showInstances());
        Button bedrock = button("Open my Minecraft Bedrock"); root.addView(bedrock); bedrock.setOnClickListener(v -> openBedrock());
        Button settings = button("Performance settings"); root.addView(settings); settings.setOnClickListener(v -> showPerformance());
        Button diagnostics = button("Device diagnostics"); root.addView(diagnostics); diagnostics.setOnClickListener(v -> showDiagnostics());
        status=text("Ready — no game files are bundled.",14); root.addView(status);
        setContentView(root);
    }
    private TextView text(String s,int size){ TextView t=new TextView(this); t.setText(s); t.setTextColor(Color.WHITE); t.setTextSize(size); t.setPadding(0,8,0,8); return t; }
    private Button button(String s){ Button b=new Button(this); b.setText(s); b.setAllCaps(false); return b; }
    private void showInstances(){ status.setText("Instances: manager foundation ready. Game/runtime integration will use legally owned Minecraft files and accounts."); }
    private void openBedrock(){
        final String packageName = "com.mojang.minecraftpe";
        try {
            android.content.pm.PackageManager pm = getPackageManager();
            android.content.Intent launch = pm.getLaunchIntentForPackage(packageName);
            if (launch != null) {
                launch.addFlags(android.content.Intent.FLAG_ACTIVITY_NEW_TASK);
                startActivity(launch);
                status.setText("Minecraft Bedrock opened.");
            } else {
                status.setText("Minecraft Bedrock is not installed on this device. Install it from Google Play first.");
            }
        } catch (Exception e) {
            status.setText("Could not open Minecraft Bedrock: " + e.getClass().getSimpleName());
        }
    }
    private void showPerformance(){ status.setText("Low-RAM mode: enabled by default. Heavy animations are avoided to reduce memory use."); }
    private void showDiagnostics(){ Runtime r=Runtime.getRuntime(); long max=r.maxMemory()/1024/1024; status.setText("Java heap limit reported by Android: "+max+" MB\nAndroid version: "+android.os.Build.VERSION.RELEASE+"\nDevice: "+android.os.Build.MODEL); }
}
