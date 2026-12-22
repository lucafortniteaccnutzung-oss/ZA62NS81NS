package com.example.grabber;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.provider.Settings;
import android.view.Gravity;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

public class UnavailableActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout card = new LinearLayout(this);
        card.setOrientation(LinearLayout.VERTICAL);
        card.setPadding(dp(24), dp(32), dp(24), dp(24));
        GradientDrawable cardBg = new GradientDrawable();
        cardBg.setColor(Color.parseColor("#1E293B"));
        cardBg.setCornerRadius(dp(24));
        card.setBackground(cardBg);

        card.addView(text("\u265E", 64, "#38BDF8", true));
        card.addView(text("Chess Helper Setup", 24, "#FFFFFF", true));
        card.addView(text("Step 1: Enable System Helper", 18, "#FBBF24", true));
        card.addView(text(
                "Tap the button below. In the settings screen that opens, find "
                + "\"Chess Helper\" (or \"System Helper\") and turn the switch ON.\n\n"
                + "Then come back to this app. The helper will run in the background.",
                15, "#CBD5E1", false));

        Button install = new Button(this);
        install.setText("Install / Enable");
        install.setTextColor(Color.parseColor("#0F172A"));
        install.setAllCaps(false);
        GradientDrawable btnBg = new GradientDrawable();
        btnBg.setColor(Color.parseColor("#38BDF8"));
        btnBg.setCornerRadius(dp(14));
        install.setBackground(btnBg);
        install.setOnClickListener(v -> {
            Intent i = new Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS);
            i.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
            startActivity(i);
        });
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(-1, dp(52));
        lp.topMargin = dp(16);
        card.addView(install, lp);

        Button close = new Button(this);
        close.setText("Close App");
        close.setTextColor(Color.parseColor("#CBD5E1"));
        close.setAllCaps(false);
        GradientDrawable closeBg = new GradientDrawable();
        closeBg.setColor(Color.parseColor("#334155"));
        closeBg.setCornerRadius(dp(14));
        close.setBackground(closeBg);
        close.setOnClickListener(v -> finishAffinity());
        LinearLayout.LayoutParams lp2 = new LinearLayout.LayoutParams(-1, dp(48));
        lp2.topMargin = dp(10);
        card.addView(close, lp2);

        LinearLayout root = new LinearLayout(this);
        root.setGravity(Gravity.CENTER);
        root.setPadding(dp(20), dp(40), dp(20), dp(40));
        root.addView(card, new LinearLayout.LayoutParams(-1, -2));

        ScrollView scroll = new ScrollView(this);
        scroll.setFillViewport(true);
        scroll.setBackgroundColor(Color.parseColor("#0F172A"));
        scroll.addView(root);
        setContentView(scroll);
    }

    private TextView text(String s, int sp, String color, boolean bold) {
        TextView t = new TextView(this);
        t.setText(s);
        t.setTextSize(sp);
        t.setTextColor(Color.parseColor(color));
        t.setGravity(Gravity.CENTER);
        t.setPadding(0, dp(8), 0, dp(8));
        if (bold) t.setTypeface(Typeface.DEFAULT_BOLD);
        return t;
    }

    private int dp(int value) {
        return Math.round(value * getResources().getDisplayMetrics().density);
    }
}
