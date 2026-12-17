package org.telegram.messenger;

import android.content.Context;
import android.content.SharedPreferences;

public final class NoxConfig {
    private static final String PREFS_NAME = "noxgram_config";
    private static volatile boolean loaded = false;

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
        loaded = true;
    }

    private static void save(String key, boolean value) {
        SharedPreferences prefs = getPrefs();
        if (prefs != null) {
            prefs.edit().putBoolean(key, value).apply();
        }
    }

    public static boolean allowScreenshots() { ensureLoaded(); return allowScreenshots; }
    public static void setAllowScreenshots(boolean v) { ensureLoaded(); allowScreenshots = v; save("allowScreenshots", v); }

    public static boolean forceCopy() { ensureLoaded(); return forceCopy; }
    public static void setForceCopy(boolean v) { ensureLoaded(); forceCopy = v; save("forceCopy", v); }

    public static boolean ghostMode() { ensureLoaded(); return ghostMode; }
    public static void setGhostMode(boolean v) { ensureLoaded(); ghostMode = v; save("ghostMode", v); }

    public static boolean confirmBeforeCall() { ensureLoaded(); return confirmBeforeCall; }
    public static void setConfirmBeforeCall(boolean v) { ensureLoaded(); confirmBeforeCall = v; save("confirmBeforeCall", v); }

    public static boolean antiDelete() { ensureLoaded(); return antiDelete; }
    public static void setAntiDelete(boolean v) { ensureLoaded(); antiDelete = v; save("antiDelete", v); }

    public static boolean noAds() { ensureLoaded(); return noAds; }
    public static void setNoAds(boolean v) { ensureLoaded(); noAds = v; save("noAds", v); }

    public static boolean turboDownload() { ensureLoaded(); return turboDownload; }
    public static void setTurboDownload(boolean v) { ensureLoaded(); turboDownload = v; save("turboDownload", v); }

    public static boolean unlimitedAccounts() { ensureLoaded(); return unlimitedAccounts; }
    public static void setUnlimitedAccounts(boolean v) { ensureLoaded(); unlimitedAccounts = v; save("unlimitedAccounts", v); }

    public static boolean showSeconds() { ensureLoaded(); return showSeconds; }
    public static void setShowSeconds(boolean v) { ensureLoaded(); showSeconds = v; save("showSeconds", v); }

    public static boolean hidePhoneNumber() { ensureLoaded(); return hidePhoneNumber; }
    public static void setHidePhoneNumber(boolean v) { ensureLoaded(); hidePhoneNumber = v; save("hidePhoneNumber", v); }

    public static boolean unlockAppIcons() { ensureLoaded(); return unlockAppIcons; }
    public static void setUnlockAppIcons(boolean v) { ensureLoaded(); unlockAppIcons = v; save("unlockAppIcons", v); }
}
