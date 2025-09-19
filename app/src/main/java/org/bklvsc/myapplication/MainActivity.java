package org.bklvsc.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.widget.SearchView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;

import org.bklvsc.myapplication.databinding.ActivityMainBinding;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class MainActivity extends AppCompatActivity {
    private ActivityMainBinding binding;
    private GetContragentsAdapter adapter;
    private ContragentViewModel contragentViewModel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
    }

    @Override
    protected void onResume() {
        super.onResume();
        binding.searchView.clearFocus();
        binding.searchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String query) {
                return false; // true if you handle it, false to let the default behavior happen
            }

            @Override
            public boolean onQueryTextChange(String newText) {
                contragentViewModel.filterContragents(newText);
                return true;
            }
        });

        adapter = new GetContragentsAdapter((contragentInfo) -> {
            Intent intent = new Intent(MainActivity.this, DetailsContragentActivity.class);
            intent.putExtra("id", contragentInfo.getId());
            intent.putExtra("name", contragentInfo.getName());
            intent.putExtra("address", contragentInfo.getAdress());
            intent.putExtra("phone", contragentInfo.getPhone());
            intent.putExtra("email", contragentInfo.getEmail());
            intent.putExtra("bulstat", contragentInfo.getBulstat());
            startActivity(intent);
        });

        /* RecyclerView now knows how to get item counts and views.
         * It starts asking the adapter create the ViewHolders and bind data to it*/
        binding.contragentList.setAdapter(adapter);

        contragentViewModel = new ViewModelProvider(this).get(ContragentViewModel.class);
        contragentViewModel.allContragents.observe(this, adapter::setContragents);
        contragentViewModel.filteredContragents.observe(this, adapter::setContragents);
    }
}