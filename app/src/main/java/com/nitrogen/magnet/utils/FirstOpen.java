package com.nitrogen.magnet.utils;

import android.content.Context;
import android.content.SharedPreferences;

public class FirstOpen {
    boolean isOpen = false;
    SharedPreferences preferences;

    public FirstOpen(Context context) {
        preferences = context.getSharedPreferences("first-open" , Context.MODE_PRIVATE);
    }

    public void setOpen(boolean open) {
        preferences.edit().putBoolean("is-open" , open).apply();
    }

    public boolean isOpen() {
        return preferences.getBoolean("is-open" , false);
    }
}
