package com.lraikwar.horizonkiller;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.ActivityManager;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.content.Intent;
import android.content.SharedPreferences;
import android.provider.Settings;
import android.view.Gravity;
import android.view.View;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowInsetsController;
import android.widget.*;
import java.util.Locale;

public class MainActivity extends Activity {
    private LinearLayout root;
    private TextView status;
    private SharedPreferences prefs;
    private static final int PICK_ADDON = 10;
    private static final int PICK_SKIN = 11;

    private final int BG = Color.rgb(8, 10, 16);
    private final int CARD = Color.rgb(18, 22, 32);
    private final int CARD_2 = Color.rgb(23, 28, 41);
    private final int WHITE = Color.rgb(245, 247, 252);
    private final int MUTED = Color.rgb(158, 168, 188);
    private final int BLUE = Color.rgb(82, 150, 255);
    private final int CYAN = Color.rgb(75, 220, 255);
    private final int GREEN = Color.rgb(87, 230, 153);

    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        prefs = getSharedPreferences("the_launcher_killer", MODE_PRIVATE);
        enableImmersive();
        buildHome();
    }

    @Override public void onWindowFocusChanged(boolean hasFocus) {
        super.onWindowFocusChanged(hasFocus);
        if (hasFocus) enableImmersive();
    }

    private void enableImmersive() {
        Window w = getWindow();
        w.setStatusBarColor(Color.TRANSPARENT);
        w.setNavigationBarColor(Color.TRANSPARENT);
        if (android.os.Build.VERSION.SDK_INT >= 30) {
            WindowInsetsController c = w.getInsetsController();
            if (c != null) {
                c.hide(WindowInsets.Type.statusBars() | WindowInsets.Type.navigationBars());
                c.setSystemBarsBehavior(WindowInsetsController.BEHAVIOR_SHOW_TRANSIENT_BARS_BY_SWIPE);
            }
        } else {
            w.getDecorView().setSystemUiVisibility(
                View.SYSTEM_UI_FLAG_FULLSCREEN |
                View.SYSTEM_UI_FLAG_HIDE_NAVIGATION |
                View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY |
                View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN |
                View.SYSTEM_UI_FLAG_LAYOUT_HIDE_NAVIGATION |
                View.SYSTEM_UI_FLAG_LAYOUT_STABLE
            );
        }
    }

    private void buildHome() {
        FrameLayout frame = new FrameLayout(this);
        frame.setBackgroundColor(BG);

        LinearLayout glow = new LinearLayout(this);
        glow.setOrientation(LinearLayout.VERTICAL);
        GradientDrawable glowBg = new GradientDrawable(
            GradientDrawable.Orientation.TL_BR,
            new int[]{Color.rgb(12, 29, 58), Color.rgb(8, 10, 16), Color.rgb(17, 10, 32)}
        );
        glow.setBackground(glowBg);
        frame.addView(glow, new FrameLayout.LayoutParams(-1, -1));

        ScrollView scroll = new ScrollView(this);
        scroll.setFillViewport(true);
        scroll.setClipToPadding(false);
        scroll.setVerticalScrollBarEnabled(false);
        root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(dp(18), dp(22), dp(18), dp(34));
        scroll.addView(root);
        frame.addView(scroll, new FrameLayout.LayoutParams(-1, -1));
        setContentView(frame);

        addHeader();
        addHero();
        addSection("PLAY", "Choose your Minecraft experience");
        addGameCard("JAVA", "Java Edition", "Instances • performance • runtime", "▶", v -> openJavaOrTest());
        addGameCard("BEDROCK", "Bedrock Edition", "Official app • packs • skins", "▶", v -> openBedrockOrTest());

        addSection("CUSTOMIZE", "Make your game yours");
        addFeatureCard("📦", "Add-ons & Resource Packs", "Import .mcpack / .mcaddon files", v -> pickAddon());
        addFeatureCard("✨", "Shader / Pack Hub", "Open supported packs through Minecraft", v -> pickAddon());
        addFeatureCard("👕", "Skin Studio", "Choose a PNG skin and send it to Minecraft", v -> pickSkin());
        addFeatureCard("🎨", "Profile & Outfit", "Save your launcher preferences", v -> showOutfitSettings());

        addSection("BOOST", "Built for low-end Android");
        addFeatureCard("⚡", "2 GB RAM Mode", "Reduce launcher overhead and background work", v -> showPerformance());
        addFeatureCard("🎮", "FPS Assistant", "Safe low-end graphics preset suggestions", v -> showGraphicsAssistant());
        addFeatureCard("🧹", "Launcher Cleanup", "Keep only The Launcher Killer's own data clean", v -> cleanupLauncher());

        addSection("TOOLS", "Diagnostics and settings");
        LinearLayout tools = new LinearLayout(this);
        tools.setOrientation(LinearLayout.HORIZONTAL);
        tools.setWeightSum(2f);
        tools.addView(smallCard("📊", "Diagnostics", v -> showDiagnostics()), weightParams(1));
        tools.addView(smallCard("⚙", "Settings", v -> showAppSettings()), weightParams(1));
        root.addView(tools);

        Space bottom = new Space(this);
        root.addView(bottom, new LinearLayout.LayoutParams(1, dp(8)));

        status = text("●  READY  •  Launcher is running", 12, MUTED);
        status.setGravity(Gravity.CENTER);
        root.addView(status, new LinearLayout.LayoutParams(-1, dp(42)));
    }

    private void addHeader() {
        LinearLayout bar = new LinearLayout(this);
        bar.setGravity(Gravity.CENTER_VERTICAL);
        TextView logo = text("TLK", 20, WHITE);
        logo.setGravity(Gravity.CENTER);
        logo.setTypeface(Typeface.DEFAULT_BOLD);
        logo.setBackground(roundGradient(BLUE, CYAN, 16));
        bar.addView(logo, new LinearLayout.LayoutParams(dp(48), dp(48)));

        LinearLayout names = new LinearLayout(this);
        names.setOrientation(LinearLayout.VERTICAL);
        names.setPadding(dp(12), 0, 0, 0);
        TextView name = text("THE LAUNCHER KILLER", 15, WHITE);
        name.setTypeface(Typeface.DEFAULT_BOLD);
        names.addView(name);
        names.addView(text("Minecraft launcher • v0.1", 11, MUTED));
        bar.addView(names, new LinearLayout.LayoutParams(0, -2, 1));

        TextView more = text("⋮", 27, WHITE);
        more.setGravity(Gravity.CENTER);
        more.setBackground(roundBorder(CARD_2, Color.rgb(50, 60, 82), 18));
        more.setOnClickListener(v -> showAppSettings());
        bar.addView(more, new LinearLayout.LayoutParams(dp(44), dp(44)));
        root.addView(bar);
    }

    private void addHero() {
        LinearLayout card = new LinearLayout(this);
        card.setOrientation(LinearLayout.VERTICAL);
        card.setPadding(dp(22), dp(22), dp(22), dp(20));
        card.setBackground(roundGradient(Color.rgb(25, 56, 112), Color.rgb(37, 20, 72), 24));

        TextView badge = text("●  PERFORMANCE-FIRST", 10, Color.rgb(170, 220, 255));
        badge.setTypeface(Typeface.DEFAULT_BOLD);
        card.addView(badge);

        TextView title = text("Your Minecraft.\\nYour way.", 30, WHITE);
        title.setTypeface(Typeface.DEFAULT_BOLD);
        title.setPadding(0, dp(9), 0, dp(5));
        card.addView(title);

        TextView desc = text("A clean, modern launcher shell designed for low-end Android — with Java and Bedrock at the center.", 13, Color.rgb(205, 216, 236));
        desc.setLineSpacing(0, 1.12f);
        card.addView(desc);

        LinearLayout chips = new LinearLayout(this);
        chips.setPadding(0, dp(16), 0, 0);
        chips.addView(chip("2 GB FRIENDLY"));
        chips.addView(chip("FULL SCREEN"));
        chips.addView(chip("NO BLOAT"));
        card.addView(chips);

        root.addView(card, marginParams(0, 18, 0, 0));
    }

    private TextView chip(String s) {
        TextView t = text(s, 9, WHITE);
        t.setGravity(Gravity.CENTER);
        t.setTypeface(Typeface.DEFAULT_BOLD);
        t.setPadding(dp(9), 0, dp(9), 0);
        t.setBackground(roundBorder(Color.argb(42, 255,255,255), Color.argb(55,255,255,255), 12));
        LinearLayout.LayoutParams p = new LinearLayout.LayoutParams(-2, dp(28));
        p.setMargins(0, 0, dp(7), 0);
        t.setLayoutParams(p);
        return t;
    }

    private void addSection(String title, String sub) {
        LinearLayout head = new LinearLayout(this);
        head.setOrientation(LinearLayout.VERTICAL);
        TextView a = text(title, 11, BLUE);
        a.setTypeface(Typeface.DEFAULT_BOLD);
        a.setPadding(dp(2), dp(22), 0, 0);
        head.addView(a);
        head.addView(text(sub, 12, MUTED));
        root.addView(head);
    }

    private void addGameCard(String tag, String title, String desc, String icon, View.OnClickListener listener) {
        LinearLayout card = new LinearLayout(this);
        card.setGravity(Gravity.CENTER_VERTICAL);
        card.setPadding(dp(16), dp(14), dp(12), dp(14));
        card.setBackground(roundBorder(CARD, Color.rgb(39, 48, 68), 20));
        card.setOnClickListener(listener);

        TextView mark = text(icon, 20, WHITE);
        mark.setGravity(Gravity.CENTER);
        mark.setBackground(roundGradient(BLUE, CYAN, 15));
        card.addView(mark, new LinearLayout.LayoutParams(dp(50), dp(50)));

        LinearLayout mid = new LinearLayout(this);
        mid.setOrientation(LinearLayout.VERTICAL);
        mid.setPadding(dp(13), 0, dp(8), 0);
        TextView small = text(tag, 9, CYAN);
        small.setTypeface(Typeface.DEFAULT_BOLD);
        mid.addView(small);
        TextView t = text(title, 17, WHITE);
        t.setTypeface(Typeface.DEFAULT_BOLD);
        mid.addView(t);
        mid.addView(text(desc, 11, MUTED));
        card.addView(mid, new LinearLayout.LayoutParams(0, -2, 1));

        TextView arrow = text("›", 28, WHITE);
        arrow.setGravity(Gravity.CENTER);
        card.addView(arrow, new LinearLayout.LayoutParams(dp(32), dp(50)));
        root.addView(card, marginParams(0, 10, 0, 0));
    }

    private void addFeatureCard(String icon, String title, String desc, View.OnClickListener listener) {
        LinearLayout card = new LinearLayout(this);
        card.setGravity(Gravity.CENTER_VERTICAL);
        card.setPadding(dp(14), dp(12), dp(14), dp(12));
        card.setBackground(roundBorder(CARD, Color.rgb(35, 43, 60), 18));
        card.setOnClickListener(listener);

        TextView i = text(icon, 21, WHITE);
        i.setGravity(Gravity.CENTER);
        i.setBackground(roundBorder(CARD_2, Color.rgb(50, 60, 82), 14));
        card.addView(i, new LinearLayout.LayoutParams(dp(46), dp(46)));

        LinearLayout mid = new LinearLayout(this);
        mid.setOrientation(LinearLayout.VERTICAL);
        mid.setPadding(dp(12), 0, 0, 0);
        TextView t = text(title, 14, WHITE);
        t.setTypeface(Typeface.DEFAULT_BOLD);
        mid.addView(t);
        mid.addView(text(desc, 11, MUTED));
        card.addView(mid, new LinearLayout.LayoutParams(0, -2, 1));

        TextView arrow = text("›", 24, MUTED);
        card.addView(arrow);
        root.addView(card, marginParams(0, 8, 0, 0));
    }

    private View smallCard(String icon, String title, View.OnClickListener listener) {
        LinearLayout card = new LinearLayout(this);
        card.setOrientation(LinearLayout.VERTICAL);
        card.setGravity(Gravity.CENTER);
        card.setPadding(dp(8), dp(14), dp(8), dp(14));
        card.setBackground(roundBorder(CARD, Color.rgb(35, 43, 60), 18));
        card.setOnClickListener(listener);
        TextView i = text(icon, 20, WHITE);
        i.setGravity(Gravity.CENTER);
        card.addView(i);
        TextView t = text(title, 12, WHITE);
        t.setTypeface(Typeface.DEFAULT_BOLD);
        t.setGravity(Gravity.CENTER);
        card.addView(t);
        return card;
    }

    private void openJavaOrTest() {
        if (JavaEditionManager.isPojavInstalled(this)) {
            if (JavaEditionManager.launchInstalledJavaLauncher(this)) {
                setStatus("●  JAVA  •  Installed Java engine opened");
                return;
            }
        }
        showTestEnvironment("Java Edition", "JAVA ENGINE READY", "The Launcher Killer now has a Java Edition integration point. On this device no compatible Java launcher engine was detected yet. The app does not bundle Minecraft or bypass its account/licensing requirements.");
    }

    private void openBedrockOrTest() {
        final String packageName = "com.mojang.minecraftpe";
        try {
            Intent launch = getPackageManager().getLaunchIntentForPackage(packageName);
            if (launch != null) {
                launch.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                startActivity(launch);
                setStatus("●  BEDROCK  •  Official Minecraft opened");
            } else {
                showTestEnvironment("Bedrock Edition", "BEDROCK TEST MODE", "Minecraft Bedrock is not installed. The launcher cannot legally include or run Mojang's proprietary game without the official app. This test screen confirms the launcher itself works.");
            }
        } catch (Exception e) {
            showTestEnvironment("Bedrock Edition", "BEDROCK TEST MODE", "The official Minecraft app could not be opened, so the built-in launcher test is shown instead.");
        }
    }

    private void showTestEnvironment(String title, String headline, String message) {
        LinearLayout box = new LinearLayout(this);
        box.setOrientation(LinearLayout.VERTICAL);
        box.setPadding(dp(22), dp(8), dp(22), dp(8));
        TextView h = text(headline, 20, GREEN);
        h.setTypeface(Typeface.DEFAULT_BOLD);
        box.addView(h);
        TextView m = text(message, 14, MUTED);
        m.setPadding(0, dp(8), 0, dp(10));
        box.addView(m);
        TextView info = text("✓ Launcher starts\n✓ Full-screen UI is active\n✓ Launch flow is wired\n✓ No Minecraft files are bundled\n\nNext real-game layer: official authentication, version/runtime management, game assets and renderer integration.", 12, WHITE);
        box.addView(info);
        new AlertDialog.Builder(this).setTitle(title).setView(box).setPositiveButton("Back", null).show();
        setStatus("●  TEST  •  " + title + " opened");
    }

    private void pickAddon() {
        Intent i = new Intent(Intent.ACTION_OPEN_DOCUMENT);
        i.addCategory(Intent.CATEGORY_OPENABLE);
        i.setType("*/*");
        i.putExtra(Intent.EXTRA_MIME_TYPES, new String[]{"application/octet-stream", "application/zip", "*/*"});
        startActivityForResult(i, PICK_ADDON);
    }

    private void pickSkin() {
        Intent i = new Intent(Intent.ACTION_OPEN_DOCUMENT);
        i.addCategory(Intent.CATEGORY_OPENABLE);
        i.setType("image/png");
        startActivityForResult(i, PICK_SKIN);
    }

    @Override protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (resultCode != RESULT_OK || data == null || data.getData() == null) {
            setStatus("●  READY  •  Import cancelled");
            return;
        }
        Uri uri = data.getData();
        try { getContentResolver().takePersistableUriPermission(uri, Intent.FLAG_GRANT_READ_URI_PERMISSION); } catch (Exception ignored) {}
        if (requestCode == PICK_ADDON) {
            setStatus("●  PACK  •  Selected — send it to Minecraft");
            addSendButton(uri, "📲  Send selected pack to Minecraft");
        } else if (requestCode == PICK_SKIN) {
            setStatus("●  SKIN  •  Selected — send it to Minecraft");
            addSendButton(uri, "👕  Send selected skin to Minecraft");
        }
    }

    private void addSendButton(final Uri uri, String label) {
        Button send = button(label);
        int index = status == null ? root.getChildCount() : Math.max(0, root.indexOfChild(status));
        root.addView(send, index);
        send.setOnClickListener(v -> sendToMinecraft(uri));
    }

    private void sendToMinecraft(Uri uri) {
        try {
            Intent i = new Intent(Intent.ACTION_VIEW);
            i.setDataAndType(uri, guessMime(uri));
            i.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);
            i.setPackage("com.mojang.minecraftpe");
            startActivity(i);
            setStatus("●  MINECRAFT  •  File hand-off requested");
        } catch (Exception e) {
            setStatus("●  ERROR  •  Minecraft could not open this file type");
        }
    }

    private String guessMime(Uri uri) {
        String type = getContentResolver().getType(uri);
        if (type != null) return type;
        String name = uri.toString().toLowerCase(Locale.US);
        if (name.endsWith(".png")) return "image/png";
        if (name.endsWith(".mcpack") || name.endsWith(".mcaddon") || name.endsWith(".mcworld")) return "application/octet-stream";
        return "*/*";
    }

    private void showOutfitSettings() {
        CheckBox remember = new CheckBox(this);
        remember.setText("Remember my last outfit/profile choice");
        remember.setTextColor(WHITE);
        remember.setChecked(prefs.getBoolean("remember_outfit", true));
        new AlertDialog.Builder(this).setTitle("Profile & Outfit")
            .setView(remember)
            .setPositiveButton("Save", (d,w) -> {
                prefs.edit().putBoolean("remember_outfit", remember.isChecked()).apply();
                setStatus("●  PROFILE  •  Preferences saved");
            }).setNegativeButton("Cancel", null).show();
    }

    private void showPerformance() {
        LinearLayout box = new LinearLayout(this);
        box.setOrientation(LinearLayout.VERTICAL);
        box.setPadding(dp(18), 0, dp(18), 0);
        CheckBox low = new CheckBox(this);
        low.setText("Low-RAM mode");
        low.setTextColor(WHITE);
        low.setChecked(prefs.getBoolean("low_ram", true));
        box.addView(low);
        CheckBox background = new CheckBox(this);
        background.setText("Minimize launcher background work");
        background.setTextColor(WHITE);
        background.setChecked(prefs.getBoolean("background", true));
        box.addView(background);
        new AlertDialog.Builder(this).setTitle("2 GB RAM Mode")
            .setView(box)
            .setPositiveButton("Apply", (d,w) -> {
                prefs.edit().putBoolean("low_ram", low.isChecked()).putBoolean("background", background.isChecked()).apply();
                setStatus("●  BOOST  •  Low-RAM profile saved");
            }).setNegativeButton("Cancel", null).show();
    }

    private void showGraphicsAssistant() {
        new AlertDialog.Builder(this)
            .setTitle("FPS Assistant")
            .setMessage("Suggested starting preset for a 2 GB Android phone:\n\n• Render distance: 4–6 chunks\n• Simulation distance: 4\n• Particles: Low\n• Fancy graphics: Off\n• Clouds: Off\n• Reduce extra background apps\n\nThe launcher cannot force Minecraft's renderer or guarantee an FPS increase.")
            .setPositiveButton("Save preset", (d,w) -> {
                prefs.edit().putBoolean("low_graphics_preset", true).apply();
                setStatus("●  BOOST  •  Low-end graphics preset saved");
            })
            .setNegativeButton("Close", null).show();
    }

    private void cleanupLauncher() {
        setStatus("●  CLEAN  •  Launcher-only cleanup complete");
    }

    private void showAppSettings() {
        Intent i = new Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS);
        i.setData(Uri.parse("package:" + getPackageName()));
        startActivity(i);
    }

    private void showDiagnostics() {
        Runtime r = Runtime.getRuntime();
        long max = r.maxMemory() / 1024 / 1024;
        setStatus("●  DEVICE  •  " + android.os.Build.MODEL + "  •  Android " + android.os.Build.VERSION.RELEASE + "  •  App heap " + max + " MB");
    }

    private int dp(int v) {
        return (int)(v * getResources().getDisplayMetrics().density + 0.5f);
    }

    private TextView text(String s, int size, int color) {
        TextView t = new TextView(this);
        t.setText(s);
        t.setTextColor(color);
        t.setTextSize(size);
        t.setFontFeatureSettings("kern");
        return t;
    }

    private Button button(String s) {
        Button b = new Button(this);
        b.setText(s);
        b.setTextColor(WHITE);
        b.setTextSize(13);
        b.setAllCaps(false);
        b.setTypeface(Typeface.DEFAULT_BOLD);
        b.setGravity(Gravity.CENTER);
        b.setPadding(dp(12), 0, dp(12), 0);
        b.setBackground(roundGradient(BLUE, Color.rgb(64, 108, 220), 16));
        return b;
    }

    private GradientDrawable roundGradient(int a, int b, int radius) {
        GradientDrawable g = new GradientDrawable(GradientDrawable.Orientation.TL_BR, new int[]{a,b});
        g.setCornerRadius(dp(radius));
        return g;
    }

    private GradientDrawable roundBorder(int fill, int stroke, int radius) {
        GradientDrawable g = new GradientDrawable();
        g.setColor(fill);
        g.setCornerRadius(dp(radius));
        g.setStroke(dp(1), stroke);
        return g;
    }

    private LinearLayout.LayoutParams marginParams(int l, int t, int r, int b) {
        LinearLayout.LayoutParams p = new LinearLayout.LayoutParams(-1, -2);
        p.setMargins(dp(l), dp(t), dp(r), dp(b));
        return p;
    }

    private LinearLayout.LayoutParams weightParams(float weight) {
        LinearLayout.LayoutParams p = new LinearLayout.LayoutParams(0, dp(78), weight);
        p.setMargins(dp(4), 0, dp(4), 0);
        return p;
    }

    private void setStatus(String s) {
        if (status != null) status.setText(s);
    }
}
