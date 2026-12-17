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
        loaded = true;
    }

    public static boolean allowScreenshots() {
        ensureLoaded();
        return allowScreenshots;
    }

    public static void setAllowScreenshots(boolean value) {
        ensureLoaded();
        allowScreenshots = value;
        SharedPreferences prefs = getPrefs();
        if (prefs != null) {
            prefs.edit().putBoolean("allowScreenshots", value).apply();
        }
    }

    public static boolean forceCopy() {
        ensureLoaded();
        return forceCopy;
    }

    public static void setForceCopy(boolean value) {
        ensureLoaded();
        forceCopy = value;
        SharedPreferences prefs = getPrefs();
        if (prefs != null) {
            prefs.edit().putBoolean("forceCopy", value).apply();
        }
    }

    public static boolean ghostMode() {
        ensureLoaded();
        return ghostMode;
    }

    public static void setGhostMode(boolean value) {
        ensureLoaded();
        ghostMode = value;
        SharedPreferences prefs = getPrefs();
        if (prefs != null) {
            prefs.edit().putBoolean("ghostMode", value).apply();
        }
    }

    public static boolean confirmBeforeCall() {
        ensureLoaded();
        return confirmBeforeCall;
    }

    public static void setConfirmBeforeCall(boolean value) {
        ensureLoaded();
        confirmBeforeCall = value;
        SharedPreferences prefs = getPrefs();
        if (prefs != null) {
            prefs.edit().putBoolean("confirmBeforeCall", value).apply();
        }
    }
}
