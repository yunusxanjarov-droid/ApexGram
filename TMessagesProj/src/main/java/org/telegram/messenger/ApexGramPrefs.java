package org.telegram.messenger;

import android.content.Context;
import android.content.SharedPreferences;

public class ApexGramPrefs {

    private static final String PREF_NAME = "apexgram_prefs";
    private static final String KEY_GHOST_MODE = "ghost_mode";

    private static SharedPreferences prefs() {
        return ApplicationLoader.applicationContext.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
    }

    public static boolean isGhostMode() {
        return prefs().getBoolean(KEY_GHOST_MODE, false);
    }

    public static void setGhostMode(boolean enabled) {
        prefs().edit().putBoolean(KEY_GHOST_MODE, enabled).apply();
    }
}
