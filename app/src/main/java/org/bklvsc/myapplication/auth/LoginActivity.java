package org.bklvsc.myapplication.auth;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;

import org.bklvsc.myapplication.DetailsContragentActivity;
import org.bklvsc.myapplication.MainActivity;
import org.bklvsc.myapplication.databinding.ActivityLoginBinding;

public class LoginActivity extends AppCompatActivity {
    private ActivityLoginBinding binding;
    private LoginViewModel loginViewModel;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityLoginBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        loginViewModel = new ViewModelProvider(this).get(LoginViewModel.class);
        loginViewModel.getLoginState().observe(this, new LoginObserver());
        loginViewModel.getRegisterState().observe(this, new RegisterObserver());

        binding.register.setOnClickListener((v) -> {
            String username = binding.username.getText().toString();
            String password = binding.password.getText().toString();
            loginViewModel.register(new User(null, username, password));
        });

        binding.login.setOnClickListener((v) -> {
            String username = binding.username.getText().toString();
            String password = binding.password.getText().toString();
            User user = new User(null, username, password);
            loginViewModel.login(user);
        });

    }

    class LoginObserver implements Observer<LoginState>{
        @Override
        public void onChanged(LoginState v) {
            if(v == null) return;
            if(v == LoginState.BAD_CREDENTIALS)
                Toast.makeText(getApplicationContext(), v.getMessage(), Toast.LENGTH_SHORT).show();
            else {
                Intent intent = new Intent(LoginActivity.this, MainActivity.class);
                startActivity(intent);
                finish();
            }
        }
    }

    class RegisterObserver implements Observer<RegisterState>{
        @Override
        public void onChanged(RegisterState v) {
            if(v == null) return;
            Toast.makeText(getApplicationContext(), v.getMessage(), Toast.LENGTH_SHORT).show();
        }
    }
}
