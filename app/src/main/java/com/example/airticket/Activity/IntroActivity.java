package com.example.airticket.Activity;

import android.content.Intent;
import android.os.Bundle;

import com.example.airticket.Repository.UserRepository;
import com.example.airticket.databinding.ActivityIntroBinding;

public class IntroActivity extends BaseActivity {
    private ActivityIntroBinding binding;
    private UserRepository userRepository;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        binding = ActivityIntroBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        userRepository = new UserRepository(this);

        // Offline-first session check
        userRepository.getLoggedInUser(new UserRepository.AuthCallback() {
            @Override
            public void onSuccess(com.example.airticket.Model.UserEntity user) {
                // User already logged in locally
                startActivity(new Intent(IntroActivity.this, MainActivity.class));
                finish();
            }

            @Override
            public void onError(String message) {
                // No local session found, wait for user to click start
            }
        });

        binding.StartBtn.setOnClickListener(v -> {
            // Redirect to Login if no session
            startActivity(new Intent(IntroActivity.this, LoginActivity.class));
        });
    }
}
