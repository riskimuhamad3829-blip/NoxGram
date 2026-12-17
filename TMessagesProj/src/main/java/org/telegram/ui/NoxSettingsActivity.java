package org.telegram.ui;

import android.view.View;

import org.telegram.messenger.LocaleController;
import org.telegram.messenger.NoxConfig;
import org.telegram.ui.Components.UItem;
import org.telegram.ui.Components.UniversalAdapter;
import org.telegram.ui.Components.UniversalFragment;

import java.util.ArrayList;

public class NoxSettingsActivity extends UniversalFragment {

    private static final int ID_OPEN_PREMIUM = 100;
    private static final int ID_GHOST_MODE = 1;
    private static final int ID_ALLOW_SCREENSHOTS = 2;
    private static final int ID_FORCE_COPY = 3;
    private static final int ID_CONFIRM_CALL = 4;
    private static final int ID_ANTI_DELETE = 5;
    private static final int ID_NO_ADS = 6;
    private static final int ID_TURBO_DOWNLOAD = 7;
    private static final int ID_UNLIMITED_ACCOUNTS = 8;
    private static final int ID_SHOW_SECONDS = 9;
    private static final int ID_HIDE_PHONE = 10;
    private static final int ID_UNLOCK_ICONS = 11;

    @Override
    protected CharSequence getTitle() {
        return "Nox Settings";
    }

    @Override
    protected void fillItems(ArrayList<UItem> items, UniversalAdapter adapter) {
        items.add(UItem.asHeader("NoxGram Premium"));
        items.add(UItem.asButton(ID_OPEN_PREMIUM, "🌙 Buka NoxGram Premium (Bulan Sabit)"));
        items.add(UItem.asCheck(ID_TURBO_DOWNLOAD, "Turbo Download Speed")
                .setChecked(NoxConfig.turboDownload()));
        items.add(UItem.asCheck(ID_NO_ADS, "Hilangkan Iklan / Sponsor Channel")
                .setChecked(NoxConfig.noAds()));
        items.add(UItem.asCheck(ID_UNLIMITED_ACCOUNTS, "5 Akun Sekaligus (Limit Premium)")
                .setChecked(NoxConfig.unlimitedAccounts()));
        items.add(UItem.asCheck(ID_UNLOCK_ICONS, "Buka Semua Ikon Aplikasi Premium")
                .setChecked(NoxConfig.unlockAppIcons()));
        items.add(UItem.asShadow("Fitur ala Telegram Premium yang berjalan 100% di sisi client."));

        items.add(UItem.asHeader("Privasi & Stealth"));
        items.add(UItem.asCheck(ID_GHOST_MODE, "Ghost Mode & Story Stealth")
                .setChecked(NoxConfig.ghostMode()));
        items.add(UItem.asCheck(ID_HIDE_PHONE, "Sembunyikan Nomor HP Sendiri")
                .setChecked(NoxConfig.hidePhoneNumber()));
        items.add(UItem.asShadow("Sembunyikan status Online, centang dua (dibaca), sedang mengetik, dan lihat Story tanpa batas cooldown."));

        items.add(UItem.asHeader("Anti-Scam & Proteksi"));
        items.add(UItem.asCheck(ID_ANTI_DELETE, "Anti-Delete Messages (Anti-Hapus)")
                .setChecked(NoxConfig.antiDelete()));
        items.add(UItem.asCheck(ID_ALLOW_SCREENSHOTS, "Allow Screenshots (Bypass FLAG_SECURE)")
                .setChecked(NoxConfig.allowScreenshots()));
        items.add(UItem.asCheck(ID_FORCE_COPY, "Forced Copy (Salin Chat Terkunci)")
                .setChecked(NoxConfig.forceCopy()));
        items.add(UItem.asCheck(ID_CONFIRM_CALL, "Konfirmasi Sebelum Menelepon")
                .setChecked(NoxConfig.confirmBeforeCall()));
        items.add(UItem.asShadow("Simpan pesan yang dihapus lawan chat/scammer, izinkan screenshot & salin chat terkunci, dan cegah telepon kepencet."));

        items.add(UItem.asHeader("Tampilan & Pro UI"));
        items.add(UItem.asCheck(ID_SHOW_SECONDS, "Timestamp Akurat Sampai Detik (HH:mm:ss)")
                .setChecked(NoxConfig.showSeconds()));
        items.add(UItem.asShadow("NoxGram v2.1 — Custom Open-Source Telegram Client (GPLv3)."));
    }

    @Override
    protected void onClick(UItem item, View view, int position, float x, float y) {
        switch (item.id) {
            case ID_OPEN_PREMIUM:
                presentFragment(new NoxPremiumActivity());
                return;
            case ID_GHOST_MODE:
                NoxConfig.setGhostMode(!NoxConfig.ghostMode());
                break;
            case ID_ALLOW_SCREENSHOTS:
                NoxConfig.setAllowScreenshots(!NoxConfig.allowScreenshots());
                break;
            case ID_FORCE_COPY:
                NoxConfig.setForceCopy(!NoxConfig.forceCopy());
                break;
            case ID_CONFIRM_CALL:
                NoxConfig.setConfirmBeforeCall(!NoxConfig.confirmBeforeCall());
                break;
            case ID_ANTI_DELETE:
                NoxConfig.setAntiDelete(!NoxConfig.antiDelete());
                break;
            case ID_NO_ADS:
                NoxConfig.setNoAds(!NoxConfig.noAds());
                break;
            case ID_TURBO_DOWNLOAD:
                NoxConfig.setTurboDownload(!NoxConfig.turboDownload());
                break;
            case ID_UNLIMITED_ACCOUNTS:
                NoxConfig.setUnlimitedAccounts(!NoxConfig.unlimitedAccounts());
                break;
            case ID_SHOW_SECONDS:
                NoxConfig.setShowSeconds(!NoxConfig.showSeconds());
                LocaleController.getInstance().recreateFormatters();
                break;
            case ID_HIDE_PHONE:
                NoxConfig.setHidePhoneNumber(!NoxConfig.hidePhoneNumber());
                break;
            case ID_UNLOCK_ICONS:
                NoxConfig.setUnlockAppIcons(!NoxConfig.unlockAppIcons());
                break;
            default:
                return;
        }
        if (listView != null && listView.adapter != null) {
            listView.adapter.update(true);
        }
    }

    @Override
    protected boolean onLongClick(UItem item, View view, int position, float x, float y) {
        return false;
    }
}
