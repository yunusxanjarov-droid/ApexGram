package org.telegram.messenger;

import android.content.Context;
import android.content.SharedPreferences;

public class ApexGramPrefs {

    private static final String PREF_NAME = "apexgram_prefs";
    private static final String KEY_GHOST_MODE = "ghost_mode";
    private static final String KEY_EDIT_HISTORY = "edit_history_enabled";
    private static final String KEY_VISUAL_PREMIUM = "visual_premium_enabled";

    private static SharedPreferences prefs() {
        return ApplicationLoader.applicationContext.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
    }

    public static boolean isGhostMode() {
        return prefs().getBoolean(KEY_GHOST_MODE, false);
    }

    public static void setGhostMode(boolean enabled) {
        prefs().edit().putBoolean(KEY_GHOST_MODE, enabled).apply();
    }

    public static boolean isEditHistoryEnabled() {
        return prefs().getBoolean(KEY_EDIT_HISTORY, false);
    }

    public static void setEditHistoryEnabled(boolean enabled) {
        prefs().edit().putBoolean(KEY_EDIT_HISTORY, enabled).apply();
    }

    public static boolean isVisualPremiumEnabled() {
        return prefs().getBoolean(KEY_VISUAL_PREMIUM, false);
    }

    public static void setVisualPremiumEnabled(boolean enabled) {
        prefs().edit().putBoolean(KEY_VISUAL_PREMIUM, enabled).apply();
    }

    public static boolean isVisualPremium() {
        return isVisualPremiumEnabled();
    }
}
