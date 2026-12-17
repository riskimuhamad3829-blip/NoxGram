package org.telegram.messenger;

import android.content.Context;
import android.content.SharedPreferences;

public final class NoxConfig {
    private static final String PREFS_NAME = "noxgram_config";
    private static volatile boolean loaded = false;

    public static final int ACTION_NORMAL = 0;
    public static final int ACTION_PLAYING_GAME = 1;
    public static final int ACTION_CHOOSING_STICKER = 2;
    public static final int ACTION_UPLOAD_DOCUMENT = 3;

    private static boolean allowScreenshots = true;
    private static boolean forceCopy = true;
    private static boolean ghostMode = false;
    private static boolean confirmBeforeCall = true;
    private static boolean antiDelete = true;
    private static boolean noAds = true;
    private static boolean turboDownload = true;
    private static boolean unlimitedAccounts = true;
    private static boolean showSeconds = true;
    private static boolean hidePhoneNumber = true;
    private static boolean unlockAppIcons = true;
    private static boolean magicText = true;
    private static boolean noQuoteForward = false;
    private static boolean streamerMode = false;
    private static int customActionType = ACTION_NORMAL;

    private NoxConfig() {
    }

    private static SharedPreferences getPrefs() {
        if (ApplicationLoader.applicationContext == null) {
            return null;
        }
        return ApplicationLoader.applicationContext.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
    }

    private static void ensureLoaded() {
        if (loaded) {
            return;
        }
        SharedPreferences prefs = getPrefs();
        if (prefs == null) {
            return;
        }
        allowScreenshots = prefs.getBoolean("allowScreenshots", true);
        forceCopy = prefs.getBoolean("forceCopy", true);
        ghostMode = prefs.getBoolean("ghostMode", false);
        confirmBeforeCall = prefs.getBoolean("confirmBeforeCall", true);
        antiDelete = prefs.getBoolean("antiDelete", true);
        noAds = prefs.getBoolean("noAds", true);
        turboDownload = prefs.getBoolean("turboDownload", true);
        unlimitedAccounts = prefs.getBoolean("unlimitedAccounts", true);
        showSeconds = prefs.getBoolean("showSeconds", true);
        hidePhoneNumber = prefs.getBoolean("hidePhoneNumber", true);
        unlockAppIcons = prefs.getBoolean("unlockAppIcons", true);
        magicText = prefs.getBoolean("magicText", true);
        noQuoteForward = prefs.getBoolean("noQuoteForward", false);
        streamerMode = prefs.getBoolean("streamerMode", false);
        customActionType = prefs.getInt("customActionType", ACTION_NORMAL);
        loaded = true;
    }

    private static void saveBool(String key, boolean value) {
        SharedPreferences prefs = getPrefs();
        if (prefs != null) {
            prefs.edit().putBoolean(key, value).apply();
        }
    }

    private static void saveInt(String key, int value) {
        SharedPreferences prefs = getPrefs();
        if (prefs != null) {
            prefs.edit().putInt(key, value).apply();
        }
    }

    public static boolean allowScreenshots() { ensureLoaded(); return allowScreenshots; }
    public static void setAllowScreenshots(boolean v) { ensureLoaded(); allowScreenshots = v; saveBool("allowScreenshots", v); }

    public static boolean forceCopy() { ensureLoaded(); return forceCopy; }
    public static void setForceCopy(boolean v) { ensureLoaded(); forceCopy = v; saveBool("forceCopy", v); }

    public static boolean ghostMode() { ensureLoaded(); return ghostMode; }
    public static void setGhostMode(boolean v) { ensureLoaded(); ghostMode = v; saveBool("ghostMode", v); }

    public static boolean confirmBeforeCall() { ensureLoaded(); return confirmBeforeCall; }
    public static void setConfirmBeforeCall(boolean v) { ensureLoaded(); confirmBeforeCall = v; saveBool("confirmBeforeCall", v); }

    public static boolean antiDelete() { ensureLoaded(); return antiDelete; }
    public static void setAntiDelete(boolean v) { ensureLoaded(); antiDelete = v; saveBool("antiDelete", v); }

    public static boolean noAds() { ensureLoaded(); return noAds; }
    public static void setNoAds(boolean v) { ensureLoaded(); noAds = v; saveBool("noAds", v); }

    public static boolean turboDownload() { ensureLoaded(); return turboDownload; }
    public static void setTurboDownload(boolean v) { ensureLoaded(); turboDownload = v; saveBool("turboDownload", v); }

    public static boolean unlimitedAccounts() { ensureLoaded(); return unlimitedAccounts; }
    public static void setUnlimitedAccounts(boolean v) { ensureLoaded(); unlimitedAccounts = v; saveBool("unlimitedAccounts", v); }

    public static boolean showSeconds() { ensureLoaded(); return showSeconds; }
    public static void setShowSeconds(boolean v) { ensureLoaded(); showSeconds = v; saveBool("showSeconds", v); }

    public static boolean hidePhoneNumber() { ensureLoaded(); return hidePhoneNumber || streamerMode; }
    public static void setHidePhoneNumber(boolean v) { ensureLoaded(); hidePhoneNumber = v; saveBool("hidePhoneNumber", v); }

    public static boolean unlockAppIcons() { ensureLoaded(); return unlockAppIcons; }
    public static void setUnlockAppIcons(boolean v) { ensureLoaded(); unlockAppIcons = v; saveBool("unlockAppIcons", v); }

    public static boolean magicText() { ensureLoaded(); return magicText; }
    public static void setMagicText(boolean v) { ensureLoaded(); magicText = v; saveBool("magicText", v); }

    public static boolean noQuoteForward() { ensureLoaded(); return noQuoteForward; }
    public static void setNoQuoteForward(boolean v) { ensureLoaded(); noQuoteForward = v; saveBool("noQuoteForward", v); }

    public static boolean streamerMode() { ensureLoaded(); return streamerMode; }
    public static void setStreamerMode(boolean v) { ensureLoaded(); streamerMode = v; saveBool("streamerMode", v); }

    public static int customActionType() { ensureLoaded(); return customActionType; }
    public static void setCustomActionType(int v) { ensureLoaded(); customActionType = v; saveInt("customActionType", v); }

    public static String getCustomActionLabel() {
        switch (customActionType()) {
            case ACTION_PLAYING_GAME:
                return "Bermain Game";
            case ACTION_CHOOSING_STICKER:
                return "Memilih Stiker";
            case ACTION_UPLOAD_DOCUMENT:
                return "Mengirim Dokumen";
            default:
                return "Normal (Mengetik)";
        }
    }
}
