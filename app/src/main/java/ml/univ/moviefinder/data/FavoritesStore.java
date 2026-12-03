package ml.univ.moviefinder.data;

import android.content.Context;
import android.content.SharedPreferences;

import java.util.HashSet;
import java.util.Set;

public class FavoritesStore {
    private static final String PREFS = "moviefinder_favorites";
    private static final String KEY_IDS = "favorite_ids";
    private final SharedPreferences prefs;

    public FavoritesStore(Context context) {
        prefs = context.getApplicationContext().getSharedPreferences(PREFS, Context.MODE_PRIVATE);
    }

    public Set<String> getIds() {
        return new HashSet<>(prefs.getStringSet(KEY_IDS, new HashSet<>()));
    }

    public boolean isFavorite(String imdbId) {
        return getIds().contains(imdbId);
    }

    public void toggle(String imdbId) {
        Set<String> ids = getIds();
        if (!ids.remove(imdbId)) {
            ids.add(imdbId);
        }
        prefs.edit().putStringSet(KEY_IDS, ids).apply();
    }
}