package ml.univ.moviefinder;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import ml.univ.moviefinder.data.FavoritesStore;
import ml.univ.moviefinder.databinding.ActivityDetailBinding;

public class DetailActivity extends AppCompatActivity {

    public static final String EXTRA_IMDB_ID = "extra_imdb_id";
    public static final String EXTRA_TITLE = "extra_title";
    public static final String EXTRA_YEAR = "extra_year";

    private ActivityDetailBinding binding;
    private FavoritesStore store;
    private String imdbId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        binding = ActivityDetailBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        ViewCompat.setOnApplyWindowInsetsListener(binding.main, (v, insets) -> {
            Insets bars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(bars.left, bars.top, bars.right, bars.bottom);
            return insets;
        });

        store = new FavoritesStore(this);
        imdbId = getIntent().getStringExtra(EXTRA_IMDB_ID);
        binding.tvDetailTitle.setText(getIntent().getStringExtra(EXTRA_TITLE));
        binding.tvDetailYear.setText(getIntent().getStringExtra(EXTRA_YEAR));

        updateFavoriteButton();
        binding.btnFavorite.setOnClickListener(v -> {
            if (imdbId != null) {
                store.toggle(imdbId);
                updateFavoriteButton();
            }
        });
    }

    private void updateFavoriteButton() {
        boolean isFav = imdbId != null && store.isFavorite(imdbId);
        binding.btnFavorite.setText(isFav ? "Retirer des favoris" : "Ajouter aux favoris");
    }
}