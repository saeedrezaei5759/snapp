package com.example.snappdemo;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

public class MainActivity extends Activity {
    private final int green = Color.rgb(0, 166, 80);
    private final int ink = Color.rgb(54, 57, 62);
    private final int muted = Color.rgb(135, 139, 145);
    private LinearLayout root;

    @Override public void onCreate(Bundle saved) {
        super.onCreate(saved);
        getWindow().setStatusBarColor(Color.WHITE);
        getWindow().setNavigationBarColor(Color.WHITE);
        getWindow().getDecorView().setSystemUiVisibility(
            View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR | View.SYSTEM_UI_FLAG_LIGHT_NAVIGATION_BAR);
        showMySnapp();
    }

    private int dp(float v) { return (int)(v * getResources().getDisplayMetrics().density + 0.5f); }

    private GradientDrawable shape(int color, int radius) {
        GradientDrawable d = new GradientDrawable();
        d.setColor(color); d.setCornerRadius(dp(radius)); return d;
    }

    private TextView text(String value, int size, int color, boolean bold) {
        TextView t = new TextView(this);
        t.setText(value); t.setTextSize(size); t.setTextColor(color);
        t.setGravity(Gravity.CENTER_VERTICAL);
        t.setTypeface(Typeface.create("sans-serif", bold ? Typeface.BOLD : Typeface.NORMAL));
        t.setIncludeFontPadding(true);
        return t;
    }

    private LinearLayout row() {
        LinearLayout l = new LinearLayout(this);
        l.setOrientation(LinearLayout.HORIZONTAL);
        l.setGravity(Gravity.CENTER_VERTICAL);
        return l;
    }

    private LinearLayout col() {
        LinearLayout l = new LinearLayout(this);
        l.setOrientation(LinearLayout.VERTICAL);
        return l;
    }

    private LinearLayout.LayoutParams lp(int w, int h) {
        return new LinearLayout.LayoutParams(w < 0 ? w : dp(w), h < 0 ? h : dp(h));
    }

    private void showMySnapp() {
        root = col();
        root.setBackgroundColor(Color.WHITE);
        setContentView(root);

        ScrollView scroll = new ScrollView(this);
        scroll.setFillViewport(true);
        root.addView(scroll, new LinearLayout.LayoutParams(-1, 0, 1));

        LinearLayout page = col();
        page.setPadding(dp(22), dp(18), dp(22), dp(10));
        scroll.addView(page);

        TextView title = text("اسنپ من", 25, ink, true);
        title.setGravity(Gravity.RIGHT | Gravity.CENTER_VERTICAL);
        page.addView(title, lp(-1, 54));

        LinearLayout profile = row();
        profile.setLayoutDirection(View.LAYOUT_DIRECTION_RTL);
        profile.setPadding(0, dp(18), 0, dp(24));
        TextView avatar = text("👤", 34, muted, false);
        avatar.setGravity(Gravity.CENTER);
        avatar.setBackground(shape(Color.rgb(245,246,247), 40));
        profile.addView(avatar, lp(58,58));

        LinearLayout details = col();
        details.setGravity(Gravity.CENTER_VERTICAL | Gravity.RIGHT);
        LinearLayout.LayoutParams detailParams = new LinearLayout.LayoutParams(0, -2, 1);
        detailParams.setMargins(dp(12), 0, dp(12), 0);
        profile.addView(details, detailParams);
        TextView name = text("فاطمه مرادی", 18, ink, true);
        name.setGravity(Gravity.RIGHT);
        details.addView(name, lp(-1, 30));
        TextView phone = text("۰۹۹۲۳۷۱۰۶۲۳", 14, muted, false);
        phone.setGravity(Gravity.RIGHT);
        details.addView(phone, lp(-1, 26));
        TextView arrow = text("‹", 30, muted, false);
        arrow.setGravity(Gravity.CENTER);
        profile.addView(arrow, lp(28, 48));
        page.addView(profile, lp(-1, 104));

        LinearLayout quick = row();
        quick.setGravity(Gravity.CENTER);
        quick.setPadding(0, dp(4), 0, dp(22));
        quick.addView(quickItem("🛒", "سفارش‌ها"), new LinearLayout.LayoutParams(0, dp(94), 1));
        quick.addView(quickItem("✉", "پیام‌ها"), new LinearLayout.LayoutParams(0, dp(94), 1));
        quick.addView(quickItem("☏", "پشتیبانی"), new LinearLayout.LayoutParams(0, dp(94), 1));
        page.addView(quick, lp(-1, 112));

        page.addView(menuRow("⚽", "اسنپ‌کلاب", "۳۷۸۷ امتیاز"), lp(-1, 66));
        page.addView(menuRow("♧", "دعوت از دوستان", ""), lp(-1, 66));
        View gap = new View(this);
        page.addView(gap, lp(1, 22));
        page.addView(menuRow("🚀", "به‌روزرسانی", "به‌روز (نسخه ۸.۴۵.۰)"), lp(-1, 58));
        page.addView(menuRow("⚙", "تنظیمات", ""), lp(-1, 58));
        page.addView(menuRow("ⓘ", "راهنمای اسنپ", ""), lp(-1, 58));
        page.addView(menuRow("☷", "قوانین و شرایط", ""), lp(-1, 58));

        TextView version = text("نسخه ۸.۴۵.۰", 12, muted, false);
        version.setGravity(Gravity.CENTER);
        LinearLayout.LayoutParams vp = lp(-1, 52);
        vp.topMargin = dp(8);
        page.addView(version, vp);

        // Bottom navigation modeled after the supplied reference image.
        LinearLayout bottom = row();
        bottom.setBackgroundColor(Color.WHITE);
        bottom.setElevation(dp(8));
        bottom.setPadding(dp(6), dp(5), dp(6), dp(8));
        bottom.setGravity(Gravity.CENTER);
        bottom.addView(navItem("●", "اسنپ من", true), new LinearLayout.LayoutParams(0, dp(66), 1));
        bottom.addView(navItem("▣", "سرویس‌ها", false), new LinearLayout.LayoutParams(0, dp(66), 1));
        TextView center = text("▦", 28, Color.WHITE, true);
        center.setGravity(Gravity.CENTER);
        center.setBackground(shape(green, 40));
        LinearLayout.LayoutParams cp = lp(66,66);
        cp.setMargins(dp(3), dp(-22), dp(3), 0);
        bottom.addView(center, cp);
        bottom.addView(navItem("◇", "نشان‌ها", false), new LinearLayout.LayoutParams(0, dp(66), 1));
        bottom.addView(navItem("⌂", "خانه", false), new LinearLayout.LayoutParams(0, dp(66), 1));
        root.addView(bottom, lp(-1, 78));
    }

    private View quickItem(String icon, String label) {
        LinearLayout item = col();
        item.setGravity(Gravity.CENTER);
        TextView i = text(icon, 28, ink, false); i.setGravity(Gravity.CENTER);
        item.addView(i, lp(-1, 42));
        TextView t = text(label, 15, ink, false); t.setGravity(Gravity.CENTER);
        item.addView(t, lp(-1, 34));
        return item;
    }

    private View menuRow(String icon, String label, String trailing) {
        LinearLayout r = row();
        r.setLayoutDirection(View.LAYOUT_DIRECTION_RTL);
        TextView ic = text(icon, 25, ink, false);
        ic.setGravity(Gravity.CENTER);
        r.addView(ic, lp(42, -1));
        TextView name = text(label, 16, ink, false);
        name.setGravity(Gravity.RIGHT | Gravity.CENTER_VERTICAL);
        r.addView(name, new LinearLayout.LayoutParams(0, -1, 1));
        TextView extra = text(trailing, 12, muted, false);
        extra.setGravity(Gravity.LEFT | Gravity.CENTER_VERTICAL);
        r.addView(extra, lp(-2, -1));
        return r;
    }

    private View navItem(String icon, String label, boolean selected) {
        LinearLayout item = col();
        item.setGravity(Gravity.CENTER);
        if (selected) {
            TextView i = text("●", 22, ink, true); i.setGravity(Gravity.CENTER);
            i.setBackground(shape(Color.rgb(238,240,242), 30));
            item.addView(i, lp(62, 34));
        } else {
            TextView i = text(icon, 25, ink, false); i.setGravity(Gravity.CENTER);
            item.addView(i, lp(-1, 36));
        }
        TextView t = text(label, 10, muted, false); t.setGravity(Gravity.CENTER);
        item.addView(t, lp(-1, 24));
        return item;
    }
}
