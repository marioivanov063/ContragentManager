package org.bklvsc.myapplication;

import static android.view.View.INVISIBLE;
import static android.view.View.VISIBLE;

import android.content.Intent;
import android.os.Bundle;
import android.widget.SearchView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.ViewModelProvider;

import org.bklvsc.myapplication.auth.LoginActivity;
import org.bklvsc.myapplication.data.UserManager;
import org.bklvsc.myapplication.databinding.ActivityMainBinding;
import org.bklvsc.myapplication.update_contragent.DetailsContragentActivity;

public class MainActivity extends AppCompatActivity {
    private ActivityMainBinding binding;
    private GetContragentsAdapter adapter;
    private ContragentViewModel contragentViewModel;
    private boolean isSearchViewInitialized;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        //binding.searchView.clearFocus();
        binding.progressBar.setVisibility(VISIBLE);

        binding.searchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String query) {
                return false; // true if you handle it, false to let the default behavior happen
            }

            @Override
            public boolean onQueryTextChange(String newText) {
                if(!isSearchViewInitialized) return isSearchViewInitialized = true;
                contragentViewModel.doFiltering(newText);
                return true;
            }
        });

        adapter = new GetContragentsAdapter((contragentInfo) -> {
            Intent intent = new Intent(MainActivity.this, DetailsContragentActivity.class);
            intent.putExtra("contragent-info", contragentInfo);
            startActivity(intent);
        });

        /* RecyclerView now knows how to get the item count and views.
         * It starts asking the adapter create the ViewHolders and bind data to it*/
        binding.contragentList.setAdapter(adapter);

        contragentViewModel = new ViewModelProvider(this).get(ContragentViewModel.class);
        contragentViewModel.getFilteredContragents().observe(this, adapter::setContragents);
        contragentViewModel.getErrorFetchingContragents().observe(this, (s) -> {
            Toast.makeText(this, s, Toast.LENGTH_SHORT).show();
            binding.favorites.setColorFilter(ContextCompat.getColor(this, R.color.red));
        });
        contragentViewModel.getToggle().observe(this, (v) -> {
            if(v) binding.favorites.setColorFilter(ContextCompat.getColor(this, R.color.red));
            else binding.favorites.setColorFilter(ContextCompat.getColor(this, R.color.black));
        });
        contragentViewModel.getUsername().observe(this, binding.username::setText);

        contragentViewModel.getLoadedContragents().observe(this, (l) ->{
            binding.progressBar.setVisibility(INVISIBLE);
            adapter.setContragents(l);
            binding.searchView.clearFocus();
        });

        binding.favorites.setOnClickListener((v) -> {
            contragentViewModel.toggleFavorites();
        });

        binding.username.setOnClickListener((v) -> {
            contragentViewModel.logout();
            Intent loginIntent = new Intent(MainActivity.this, LoginActivity.class);
            startActivity(loginIntent);
            finish();
        });

        contragentViewModel.getConnectivity().observe(this, v -> {
            if(!v) Toast.makeText(this, "No internet connection", Toast.LENGTH_SHORT).show();
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
    }
}