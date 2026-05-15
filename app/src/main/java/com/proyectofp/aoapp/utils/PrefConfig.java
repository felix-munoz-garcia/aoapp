package com.proyectofp.aoapp.utils;

import android.content.Context;
import android.content.SharedPreferences;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.lang.reflect.Type;
import java.util.List;

public class PrefConfig {
    private static final String PREF_NAME = "ao_prefs";
    private static final String KEY_HISTORY = "history";

    public static void writeListInPref(Context context, List<TaskModel> list) {
        SharedPreferences prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        SharedPreferences.Editor editor = prefs.edit();
        String json = new Gson().toJson(list);
        editor.putString(KEY_HISTORY, json);
        editor.apply();
    }

    public static List<TaskModel> readListFromPref(Context context) {
        SharedPreferences prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        String json = prefs.getString(KEY_HISTORY, null);
        if (json == null) return null;

        Type type = new TypeToken<List<TaskModel>>(){}.getType();
        return new Gson().fromJson(json, type);
    }
}
