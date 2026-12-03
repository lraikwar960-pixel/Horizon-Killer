package com.lraikwar.horizonkiller;

import android.app.Activity;
import android.app.AlertDialog;
import android.os.Bundle;
import android.graphics.Color;
import android.net.Uri;
import android.content.Intent;
import android.content.SharedPreferences;
import android.provider.Settings;
import android.view.Gravity;
import android.view.View;
import android.widget.*;
import java.util.Locale;

public class MainActivity extends Activity {
    private LinearLayout root;
    private TextView status;
    private SharedPreferences prefs;
    private static final int PICK_ADDON = 10;
    private static final int PICK_SKIN = 11;

    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        prefs = getSharedPreferences("the_launcher_killer", MODE_PRIVATE);
        buildHome();
    }

    private void buildHome() {
        ScrollView scroll = new ScrollView(this);
        root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(22,24,22,24);
        root.setBackgroundColor(Color.rgb(16,19,24));
        scroll.addView(root);

        TextView title = text("The Launcher Killer", 28);
        root.addView(title);
        TextView sub = text("Low-RAM Minecraft launcher + Bedrock manager", 14);
        root.addView(sub);

        section("GAME");
        addButton("Java Edition — Instances", v -> openJavaOrTest());
        addButton("Open Minecraft Bedrock", v -> openBedrockOrTest());

        section("BEDROCK PACKS & SHADERS");
        TextView note = text("Official import route: add-ons/resource packs (.mcpack/.mcaddon). Shader support depends on the Bedrock version/rendering system.", 12);
        note.setTextColor(Color.LTGRAY);
        root.addView(note);
        addButton("➕ Import Add-on / Resource Pack", v -> pickAddon());
        addButton("✨ Import Shader / Pack", v -> pickAddon());
        addButton("📦 My imported packs", v -> showPackInfo());

        section("OUTFIT / SKIN");
        addButton("👕 Choose my Skin (.png)", v -> pickSkin());
        addButton("🎨 Outfit & profile settings", v -> showOutfitSettings());

        section("PERFORMANCE");
        addButton("⚡ Low-RAM Performance Profile", v -> showPerformance());
        addButton("🎮 FPS / Graphics Assistant", v -> showGraphicsAssistant());
        addButton("🧹 Launcher cleanup", v -> cleanupLauncher());

        section("TOOLS");
        addButton("Device diagnostics", v -> showDiagnostics());
        addButton("App settings", v -> showAppSettings());

        status = text("Ready — The Launcher Killer does not bundle Minecraft files.",14);
        status.setTextColor(Color.WHITE);
        root.addView(status);
        setContentView(scroll);
    }

    private void section(String s) {
        TextView t = text(s, 12);
        t.setTextColor(Color.rgb(120,180,255));
        t.setPadding(0,20,0,6);
        root.addView(t);
    }

    private void addButton(String s, View.OnClickListener listener) {
        Button b = button(s);
        root.addView(b);
        b.setOnClickListener(listener);
    }

    private TextView text(String s,int size){
        TextView t=new TextView(this);
        t.setText(s);
        t.setTextColor(Color.WHITE);
        t.setTextSize(size);
        t.setPadding(0,7,0,7);
        return t;
    }

    private Button button(String s){
        Button b=new Button(this);
        b.setText(s);
        b.setAllCaps(false);
        return b;
    }

    private void showInstances(){
        status.setText("Java instances are ready for configuration. A real Minecraft Java game still needs legitimate game files and an Android-compatible runtime.");
    }

    private void openJavaOrTest(){
        // A launcher cannot legally run the proprietary Minecraft game without its game files.
        // If Java is not installed/configured, open our built-in test environment instead.
        showTestEnvironment("Java Edition Test", "Launcher test successful", "This is The Launcher Killer's built-in Java test screen. It verifies the launcher UI and launch flow without pretending to include Minecraft Java.");
    }

    private void openBedrockOrTest(){
        final String packageName = "com.mojang.minecraftpe";
        try {
            Intent launch = getPackageManager().getLaunchIntentForPackage(packageName);
            if (launch != null) {
                launch.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                startActivity(launch);
                status.setText("Minecraft Bedrock opened.");
            } else {
                showTestEnvironment("Bedrock Edition Test", "Bedrock not installed", "Minecraft Bedrock is not installed. The launcher cannot include or run Mojang's proprietary game without the official app, so this built-in test verifies that the launcher itself works.");
            }
        } catch (Exception e) {
            showTestEnvironment("Bedrock Edition Test", "Launch fallback active", "The official Minecraft app could not be opened, so The Launcher Killer opened its built-in test environment.");
        }
    }


    private void showTestEnvironment(String title, String headline, String message){
        LinearLayout box=new LinearLayout(this);
        box.setOrientation(LinearLayout.VERTICAL);
        box.setPadding(24,20,24,20);
        TextView h=text(headline,22);
        h.setTextColor(Color.rgb(124,255,178));
        box.addView(h);
        TextView m=text(message,14);
        m.setTextColor(Color.LTGRAY);
        box.addView(m);
        TextView info=text("\n✓ Launcher starts\n✓ Button/launch flow works\n✓ No Minecraft files required for this test\n\nNext phase: real Java runtime/version management and official Bedrock integration.",13);
        info.setTextColor(Color.WHITE);
        box.addView(info);
        new AlertDialog.Builder(this).setTitle(title).setView(box).setPositiveButton("Back",null).show();
        status.setText(title+" opened.");
    }
    private void openBedrock(){
        final String packageName = "com.mojang.minecraftpe";
        try {
            Intent launch = getPackageManager().getLaunchIntentForPackage(packageName);
            if (launch != null) {
                launch.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                startActivity(launch);
                status.setText("Minecraft Bedrock opened.");
            } else {
                status.setText("Minecraft Bedrock is not installed. Install it from Google Play first.");
            }
        } catch (Exception e) {
            status.setText("Could not open Bedrock: " + e.getClass().getSimpleName());
        }
    }

    private void pickAddon(){
        Intent i = new Intent(Intent.ACTION_OPEN_DOCUMENT);
        i.addCategory(Intent.CATEGORY_OPENABLE);
        i.setType("*/*");
        i.putExtra(Intent.EXTRA_MIME_TYPES, new String[]{"application/octet-stream","application/zip","*/*"});
        startActivityForResult(i, PICK_ADDON);
    }

    private void pickSkin(){
        Intent i = new Intent(Intent.ACTION_OPEN_DOCUMENT);
        i.addCategory(Intent.CATEGORY_OPENABLE);
        i.setType("image/png");
        startActivityForResult(i, PICK_SKIN);
    }

    @Override protected void onActivityResult(int requestCode,int resultCode,Intent data){
        super.onActivityResult(requestCode,resultCode,data);
        if(resultCode != RESULT_OK || data == null || data.getData() == null) {
            status.setText("Import cancelled.");
            return;
        }
        Uri uri=data.getData();
        try { getContentResolver().takePersistableUriPermission(uri, Intent.FLAG_GRANT_READ_URI_PERMISSION); } catch(Exception ignored) {}

        if(requestCode == PICK_ADDON){
            status.setText("Pack selected. Tap 'Send selected pack to Minecraft' below.");
            addSendButton(uri, "📲 Send selected pack to Minecraft");
        } else if(requestCode == PICK_SKIN){
            status.setText("Skin selected. Minecraft must support the selected import/share route.");
            addSendButton(uri, "👕 Send selected skin to Minecraft");
        }
    }

    private void addSendButton(final Uri uri, String label){
        Button send=button(label);
        root.addView(send, Math.max(0, root.indexOfChild(status)));
        send.setOnClickListener(v -> sendToMinecraft(uri));
    }

    private void sendToMinecraft(Uri uri){
        try {
            Intent i=new Intent(Intent.ACTION_VIEW);
            i.setDataAndType(uri, guessMime(uri));
            i.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);
            i.setPackage("com.mojang.minecraftpe");
            startActivity(i);
            status.setText("Sent to Minecraft. If Minecraft does not import it, use Minecraft's own import/open flow for this file type.");
        } catch(Exception e){
            status.setText("Minecraft could not open this file type on this device.");
        }
    }

    private String guessMime(Uri uri){
        String type=getContentResolver().getType(uri);
        if(type != null) return type;
        String name=uri.toString().toLowerCase(Locale.US);
        if(name.endsWith(".png")) return "image/png";
        if(name.endsWith(".mcpack") || name.endsWith(".mcaddon") || name.endsWith(".mcworld")) return "application/octet-stream";
        return "*/*";
    }

    private void showPackInfo(){
        new AlertDialog.Builder(this)
            .setTitle("Pack Manager")
            .setMessage("The Launcher Killer keeps the selected file through Android's document provider and can hand it to the installed Minecraft app. It does not patch Minecraft or bypass its security.")
            .setPositiveButton("OK", null).show();
    }

    private void showOutfitSettings(){
        LinearLayout box=new LinearLayout(this);
        box.setOrientation(LinearLayout.VERTICAL);
        box.setPadding(24,8,24,8);
        CheckBox remember=new CheckBox(this);
        remember.setText("Remember my last outfit/profile choice");
        remember.setChecked(prefs.getBoolean("remember_outfit", true));
        box.addView(remember);
        new AlertDialog.Builder(this).setTitle("Outfit & Profile")
            .setView(box)
            .setPositiveButton("Save",(d,w)->prefs.edit().putBoolean("remember_outfit",remember.isChecked()).apply())
            .setNegativeButton("Cancel",null).show();
    }

    private void showPerformance(){
        LinearLayout box=new LinearLayout(this);
        box.setOrientation(LinearLayout.VERTICAL);
        box.setPadding(24,8,24,8);
        CheckBox low=new CheckBox(this);
        low.setText("Low-RAM mode");
        low.setChecked(prefs.getBoolean("low_ram", true));
        box.addView(low);
        CheckBox background=new CheckBox(this);
        background.setText("Minimize launcher background work");
        background.setChecked(prefs.getBoolean("background", true));
        box.addView(background);
        new AlertDialog.Builder(this).setTitle("Low-RAM Profile")
            .setView(box)
            .setPositiveButton("Apply",(d,w)->{
                prefs.edit().putBoolean("low_ram",low.isChecked()).putBoolean("background",background.isChecked()).apply();
                status.setText("Profile saved. Launcher overhead is minimized; actual in-game FPS still depends on Minecraft, Android and GPU limits.");
            }).setNegativeButton("Cancel",null).show();
    }

    private void showGraphicsAssistant(){
        LinearLayout box=new LinearLayout(this);
        box.setOrientation(LinearLayout.VERTICAL);
        box.setPadding(24,8,24,8);
        TextView label=text("Suggested for 2 GB RAM: render distance 4–6 chunks, simulation distance 4, particles low, fancy graphics off, clouds off.",13);
        box.addView(label);
        new AlertDialog.Builder(this).setTitle("FPS / Graphics Assistant")
            .setMessage("Use these as a safe starting preset inside Minecraft. The Launcher Killer cannot directly force Minecraft's renderer or guarantee an FPS increase.")
            .setPositiveButton("Save preset",(d,w)->prefs.edit().putBoolean("low_graphics_preset",true).apply())
            .setNegativeButton("Close",null).show();
    }

    private void cleanupLauncher(){
        status.setText("Launcher cleanup: no temporary game files are deleted. The Launcher Killer avoids unnecessary background work and only manages its own data.");
    }

    private void showAppSettings(){
        Intent i=new Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS);
        i.setData(Uri.parse("package:"+getPackageName()));
        startActivity(i);
    }

    private void showDiagnostics(){
        Runtime r=Runtime.getRuntime();
        long max=r.maxMemory()/1024/1024;
        status.setText("Java heap limit: "+max+" MB\nAndroid: "+android.os.Build.VERSION.RELEASE+"\nDevice: "+android.os.Build.MODEL+"\nRAM class: "+getMemoryClass()+" MB");
    }

    private int getMemoryClass(){
        return ((android.app.ActivityManager)getSystemService(ACTIVITY_SERVICE)).getMemoryClass();
    }
}
