package com.example.project183.Helper;

import android.content.Context;
import android.content.SharedPreferences;

import com.example.project183.Domain.Foods;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

public class FavoriteManager {
    private static final String PREF_NAME = "favorite_prefs";
    private static final String FAVORITE_KEY = "favorite_list";
    private SharedPreferences sharedPreferences;
    private Gson gson;

    public FavoriteManager(Context context) {
        sharedPreferences = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        gson = new Gson();
    }

    public List<Foods> getFavoriteList() {
        String json = sharedPreferences.getString(FAVORITE_KEY, "");
        if (json.isEmpty()) return new ArrayList<>();
        Type type = new TypeToken<List<Foods>>() {}.getType();
        return gson.fromJson(json, type);
    }

    public void saveFavoriteList(List<Foods> list) {
        String json = gson.toJson(list);
        sharedPreferences.edit().putString(FAVORITE_KEY, json).apply();
    }

    public void addFavorite(Foods item) {
        List<Foods> list = getFavoriteList();
        list.add(item);
        saveFavoriteList(list);
    }

    public void removeFavorite(Foods item) {
        List<Foods> list = getFavoriteList();
        list.removeIf(f -> f.getTitle().equals(item.getTitle()));
        saveFavoriteList(list);
    }

    public boolean isFavorite(Foods item) {
        List<Foods> list = getFavoriteList();
        for (Foods f : list) {
            if (f.getTitle().equals(item.getTitle())) return true;
        }
        return false;
    }
}
