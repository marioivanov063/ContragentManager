package org.bklvsc.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.lifecycle.ViewModelProvider;

import org.bklvsc.myapplication.databinding.ActivityMainBinding;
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
            )).observe(this, (value) -> {
                if(value) Toast.makeText(this, "Updated successfully", Toast.LENGTH_SHORT).show();
                else Toast.makeText(this, "Something went wrong", Toast.LENGTH_SHORT).show();
            });
        });

        Intent intent = getIntent();
        int id = intent.getIntExtra("id", 0);
        //String id = intent.getStringExtra("id");
        String name = intent.getStringExtra("name");
        String address = intent.getStringExtra("address");
        String phone = intent.getStringExtra("phone");
        String email = intent.getStringExtra("email");
        String bulstat = intent.getStringExtra("bulstat");
        binding.IdContragent.setText(String.valueOf(id));
        binding.nameTextContragent.setText(name);
        binding.addressTextContragent.setText(address);
        binding.phoneTextContragent.setText(phone);
        binding.emailTextContragent.setText(email);
        binding.bulstatTextContragent.setText(bulstat);
    }

}