package com.example.mhikeapp.ui.auth;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.Toast;
import com.google.android.material.textfield.TextInputEditText;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.navigation.Navigation;
import com.example.mhikeapp.R;
import com.example.mhikeapp.util.AuthPrefs;

public class LoginFragment extends Fragment {
    @Nullable @Override public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_login, container, false);
    }
    @Override public void onViewCreated(@NonNull View v, @Nullable Bundle b) {
        TextInputEditText etEmail = v.findViewById(R.id.etEmail);
        TextInputEditText etPass = v.findViewById(R.id.etPassword);
        Button btnLogin = v.findViewById(R.id.btnLogin);
        Button btnRegister = v.findViewById(R.id.btnRegister);
        AuthPrefs ap = new AuthPrefs(requireContext());
        if (ap.isLogged()) { Navigation.findNavController(v).navigate(R.id.homeFragment); return; }
        btnLogin.setOnClickListener(view -> {
            if (ap.login(String.valueOf(etEmail.getText()).trim(), String.valueOf(etPass.getText()))) {
                Toast.makeText(getContext(), "Welcome!", Toast.LENGTH_SHORT).show();
                Navigation.findNavController(view).navigate(R.id.homeFragment);
            } else {
                Toast.makeText(getContext(), "Invalid credentials", Toast.LENGTH_SHORT).show();
            }
        });
        btnRegister.setOnClickListener(view -> Navigation.findNavController(view).navigate(R.id.registerFragment));
    }
}