package ml.univ.moviefinder;

import android.os.Bundle;
import android.util.Log;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.GridLayoutManager;

import java.util.ArrayList;
import java.util.List;

import ml.univ.moviefinder.adapter.MovieAdapter;
import ml.univ.moviefinder.databinding.ActivityMainBinding;
import ml.univ.moviefinder.model.FakeData;
import ml.univ.moviefinder.model.Movie;

public class MainActivity extends AppCompatActivity {

    private static final String TAG = "MovieFinder";
    private ActivityMainBinding binding;
    private MovieAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        ViewCompat.setOnApplyWindowInsetsListener(binding.main, (v, insets) -> {
            Insets bars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(bars.left, bars.top, bars.right, bars.bottom);
            return insets;
        });

        adapter = new MovieAdapter(movie ->
                Toast.makeText(this, movie.getTitle(), Toast.LENGTH_SHORT).show());

        binding.rvMovies.setLayoutManager(
                new GridLayoutManager(this, getResources().getInteger(R.integer.span_count)));
        binding.rvMovies.setAdapter(adapter);
        adapter.setMovies(FakeData.movies());

        binding.btnSearch.setOnClickListener(v -> onSearchClicked());
    }
    @Override
    protected void onStart() {
        super.onStart();
        Log.d(TAG, "onStart");
    }

    @Override
    protected void onResume() {
        super.onResume();
        Log.d(TAG, "onResume");
    }

    @Override
    protected void onPause() {
        super.onPause();
        Log.d(TAG, "onPause");
    }

    @Override
    protected void onStop() {
        super.onStop();
        Log.d(TAG, "onStop");
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        Log.d(TAG, "onDestroy");
    }

    private void onSearchClicked() {
        String query = binding.etQuery.getText().toString().trim();
        Log.d(TAG, "Recherche : " + query);

        List<Movie> result = new ArrayList<>();
        for (Movie m : FakeData.movies()) {
            if (m.getTitle().toLowerCase().contains(query.toLowerCase())) {
                result.add(m);
            }
        }

        adapter.setMovies(result);
        binding.tvMessage.setText(result.isEmpty()
                ? getString(R.string.msg_no_result)
                : getString(R.string.msg_welcome));
    }
}