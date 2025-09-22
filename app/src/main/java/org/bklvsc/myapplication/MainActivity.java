package org.bklvsc.myapplication;

import static android.view.View.INVISIBLE;
import static android.view.View.VISIBLE;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.widget.SearchView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;

import org.bklvsc.myapplication.databinding.ActivityMainBinding;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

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

        /* RecyclerView now knows how to get item counts and views.
         * It starts asking the adapter create the ViewHolders and bind data to it*/
        binding.contragentList.setAdapter(adapter);

        contragentViewModel = new ViewModelProvider(this).get(ContragentViewModel.class);
        contragentViewModel.getFilteredContragents().observe(this, adapter::setContragents);
        contragentViewModel.getErrorFetchingContragents().observe(this, binding.errorTxt::setText);
        contragentViewModel.getIsFavoritesToggled().observe(this, (v) -> {
            if(v) binding.favorites.setColorFilter(ContextCompat.getColor(this, R.color.red));
            else binding.favorites.setColorFilter(ContextCompat.getColor(this, R.color.black));
        });
        contragentViewModel.getLoadedContragents().observe(this, (l) ->{
            binding.progressBar.setVisibility(INVISIBLE);
            adapter.setContragents(l);
            binding.searchView.clearFocus();
        });

        binding.favorites.setOnClickListener((v) -> {
            contragentViewModel.retrieveContragents(false);
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        contragentViewModel.retrieveContragents(true);
    }
}