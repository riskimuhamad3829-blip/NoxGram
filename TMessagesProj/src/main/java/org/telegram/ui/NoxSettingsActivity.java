package org.telegram.ui;

import android.view.View;

import org.telegram.messenger.NoxConfig;
import org.telegram.ui.Components.UItem;
import org.telegram.ui.Components.UniversalAdapter;
import org.telegram.ui.Components.UniversalFragment;

import java.util.ArrayList;

public class NoxSettingsActivity extends UniversalFragment {

    private static final int ID_GHOST_MODE = 1;
    private static final int ID_ALLOW_SCREENSHOTS = 2;
    private static final int ID_FORCE_COPY = 3;
    private static final int ID_CONFIRM_CALL = 4;

    @Override
    protected CharSequence getTitle() {
        return "Nox Settings";
    }

    @Override
    protected void fillItems(ArrayList<UItem> items, UniversalAdapter adapter) {
        items.add(UItem.asHeader("Privasi & Stealth"));
        items.add(UItem.asCheck(ID_GHOST_MODE, "Ghost Mode (Stealth)")
                .setChecked(NoxConfig.ghostMode()));
        items.add(UItem.asShadow("Sembunyikan status Online, centang dua (dibaca), sedang mengetik, dan lihat Story di chat lawan bicara."));

        items.add(UItem.asHeader("Anti-Scam & Proteksi"));
        items.add(UItem.asCheck(ID_ALLOW_SCREENSHOTS, "Allow Screenshots (Bypass FLAG_SECURE)")
                .setChecked(NoxConfig.allowScreenshots()));
        items.add(UItem.asCheck(ID_FORCE_COPY, "Forced Copy (Salin Chat Terkunci)")
                .setChecked(NoxConfig.forceCopy()));
        items.add(UItem.asCheck(ID_CONFIRM_CALL, "Konfirmasi Sebelum Menelepon")
                .setChecked(NoxConfig.confirmBeforeCall()));
        items.add(UItem.asShadow("Izinkan screenshot & salin teks di chat/grup/channel yang mengaktifkan Protect Content (berguna untuk bukti penipuan/scam), serta cegah telepon kepencet."));

        items.add(UItem.asHeader("Tentang"));
        items.add(UItem.asShadow("NoxGram — Custom Open-Source Telegram Client (GPLv3)."));
    }

    @Override
    protected void onClick(UItem item, View view, int position, float x, float y) {
        switch (item.id) {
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
