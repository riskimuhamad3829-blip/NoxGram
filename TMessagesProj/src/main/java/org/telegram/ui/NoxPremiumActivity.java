package org.telegram.ui;

import static org.telegram.messenger.AndroidUtilities.dp;

import android.content.Context;
import android.graphics.Camera;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.SystemClock;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

import org.telegram.messenger.LocaleController;
import org.telegram.messenger.MessagesController;
import org.telegram.messenger.NoxConfig;
import org.telegram.messenger.R;
import org.telegram.ui.ActionBar.ActionBar;
import org.telegram.ui.ActionBar.BackDrawable;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Components.LayoutHelper;
import org.telegram.ui.Components.Switch;

public class NoxPremiumActivity extends BaseFragment {

    @Override
    public View createView(Context context) {
        actionBar.setBackButtonDrawable(new BackDrawable(false));
        actionBar.setAllowOverlayTitle(true);
        actionBar.setTitle("NoxGram Premium");
        actionBar.setBackgroundColor(0xFF0E0B1A);
        actionBar.setTitleColor(0xFFFFFFFF);
        actionBar.setItemsColor(0xFFFFFFFF, false);
        actionBar.setActionBarMenuOnItemClick(new ActionBar.ActionBarMenuOnItemClick() {
            @Override
            public void onItemClick(int id) {
                if (id == -1) {
                    finishFragment();
                }
            }
        });

        ScrollView scrollView = new ScrollView(context);
        scrollView.setFillViewport(true);
        scrollView.setBackgroundColor(0xFF0A0B0F);

        LinearLayout root = new LinearLayout(context);
        root.setOrientation(LinearLayout.VERTICAL);
        scrollView.addView(root, LayoutHelper.createScroll(LayoutHelper.MATCH_PARENT, LayoutHelper.WRAP_CONTENT, Gravity.TOP));

        // Hero banner with 3D rotating crescent moon
        LinearLayout hero = new LinearLayout(context);
        hero.setOrientation(LinearLayout.VERTICAL);
        hero.setGravity(Gravity.CENTER_HORIZONTAL);
        hero.setPadding(dp(20), dp(18), dp(20), dp(26));
        GradientDrawable heroBg = new GradientDrawable(
                GradientDrawable.Orientation.TOP_BOTTOM,
                new int[]{0xFF0E0B1A, 0xFF1F1242, 0xFF0A0B0F}
        );
        hero.setBackground(heroBg);

        NoxMoonView moonView = new NoxMoonView(context);
        hero.addView(moonView, LayoutHelper.createLinear(180, 180, Gravity.CENTER_HORIZONTAL));

        TextView title = new TextView(context);
        title.setText("NoxGram Premium");
        title.setTextColor(0xFFFFFFFF);
        title.setTextSize(TypedValue.COMPLEX_UNIT_DIP, 26);
        title.setTypeface(Typeface.DEFAULT_BOLD);
        title.setGravity(Gravity.CENTER);
        hero.addView(title, LayoutHelper.createLinear(LayoutHelper.WRAP_CONTENT, LayoutHelper.WRAP_CONTENT, Gravity.CENTER_HORIZONTAL, 0, 8, 0, 6));

        TextView subtitle = new TextView(context);
        subtitle.setText("Semua fitur Premium, Stealth, Magic Text, & Anti-Scam terbuka penuh secara gratis.");
        subtitle.setTextColor(0xFFB8B5D1);
        subtitle.setTextSize(TypedValue.COMPLEX_UNIT_DIP, 14);
        subtitle.setGravity(Gravity.CENTER);
        hero.addView(subtitle, LayoutHelper.createLinear(LayoutHelper.MATCH_PARENT, LayoutHelper.WRAP_CONTENT, Gravity.CENTER_HORIZONTAL, 12, 0, 12, 14));

        // Clean pill badge with native crescent moon icon (zero emojis)
        LinearLayout badgeRow = new LinearLayout(context);
        badgeRow.setOrientation(LinearLayout.HORIZONTAL);
        badgeRow.setGravity(Gravity.CENTER_VERTICAL);
        badgeRow.setPadding(dp(14), dp(7), dp(16), dp(7));
        GradientDrawable badgeBg = new GradientDrawable(
                GradientDrawable.Orientation.LEFT_RIGHT,
                new int[]{0xFF7B3FE4, 0xFF4776E6}
        );
        badgeBg.setCornerRadius(dp(20));
        badgeRow.setBackground(badgeBg);

        ImageView badgeIcon = new ImageView(context);
        badgeIcon.setImageResource(R.drawable.ic_nox_moon);
        badgeIcon.setColorFilter(new PorterDuffColorFilter(0xFFFFFFFF, PorterDuff.Mode.SRC_IN));
        badgeRow.addView(badgeIcon, LayoutHelper.createLinear(16, 16, Gravity.CENTER_VERTICAL, 0, 0, 8, 0));

        TextView badgeText = new TextView(context);
        badgeText.setText("NOXGRAM PREMIUM AKTIF");
        badgeText.setTextColor(0xFFFFFFFF);
        badgeText.setTextSize(TypedValue.COMPLEX_UNIT_DIP, 12);
        badgeText.setTypeface(Typeface.DEFAULT_BOLD);
        badgeRow.addView(badgeText, LayoutHelper.createLinear(LayoutHelper.WRAP_CONTENT, LayoutHelper.WRAP_CONTENT));

        hero.addView(badgeRow, LayoutHelper.createLinear(LayoutHelper.WRAP_CONTENT, LayoutHelper.WRAP_CONTENT, Gravity.CENTER_HORIZONTAL));

        root.addView(hero, LayoutHelper.createLinear(LayoutHelper.MATCH_PARENT, LayoutHelper.WRAP_CONTENT));

        // Native vector-icon feature list (zero Unicode emojis)
        LinearLayout listContainer = new LinearLayout(context);
        listContainer.setOrientation(LinearLayout.VERTICAL);
        listContainer.setPadding(dp(16), dp(4), dp(16), dp(28));

        addFeatureRow(context, listContainer, R.drawable.settings_power, 0xFFFF9500, 0xFFFF5E3A,
                "Turbo Download Speed", "Percepat download video & file besar dengan 12 koneksi paralel.",
                NoxConfig.turboDownload(), NoxConfig::setTurboDownload);

        addFeatureRow(context, listContainer, R.drawable.settings_data, 0xFF00C6FF, 0xFF0072FF,
                "Zero Sponsored Ads", "Hilangkan semua pesan iklan dan sponsor di channel publik.",
                NoxConfig.noAds(), NoxConfig::setNoAds);

        addFeatureRow(context, listContainer, R.drawable.settings_account, 0xFF56CCF2, 0xFF2F80ED,
                "5 Akun Sekaligus (Limit Premium)", "Login hingga 5 akun secara bersamaan tanpa batas 3 akun gratis.",
                NoxConfig.unlimitedAccounts(), NoxConfig::setUnlimitedAccounts);

        addFeatureRow(context, listContainer, R.drawable.settings_privacy, 0xFF8E54E9, 0xFF4776E6,
                "Ghost Mode & Story Stealth", "Baca chat & tonton Story tanpa centang dua, tanpa online, tanpa cooldown.",
                NoxConfig.ghostMode(), NoxConfig::setGhostMode);

        addFeatureRow(context, listContainer, R.drawable.settings_policy, 0xFF11998E, 0xFF38EF7D,
                "Anti-Delete Messages", "Pesan yang dihapus lawan chat atau scammer tetap aman tersimpan di HP.",
                NoxConfig.antiDelete(), NoxConfig::setAntiDelete);

        addFeatureRow(context, listContainer, R.drawable.settings_devices, 0xFFF2994A, 0xFFF2C94C,
                "Allow Screenshots (Anti-Scam)", "Bypass blokir screenshot (FLAG_SECURE) di chat, foto, & story terkunci.",
                NoxConfig.allowScreenshots(), NoxConfig::setAllowScreenshots);

        addFeatureRow(context, listContainer, R.drawable.settings_chat, 0xFF36D1DC, 0xFF5B86E5,
                "Forced Copy", "Tetap bisa menyalin teks dari grup, channel, & chat yang dikunci.",
                NoxConfig.forceCopy(), NoxConfig::setForceCopy);

        addFeatureRow(context, listContainer, R.drawable.settings_folders, 0xFFEC008C, 0xFFFC6767,
                "No-Quote Forward", "Teruskan pesan secara otomatis tanpa mencantumkan nama pengirim asli.",
                NoxConfig.noQuoteForward(), NoxConfig::setNoQuoteForward);

        addFeatureRow(context, listContainer, R.drawable.settings_features, 0xFF7B3FE4, 0xFF9B51E0,
                "Nox Magic Text (.sc .bf .gl .rv .card)", "Ubah gaya teks otomatis di chat agar tampil unik di semua HP lawan bicara.",
                NoxConfig.magicText(), NoxConfig::setMagicText);

        addFeatureRow(context, listContainer, R.drawable.settings_language, 0xFF6A11CB, 0xFF2575FC,
                "Timestamp Akurat Sampai Detik", "Tampilkan waktu kirim pesan akurat hingga detik (HH:mm:ss).",
                NoxConfig.showSeconds(), v -> {
                    NoxConfig.setShowSeconds(v);
                    LocaleController.getInstance().recreateFormatters();
                });

        addFeatureRow(context, listContainer, R.drawable.settings_stars, 0xFFFFB75E, 0xFFED8F03,
                "Unlock Semua Ikon Aplikasi", "Buka seluruh pilihan ikon aplikasi Premium di pengaturan tampilan.",
                NoxConfig.unlockAppIcons(), NoxConfig::setUnlockAppIcons);

        addFeatureRow(context, listContainer, R.drawable.settings_calls, 0xFFEB3349, 0xFFF45C43,
                "Anti-Kepencet Telepon", "Munculkan konfirmasi sebelum memulai panggilan suara atau video.",
                NoxConfig.confirmBeforeCall(), NoxConfig::setConfirmBeforeCall);

        // Developer credit card
        LinearLayout devCard = new LinearLayout(context);
        devCard.setOrientation(LinearLayout.HORIZONTAL);
        devCard.setGravity(Gravity.CENTER_VERTICAL);
        devCard.setPadding(dp(14), dp(14), dp(16), dp(14));
        GradientDrawable devBg = new GradientDrawable();
        devBg.setColor(0xFF171329);
        devBg.setCornerRadius(dp(14));
        devBg.setStroke(dp(1), 0xFF473380);
        devCard.setBackground(devBg);

        devCard.addView(createIconBadge(context, R.drawable.ic_nox_moon, 0xFF7B3FE4, 0xFF4776E6),
                LayoutHelper.createLinear(38, 38, Gravity.CENTER_VERTICAL, 0, 0, 14, 0));

        LinearLayout devText = new LinearLayout(context);
        devText.setOrientation(LinearLayout.VERTICAL);
        TextView devTitle = new TextView(context);
        devTitle.setText("Developer NoxGram (@RISKI_STOREE)");
        devTitle.setTextColor(0xFFFFFFFF);
        devTitle.setTextSize(TypedValue.COMPLEX_UNIT_DIP, 14.5f);
        devTitle.setTypeface(Typeface.DEFAULT_BOLD);
        devText.addView(devTitle);

        TextView devSub = new TextView(context);
        devSub.setText("Ketuk untuk menghubungi Developer langsung di NoxGram");
        devSub.setTextColor(0xFFA7A3C8);
        devSub.setTextSize(TypedValue.COMPLEX_UNIT_DIP, 12);
        devText.addView(devSub, LayoutHelper.createLinear(LayoutHelper.MATCH_PARENT, LayoutHelper.WRAP_CONTENT, 0, 2, 0, 0));

        devCard.addView(devText, LayoutHelper.createLinear(0, LayoutHelper.WRAP_CONTENT, 1f));
        devCard.setOnClickListener(v -> MessagesController.getInstance(currentAccount).openByUserName("RISKI_STOREE", this, 0));

        listContainer.addView(devCard, LayoutHelper.createLinear(LayoutHelper.MATCH_PARENT, LayoutHelper.WRAP_CONTENT, 0, 8, 0, 0));

        root.addView(listContainer, LayoutHelper.createLinear(LayoutHelper.MATCH_PARENT, LayoutHelper.WRAP_CONTENT));

        fragmentView = scrollView;
        return fragmentView;
    }

    private interface BoolCallback {
        void onChanged(boolean value);
    }

    private FrameLayout createIconBadge(Context context, int iconRes, int topColor, int bottomColor) {
        FrameLayout box = new FrameLayout(context);
        GradientDrawable bg = new GradientDrawable(
                GradientDrawable.Orientation.TL_BR,
                new int[]{topColor, bottomColor}
        );
        bg.setCornerRadius(dp(10));
        box.setBackground(bg);

        ImageView iv = new ImageView(context);
        Drawable d = context.getResources().getDrawable(iconRes);
        if (d != null) {
            d = d.mutate();
            d.setColorFilter(new PorterDuffColorFilter(0xFFFFFFFF, PorterDuff.Mode.SRC_IN));
            iv.setImageDrawable(d);
        }
        iv.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        box.addView(iv, LayoutHelper.createFrame(22, 22, Gravity.CENTER));
        return box;
    }

    private void addFeatureRow(Context context, LinearLayout parent, int iconRes, int topColor, int bottomColor,
                               String titleText, String descText, boolean initialValue, BoolCallback callback) {
        LinearLayout card = new LinearLayout(context);
        card.setOrientation(LinearLayout.HORIZONTAL);
        card.setGravity(Gravity.CENTER_VERTICAL);
        card.setPadding(dp(14), dp(13), dp(14), dp(13));

        GradientDrawable cardBg = new GradientDrawable();
        cardBg.setColor(0xFF141622);
        cardBg.setCornerRadius(dp(14));
        cardBg.setStroke(dp(1), 0xFF24273D);
        card.setBackground(cardBg);

        card.addView(createIconBadge(context, iconRes, topColor, bottomColor),
                LayoutHelper.createLinear(38, 38, Gravity.CENTER_VERTICAL, 0, 0, 14, 0));

        LinearLayout textCol = new LinearLayout(context);
        textCol.setOrientation(LinearLayout.VERTICAL);

        TextView titleView = new TextView(context);
        titleView.setText(titleText);
        titleView.setTextColor(0xFFFFFFFF);
        titleView.setTextSize(TypedValue.COMPLEX_UNIT_DIP, 14.5f);
        titleView.setTypeface(Typeface.DEFAULT_BOLD);
        textCol.addView(titleView, LayoutHelper.createLinear(LayoutHelper.MATCH_PARENT, LayoutHelper.WRAP_CONTENT));

        TextView descView = new TextView(context);
        descView.setText(descText);
        descView.setTextColor(0xFF9A9DB8);
        descView.setTextSize(TypedValue.COMPLEX_UNIT_DIP, 12);
        textCol.addView(descView, LayoutHelper.createLinear(LayoutHelper.MATCH_PARENT, LayoutHelper.WRAP_CONTENT, 0, 2, 0, 0));

        card.addView(textCol, LayoutHelper.createLinear(0, LayoutHelper.WRAP_CONTENT, 1f, 0, 0, 12, 0));

        Switch toggle = new Switch(context);
        toggle.setChecked(initialValue, false);
        toggle.setColors(Theme.key_switchTrack, Theme.key_switchTrackChecked, Theme.key_windowBackgroundWhite, Theme.key_windowBackgroundWhite);
        card.addView(toggle, LayoutHelper.createLinear(37, 20));

        card.setOnClickListener(v -> {
            boolean next = !toggle.isChecked();
            toggle.setChecked(next, true);
            callback.onChanged(next);
        });

        parent.addView(card, LayoutHelper.createLinear(LayoutHelper.MATCH_PARENT, LayoutHelper.WRAP_CONTENT, 0, 0, 0, 10));
    }

    /**
     * Smooth 60fps 3D-perspective rotating glowing crescent moon.
     */
    private static class NoxMoonView extends View {
        private final Paint glowPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        private final Paint moonPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        private final Paint rimPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        private final Paint starPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        private final Path moonPath = new Path();
        private final Camera camera = new Camera();
        private final Matrix matrix = new Matrix();

        private long lastFrameTime = 0;
        private float angleY = 0f;
        private float extraVelocity = 0f;

        private final float[][] stars = {
                {-0.68f, -0.52f, 2.8f, 0.0f},
                {0.66f, -0.45f, 3.4f, 1.3f},
                {0.58f, 0.48f, 2.5f, 2.5f},
                {-0.62f, 0.44f, 2.2f, 3.8f},
                {0.18f, -0.72f, 2.6f, 4.9f},
                {-0.22f, 0.68f, 2.4f, 0.7f}
        };

        public NoxMoonView(Context context) {
            super(context);
            rimPaint.setStyle(Paint.Style.STROKE);
            rimPaint.setStrokeWidth(dp(2));
            rimPaint.setColor(0xFFE5D4FF);
            starPaint.setStyle(Paint.Style.FILL);
        }

        @Override
        public boolean onTouchEvent(MotionEvent event) {
            if (event.getAction() == MotionEvent.ACTION_DOWN) {
                extraVelocity = 360f;
                return true;
            }
            return super.onTouchEvent(event);
        }

        @Override
        protected void onDraw(Canvas canvas) {
            super.onDraw(canvas);
            long now = SystemClock.uptimeMillis();
            if (lastFrameTime == 0) {
                lastFrameTime = now;
            }
            float dt = Math.min(0.05f, (now - lastFrameTime) / 1000f);
            lastFrameTime = now;

            float baseSpeed = 52f;
            angleY = (angleY + (baseSpeed + extraVelocity) * dt) % 360f;
            extraVelocity *= Math.pow(0.18f, dt);

            float cx = getWidth() / 2f;
            float cy = getHeight() / 2f;
            float r = Math.min(cx, cy) * 0.56f;

            glowPaint.setShader(new RadialGradient(
                    cx, cy, r * 1.65f,
                    new int[]{0x889B51E0, 0x334776E6, 0x00000000},
                    new float[]{0f, 0.52f, 1f},
                    Shader.TileMode.CLAMP
            ));
            canvas.drawCircle(cx, cy, r * 1.65f, glowPaint);

            float tSec = now / 1000f;
            for (float[] s : stars) {
                float pulse = 0.45f + 0.55f * (float) Math.sin(tSec * 2.4f + s[3]);
                starPaint.setColor(((int) (pulse * 255) << 24) | 0x00E0C8FF);
                float sx = cx + s[0] * r * 1.45f;
                float sy = cy + s[1] * r * 1.45f;
                float sr = dp(s[2]) * (0.75f + 0.35f * pulse);
                canvas.drawCircle(sx, sy, sr, starPaint);
            }

            moonPath.reset();
            Path outer = new Path();
            outer.addCircle(0, 0, r, Path.Direction.CW);
            Path inner = new Path();
            inner.addCircle(r * 0.42f, -r * 0.16f, r * 0.84f, Path.Direction.CW);
            moonPath.op(outer, inner, Path.Op.DIFFERENCE);

            float bobY = (float) Math.sin(tSec * 2.0f) * dp(4);
            camera.save();
            camera.rotateY(angleY);
            camera.rotateZ(-14f);
            camera.getMatrix(matrix);
            camera.restore();
            matrix.postTranslate(cx, cy + bobY);

            canvas.save();
            canvas.concat(matrix);

            moonPaint.setShader(new LinearGradient(
                    -r, -r, r, r,
                    new int[]{0xFFE6D6FF, 0xFF9B51E0, 0xFF4776E6, 0xFF2B1C5A},
                    new float[]{0f, 0.38f, 0.72f, 1f},
                    Shader.TileMode.CLAMP
            ));
            canvas.drawPath(moonPath, moonPaint);
            canvas.drawPath(moonPath, rimPaint);
            canvas.restore();

            postInvalidateOnAnimation();
        }
    }
}
