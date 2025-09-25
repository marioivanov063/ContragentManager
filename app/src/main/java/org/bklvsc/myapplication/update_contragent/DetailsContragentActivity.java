package org.bklvsc.myapplication.update_contragent;

import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

import org.bklvsc.myapplication.ContragentInfo;
import org.bklvsc.myapplication.databinding.ContragentDetailsBinding;

public class DetailsContragentActivity extends AppCompatActivity {
    private ContragentDetailsBinding binding;
    private DetailsContragentViewModel viewModel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        initActivityCompenents();

    }

    private void initActivityCompenents(){
        binding = ContragentDetailsBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        binding.toolbar.backArrow.setOnClickListener(view -> finish());

        viewModel = new ViewModelProvider(this).get(DetailsContragentViewModel.class);
        binding.saveChanges.setOnClickListener(v -> {
            viewModel.persistChanges(new ContragentInfo(
                binding.addressTextContragent.getText().toString(),
                    binding.phoneTextContragent.getText().toString(),
                    binding.nameTextContragent.getText().toString(),
                    Integer.parseInt(binding.IdContragent.getText().toString()),
                    binding.emailTextContragent.getText().toString(),
                    binding.bulstatTextContragent.getText().toString()
            ));
        });

        viewModel.getUpdateResult().observe(this, (v) -> {
            Toast.makeText(this, v, Toast.LENGTH_SHORT).show();
        });

        Intent intent = getIntent();

        ContragentInfo contragentInfo;
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU)
             contragentInfo = intent.getParcelableExtra("contragent-info", ContragentInfo.class);
        else contragentInfo = intent.getParcelableExtra("contragent-info");

        binding.toolbar.toggleFavorite.setOnClickListener(v -> {
            viewModel.toggleFavorite(contragentInfo);
        });

        viewModel.getToggleFavoriteResult().observe(this, (v) -> {
            Toast.makeText(this, v, Toast.LENGTH_SHORT).show();
        });

        binding.IdContragent.setText(String.valueOf(contragentInfo.getId()));
        binding.nameTextContragent.setText(contragentInfo.getName());
        binding.addressTextContragent.setText(contragentInfo.getAdress());
        binding.phoneTextContragent.setText(contragentInfo.getPhone());
        binding.emailTextContragent.setText(contragentInfo.getEmail());
        binding.bulstatTextContragent.setText(contragentInfo.getBulstat());
    }

}