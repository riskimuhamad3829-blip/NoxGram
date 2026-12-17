package org.telegram.ui;

import android.view.View;

import org.telegram.messenger.LocaleController;
import org.telegram.messenger.MessagesController;
import org.telegram.messenger.NoxConfig;
import org.telegram.messenger.R;
import org.telegram.ui.Components.UItem;
import org.telegram.ui.Components.UniversalAdapter;
import org.telegram.ui.Components.UniversalFragment;

import java.util.ArrayList;

public class NoxSettingsActivity extends UniversalFragment {

    private static final int ID_OPEN_PREMIUM = 100;
    private static final int ID_STICKER_MAKER = 101;
    private static final int ID_CUSTOM_ACTION = 102;
    private static final int ID_CONTACT_DEV = 103;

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
    private static final int ID_MAGIC_TEXT = 12;
    private static final int ID_NO_QUOTE_FORWARD = 13;
    private static final int ID_STREAMER_MODE = 14;

    @Override
    protected CharSequence getTitle() {
        return "Nox Settings";
    }

    @Override
    protected void fillItems(ArrayList<UItem> items, UniversalAdapter adapter) {
        items.add(UItem.asHeader("NoxGram Premium"));
        items.add(UItem.asButton(ID_OPEN_PREMIUM, R.drawable.ic_nox_moon, "NoxGram Premium"));
        items.add(UItem.asCheck(ID_TURBO_DOWNLOAD, "Turbo Download Speed")
                .setChecked(NoxConfig.turboDownload()));
        items.add(UItem.asCheck(ID_NO_ADS, "Hilangkan Iklan Channel")
                .setChecked(NoxConfig.noAds()));
        items.add(UItem.asCheck(ID_UNLIMITED_ACCOUNTS, "5 Akun Sekaligus (Limit Premium)")
                .setChecked(NoxConfig.unlimitedAccounts()));
        items.add(UItem.asCheck(ID_UNLOCK_ICONS, "Buka Semua Ikon Aplikasi")
                .setChecked(NoxConfig.unlockAppIcons()));
        items.add(UItem.asShadow("Seluruh fitur Premium client-side aktif penuh tanpa batasan."));

        items.add(UItem.asHeader("Nox Tools & Fitur Spesial"));
        items.add(UItem.asButton(ID_STICKER_MAKER, R.drawable.settings_features, "Nox Sticker Maker (Gambar ke Paket Stiker)"));
        items.add(UItem.asCheck(ID_MAGIC_TEXT, "Nox Magic Text (.sc .bf .gl .rv .card)")
                .setChecked(NoxConfig.magicText()));
        items.add(UItem.asButton(ID_CUSTOM_ACTION, R.drawable.settings_chat, "Status Aksi Chat", NoxConfig.getCustomActionLabel()));
        items.add(UItem.asCheck(ID_NO_QUOTE_FORWARD, "No-Quote Forward Otomatis")
                .setChecked(NoxConfig.noQuoteForward()));
        items.add(UItem.asShadow("Gunakan awalan .sc (Small Caps), .bf (Bold Serif), .gl (Glitch), .rv (Terbalik), atau .card (Bingkai) di chat. Terlihat di semua perangkat lawan bicara."));

        items.add(UItem.asHeader("Privasi & Stealth"));
        items.add(UItem.asCheck(ID_GHOST_MODE, "Ghost Mode & Story Stealth")
                .setChecked(NoxConfig.ghostMode()));
        items.add(UItem.asCheck(ID_STREAMER_MODE, "Streamer Mode (Sembunyikan Info Sensitif)")
                .setChecked(NoxConfig.streamerMode()));
        items.add(UItem.asCheck(ID_HIDE_PHONE, "Sembunyikan Nomor HP Sendiri")
                .setChecked(NoxConfig.hidePhoneNumber()));
        items.add(UItem.asShadow("Sembunyikan status Online, centang dua, mengetik, dan lihat Story tanpa batas cooldown."));

        items.add(UItem.asHeader("Anti-Scam & Proteksi"));
        items.add(UItem.asCheck(ID_ANTI_DELETE, "Anti-Delete Messages (Anti-Hapus)")
                .setChecked(NoxConfig.antiDelete()));
        items.add(UItem.asCheck(ID_ALLOW_SCREENSHOTS, "Allow Screenshots (Bypass FLAG_SECURE)")
                .setChecked(NoxConfig.allowScreenshots()));
        items.add(UItem.asCheck(ID_FORCE_COPY, "Forced Copy (Salin Chat Terkunci)")
                .setChecked(NoxConfig.forceCopy()));
        items.add(UItem.asCheck(ID_CONFIRM_CALL, "Konfirmasi Sebelum Menelepon")
                .setChecked(NoxConfig.confirmBeforeCall()));
        items.add(UItem.asShadow("Tahan penghapusan pesan lawan chat, izinkan screenshot bukti scam, dan cegah panggilan tidak sengaja."));

        items.add(UItem.asHeader("Tampilan & Developer"));
        items.add(UItem.asCheck(ID_SHOW_SECONDS, "Timestamp Akurat Sampai Detik (HH:mm:ss)")
                .setChecked(NoxConfig.showSeconds()));
        items.add(UItem.asButton(ID_CONTACT_DEV, R.drawable.settings_account, "Hubungi Developer", "@RISKI_STOREE"));
        items.add(UItem.asShadow("NoxGram v3.0 — Dikembangkan oleh Riski (@RISKI_STOREE). Open-Source GPLv3."));
    }

    @Override
    protected void onClick(UItem item, View view, int position, float x, float y) {
        switch (item.id) {
            case ID_OPEN_PREMIUM:
                presentFragment(new NoxPremiumActivity());
                return;
            case ID_STICKER_MAKER:
                presentFragment(new NoxStickerMakerActivity());
                return;
            case ID_CUSTOM_ACTION:
                int nextAction = (NoxConfig.customActionType() + 1) % 4;
                NoxConfig.setCustomActionType(nextAction);
                break;
            case ID_CONTACT_DEV:
                MessagesController.getInstance(currentAccount).openByUserName("RISKI_STOREE", this, 0);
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
            case ID_MAGIC_TEXT:
                NoxConfig.setMagicText(!NoxConfig.magicText());
                break;
            case ID_NO_QUOTE_FORWARD:
                NoxConfig.setNoQuoteForward(!NoxConfig.noQuoteForward());
                break;
            case ID_STREAMER_MODE:
                NoxConfig.setStreamerMode(!NoxConfig.streamerMode());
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
