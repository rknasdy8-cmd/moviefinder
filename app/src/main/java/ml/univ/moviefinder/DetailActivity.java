package ml.univ.moviefinder;

import android.os.Bundle;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.bumptech.glide.Glide;

import ml.univ.moviefinder.data.AppDatabase;
import ml.univ.moviefinder.data.FavoriteDao;
import ml.univ.moviefinder.data.MovieRepository;
import ml.univ.moviefinder.databinding.ActivityDetailBinding;
import ml.univ.moviefinder.model.Movie;

public class DetailActivity extends AppCompatActivity {

    public static final String EXTRA_IMDB_ID = "extra_imdb_id";

    private ActivityDetailBinding binding;
    private FavoriteDao dao;
    private MovieRepository repository;
    private String imdbId;
    private Movie currentMovie;
    private boolean isFavorite = false;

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

        dao = AppDatabase.get(this).favoriteDao();
        repository = new MovieRepository();
        imdbId = getIntent().getStringExtra(EXTRA_IMDB_ID);

        updateFavoriteButton();

        if (imdbId != null && !imdbId.isEmpty()) {
            dao.countById(imdbId).observe(this, count -> {
                isFavorite = count != null && count > 0;
                updateFavoriteButton();
            });
            loadDetail(imdbId);
        }

        binding.btnFavorite.setOnClickListener(v -> {
            if (currentMovie == null || currentMovie.getImdbId().isEmpty()) {
                return;
            }
            if (isFavorite) {
                AppDatabase.IO.execute(() -> dao.delete(currentMovie));
            } else {
                AppDatabase.IO.execute(() -> dao.insert(currentMovie));
            }
        });
    }

    private void loadDetail(String id) {
        repository.detail(id, new MovieRepository.ResultCallback<Movie>() {
            @Override
            public void onSuccess(Movie m) {
                currentMovie = m;
                binding.tvDetailTitle.setText(cleanField(m.getTitle()));
                binding.tvDetailYear.setText(cleanField(m.getYear()));
                binding.tvGenre.setText("Genre : " + cleanField(m.genre));
                binding.tvDirector.setText("Réalisateur : " + cleanField(m.director));
                binding.tvRuntime.setText("Durée : " + cleanField(m.runtime));
                binding.tvRating.setText("Note IMDb : " + cleanField(m.imdbRating));
                binding.tvPlot.setText(cleanField(m.plot));

                String poster = m.getPoster();
                if (poster == null || poster.equals("N/A")) {
                    binding.ivDetailPoster.setImageResource(R.drawable.ic_movie_placeholder);
                } else {
                    Glide.with(binding.ivDetailPoster)
                            .load(poster)
                            .placeholder(R.drawable.ic_movie_placeholder)
                            .error(R.drawable.ic_movie_placeholder)
                            .into(binding.ivDetailPoster);
                }
            }

            @Override
            public void onError(String message) {
                Toast.makeText(DetailActivity.this, message, Toast.LENGTH_SHORT).show();
            }
        });
    }

    private String cleanField(String value) {
        if (value == null) return "Non renseigné";
        String trimmed = value.trim();
        return (trimmed.isEmpty() || trimmed.equalsIgnoreCase("N/A")) ? "Non renseigné" : trimmed;
    }

    private void updateFavoriteButton() {
        binding.btnFavorite.setText(isFavorite ? "Retirer des favoris" : "Ajouter aux favoris");
    }
}