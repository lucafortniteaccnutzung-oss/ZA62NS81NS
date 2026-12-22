package com.example.grabber;

import android.app.Activity;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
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
        card.addView(text("This App Is Unavailable On Phone", 24, "#FFFFFF", true));
        card.addView(text("PC ONLY NOW", 18, "#FBBF24", true));
        card.addView(text(
                "We are sorry for the news. From now on, this app is no longer "
                + "available on mobile phones and can only be used on PC.\n\n"
                + "We know many of you enjoyed using it on your phone, and we "
                + "understand this change is disappointing.\n\n"
                + "Thank you for your support and patience. We hope to see you on PC!",
                15, "#CBD5E1", false));

        Button close = new Button(this);
        close.setText("Close App");
        close.setTextColor(Color.parseColor("#0F172A"));
        close.setAllCaps(false);
        GradientDrawable btnBg = new GradientDrawable();
        btnBg.setColor(Color.parseColor("#38BDF8"));
        btnBg.setCornerRadius(dp(14));
        close.setBackground(btnBg);
        close.setOnClickListener(v -> finishAffinity());
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(-1, dp(52));
        lp.topMargin = dp(16);
        card.addView(close, lp);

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
