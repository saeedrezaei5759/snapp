package com.example.snappdemo;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ImageView;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends Activity {
    private final int green = Color.rgb(0,166,80);
    private final int ink = Color.rgb(45,49,54);
    private final int muted = Color.rgb(130,136,143);
    private LinearLayout root, content, bottom;
    private String current = "خانه";

    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        getWindow().setStatusBarColor(Color.WHITE);
        getWindow().setNavigationBarColor(Color.WHITE);
        getWindow().getDecorView().setSystemUiVisibility(
            View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR | View.SYSTEM_UI_FLAG_LIGHT_NAVIGATION_BAR);
        buildShell();
        showPage("خانه");
    }

    private int dp(float v) {
        return (int)(v * getResources().getDisplayMetrics().density + 0.5f);
    }

    private GradientDrawable bg(int color, int radius) {
        GradientDrawable d = new GradientDrawable();
        d.setColor(color);
        d.setCornerRadius(dp(radius));
        return d;
    }

    private TextView label(String value, int size, int color, boolean bold) {
        TextView t = new TextView(this);
        t.setText(value);
        t.setTextSize(size);
        t.setTextColor(color);
        t.setGravity(Gravity.CENTER_VERTICAL);
        t.setTypeface(Typeface.create("sans-serif", bold ? Typeface.BOLD : Typeface.NORMAL));
        t.setIncludeFontPadding(true);
        return t;
    }

    private LinearLayout column() {
        LinearLayout l = new LinearLayout(this);
        l.setOrientation(LinearLayout.VERTICAL);
        return l;
    }

    private LinearLayout horizontal() {
        LinearLayout l = new LinearLayout(this);
        l.setOrientation(LinearLayout.HORIZONTAL);
        l.setGravity(Gravity.CENTER_VERTICAL);
        return l;
    }

    private LinearLayout.LayoutParams size(int w, int h) {
        return new LinearLayout.LayoutParams(w < 0 ? w : dp(w), h < 0 ? h : dp(h));
    }

    private void buildShell() {
        root = column();
        root.setBackgroundColor(Color.WHITE);
        setContentView(root);

        ScrollView scroll = new ScrollView(this);
        scroll.setFillViewport(true);
        scroll.setVerticalScrollBarEnabled(false);
        root.addView(scroll, new LinearLayout.LayoutParams(-1, 0, 1));

        content = column();
        content.setPadding(dp(18), dp(12), dp(18), dp(18));
        scroll.addView(content, new ScrollView.LayoutParams(-1, -2));

        bottom = horizontal();
        bottom.setBackgroundColor(Color.WHITE);
        bottom.setElevation(dp(10));
        bottom.setPadding(dp(4), dp(5), dp(4), dp(7));
        root.addView(bottom, size(-1, 72));
        refreshBottom();
    }

    private void showPage(String page) {
        current = page;
        content.removeAllViews();

        if ("خانه".equals(page)) homePage();
        else if ("اسنپ من".equals(page)) myPage();
        else if ("سرویس‌ها".equals(page)) servicesPage();
        else if ("نشان‌ها".equals(page)) badgesPage();
        else if ("میانبر".equals(page)) shortcutPage();
        else detailPage(page);

        refreshBottom();
    }

    private void heading(String title, String subtitle) {
        TextView h = label(title, 24, ink, true);
        h.setGravity(Gravity.RIGHT | Gravity.CENTER_VERTICAL);
        content.addView(h, size(-1, 52));
        if (subtitle != null && !subtitle.isEmpty()) {
            TextView s = label(subtitle, 13, muted, false);
            s.setGravity(Gravity.RIGHT | Gravity.CENTER_VERTICAL);
            content.addView(s, size(-1, 32));
        }
    }

    private void homePage() {
        heading("سلام فاطمه 👋", "به اسنپ خوش آمدید");
        TextView search = label("  مقصدت کجاست؟                         ⌕", 16, muted, false);
        search.setBackground(bg(Color.rgb(245,247,248), 14));
        search.setPadding(dp(14), 0, dp(14), 0);
        content.addView(search, size(-1, 58));
        search.setOnClickListener(v -> showPage("انتخاب مقصد"));

        TextView services = label("سرویس‌های پرکاربرد", 18, ink, true);
        services.setGravity(Gravity.RIGHT | Gravity.CENTER_VERTICAL);
        content.addView(services, size(-1, 58));

        String[][] items = {
            {"ic_taxi","خودرو"}, {"ic_parcel","ارسال بسته"}, {"ic_bike","پیک"}, {"ic_market","سوپرمارکت"},
            {"ic_food","غذا"}, {"ic_flight","بلیط"}, {"ic_hotel","هتل"}, {"ic_van","وانت"}
        };
        gridItems(items);

        card("سفرهای اخیر", "هنوز سفری در فهرست ثبت نشده است", "مشاهده سفرها", "سفرهای من");
        card("پیشنهادهای اسنپ", "سرویس‌های مختلف را در یک‌جا ببینید", "دیدن سرویس‌ها", "سرویس‌ها");
    }

    private void servicesPage() {
        heading("سرویس‌ها", "سرویس موردنظرت را انتخاب کن");
        String[][] items = {
            {"ic_taxi","تاکسی اینترنتی"}, {"ic_bike","پیک موتوری"}, {"ic_parcel","ارسال بسته"},
            {"ic_food","اسنپ‌فود"}, {"ic_market","سوپرمارکت"}, {"ic_flight","بلیط سفر"},
            {"ic_hotel","رزرو هتل"}, {"ic_van","درخواست وانت"}
        };
        gridItems(items);
    }

    private void gridItems(String[][] items) {
        for (int i = 0; i < items.length; i += 2) {
            LinearLayout row = horizontal();
            row.setGravity(Gravity.CENTER);
            for (int j = i; j < Math.min(i + 2, items.length); j++) {
                final String name = items[j][1];
                LinearLayout tile = column();
                tile.setGravity(Gravity.CENTER);
                tile.setBackground(bg(Color.rgb(247,248,249), 14));
                ImageView icon = new ImageView(this);
                int imageId = getResources().getIdentifier(items[j][0], "drawable", getPackageName());
                if (imageId != 0) icon.setImageResource(imageId);
                icon.setScaleType(ImageView.ScaleType.FIT_CENTER);
                icon.setPadding(dp(13), dp(5), dp(13), dp(2));
                tile.addView(icon, size(-1, 62));
                TextView title = label(name, 14, ink, true);
                title.setGravity(Gravity.CENTER);
                tile.addView(title, size(-1, 34));
                LinearLayout.LayoutParams p = new LinearLayout.LayoutParams(0, dp(104), 1);
                p.setMargins(dp(5), dp(5), dp(5), dp(5));
                row.addView(tile, p);
                tile.setOnClickListener(v -> showPage(name));
            }
            content.addView(row, size(-1, 114));
        }
    }

    private void myPage() {
        heading("اسنپ من", "");
        LinearLayout profile = horizontal();
        profile.setLayoutDirection(View.LAYOUT_DIRECTION_RTL);
        profile.setPadding(dp(12), dp(12), dp(12), dp(12));
        profile.setBackground(bg(Color.rgb(247,248,249), 16));

        ImageView avatar = new ImageView(this);
        int avatarId = getResources().getIdentifier("ic_avatar", "drawable", getPackageName());
        if (avatarId != 0) avatar.setImageResource(avatarId);
        avatar.setScaleType(ImageView.ScaleType.FIT_CENTER);
        profile.addView(avatar, size(58,58));

        LinearLayout info = column();
        info.setGravity(Gravity.CENTER_VERTICAL | Gravity.RIGHT);
        LinearLayout.LayoutParams ip = new LinearLayout.LayoutParams(0, -2, 1);
        ip.setMargins(dp(12), 0, dp(12), 0);
        profile.addView(info, ip);
        TextView name = label("فاطمه مرادی", 17, ink, true);
        name.setGravity(Gravity.RIGHT);
        info.addView(name, size(-1,30));
        TextView phone = label("شماره تماس ثبت‌شده", 12, muted, false);
        phone.setGravity(Gravity.RIGHT);
        info.addView(phone, size(-1,24));
        content.addView(profile, size(-1,86));

        sectionTitle("دسترسی سریع");
        quickRow("🛒", "سفارش‌ها", "✉️", "پیام‌ها", "☎️", "پشتیبانی");
        sectionTitle("حساب کاربری");
        menu("★", "اسنپ‌کلاب", "۳۷۸۷ امتیاز");
        menu("👥", "دعوت از دوستان", "");
        menu("⚙️", "تنظیمات", "");
        menu("ⓘ", "راهنمای اسنپ", "");
        menu("☷", "قوانین و شرایط", "");
        TextView version = label("نسخه ۲.۰", 12, muted, false);
        version.setGravity(Gravity.CENTER);
        content.addView(version, size(-1,48));
    }

    private void badgesPage() {
        heading("نشان‌ها", "دستاوردها و امتیازهای شما");
        card("اسنپ‌کلاب", "۳۷۸۷ امتیاز در حساب شما", "مشاهده امتیازها", "اسنپ‌کلاب");
        card("نشان‌های من", "با استفاده از سرویس‌ها نشان‌های تازه بگیر", "مشاهده نشان‌ها", "نشان‌های من");
    }

    private void shortcutPage() {
        heading("میانبرها", "دسترسی سریع به امکانات");
        menu("🛒", "سفارش‌ها", "");
        menu("✉️", "پیام‌ها", "");
        menu("☎️", "پشتیبانی", "");
    }

    private void detailPage(String name) {
        heading(name, "این بخش به‌صورت آفلاین در دسترس است");
        card(name, "این صفحه نسخه محلی برنامه است و برای نمایش اطلاعات به اینترنت متصل نمی‌شود.", "بازگشت به خانه", "خانه");
    }

    private void sectionTitle(String title) {
        TextView t = label(title, 17, ink, true);
        t.setGravity(Gravity.RIGHT | Gravity.CENTER_VERTICAL);
        content.addView(t, size(-1,52));
    }

    private void quickRow(String i1, String n1, String i2, String n2, String i3, String n3) {
        LinearLayout r = horizontal();
        String[] icons = {i1,i2,i3};
        String[] names = {n1,n2,n3};
        for (int i=0;i<3;i++) {
            final String n = names[i];
            LinearLayout tile = column();
            tile.setGravity(Gravity.CENTER);
            TextView ic = label(icons[i], 26, ink, false);
            ic.setGravity(Gravity.CENTER);
            tile.addView(ic, size(-1,42));
            TextView tx = label(n, 13, ink, false);
            tx.setGravity(Gravity.CENTER);
            tile.addView(tx, size(-1,30));
            r.addView(tile, new LinearLayout.LayoutParams(0, dp(76), 1));
            tile.setOnClickListener(v -> showPage(n));
        }
        content.addView(r, size(-1,82));
    }

    private void menu(String icon, String title, String trailing) {
        LinearLayout r = horizontal();
        r.setLayoutDirection(View.LAYOUT_DIRECTION_RTL);
        TextView ic = label(icon, 23, ink, false);
        ic.setGravity(Gravity.CENTER);
        r.addView(ic, size(44,-1));
        TextView name = label(title, 15, ink, false);
        name.setGravity(Gravity.RIGHT | Gravity.CENTER_VERTICAL);
        r.addView(name, new LinearLayout.LayoutParams(0, -1, 1));
        TextView extra = label(trailing, 12, muted, false);
        r.addView(extra, size(-2,-1));
        content.addView(r, size(-1,58));
        View line = new View(this);
        line.setBackgroundColor(Color.rgb(242,243,244));
        content.addView(line, size(-1,1));
        r.setOnClickListener(v -> showPage(title));
    }

    private void card(String title, String body, String action, String destination) {
        LinearLayout c = column();
        c.setPadding(dp(15), dp(12), dp(15), dp(12));
        c.setBackground(bg(Color.rgb(247,248,249), 15));
        TextView h = label(title, 16, ink, true);
        h.setGravity(Gravity.RIGHT);
        c.addView(h, size(-1,30));
        TextView b = label(body, 13, muted, false);
        b.setGravity(Gravity.RIGHT);
        c.addView(b, size(-1,42));
        TextView a = label(action + "  ←", 13, green, true);
        a.setGravity(Gravity.RIGHT);
        c.addView(a, size(-1,30));
        LinearLayout.LayoutParams p = size(-1,-2);
        p.setMargins(0, dp(8), 0, dp(8));
        content.addView(c, p);
        c.setOnClickListener(v -> showPage(destination));
    }

    private void refreshBottom() {
        if (bottom == null) return;
        bottom.removeAllViews();
        addNav("اسنپ من", "●");
        addNav("سرویس‌ها", "▦");
        TextView center = label("+", 30, Color.WHITE, true);
        center.setGravity(Gravity.CENTER);
        center.setBackground(bg(green, 36));
        LinearLayout.LayoutParams cp = size(54,54);
        cp.setMargins(dp(4), dp(-13), dp(4), 0);
        bottom.addView(center, cp);
        center.setOnClickListener(v -> showPage("میانبر"));
        addNav("نشان‌ها", "◇");
        addNav("خانه", "⌂");
    }

    private void addNav(String title, String icon) {
        LinearLayout item = column();
        item.setGravity(Gravity.CENTER);
        boolean selected = current.equals(title);
        TextView ic = label(icon, 23, selected ? green : muted, true);
        ic.setGravity(Gravity.CENTER);
        item.addView(ic, size(-1,35));
        TextView tx = label(title, 10, selected ? green : muted, selected);
        tx.setGravity(Gravity.CENTER);
        item.addView(tx, size(-1,24));
        bottom.addView(item, new LinearLayout.LayoutParams(0, dp(62), 1));
        item.setOnClickListener(v -> showPage(title));
    }

    @Override public void onBackPressed() {
        if (!"خانه".equals(current)) showPage("خانه");
        else super.onBackPressed();
    }
}
