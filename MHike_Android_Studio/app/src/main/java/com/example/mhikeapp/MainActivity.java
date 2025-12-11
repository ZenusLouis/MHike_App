package com.example.mhikeapp;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.navigation.NavController;
import androidx.navigation.fragment.NavHostFragment;

import com.example.mhikeapp.databinding.ActivityMainBinding;

public class MainActivity extends AppCompatActivity {
    ActivityMainBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        setSupportActionBar(binding.toolbar);
        NavHostFragment navHost = (NavHostFragment) getSupportFragmentManager().findFragmentById(R.id.nav_host_fragment);
        NavController nav = navHost.getNavController();
        binding.bottomNav.setOnItemSelectedListener(item -> {
            int id = item.getItemId();
            if (id == R.id.nav_home) nav.navigate(R.id.homeFragment);
            else if (id == R.id.nav_search) nav.navigate(R.id.searchFragment);
            else if (id == R.id.nav_settings) nav.navigate(R.id.settingsFragment);
            else if (id == R.id.nav_profile) nav.navigate(R.id.profileFragment);
            return true;
        });
    }
}