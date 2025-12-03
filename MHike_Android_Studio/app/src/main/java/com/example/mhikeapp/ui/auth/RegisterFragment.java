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

public class RegisterFragment extends Fragment {
    @Nullable @Override public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_register, container, false);
    }
    @Override public void onViewCreated(@NonNull View v, @Nullable Bundle b) {
        TextInputEditText etName = v.findViewById(R.id.etName);
        TextInputEditText etEmail = v.findViewById(R.id.etRegEmail);
        TextInputEditText etPass = v.findViewById(R.id.etRegPassword);
        TextInputEditText etConfirm = v.findViewById(R.id.etRegConfirm);
        Button btnCreate = v.findViewById(R.id.btnCreate);
        AuthPrefs ap = new AuthPrefs(requireContext());
        btnCreate.setOnClickListener(view -> {
            if (!String.valueOf(etPass.getText()).equals(String.valueOf(etConfirm.getText())) || String.valueOf(etPass.getText()).length() < 4) {
                Toast.makeText(getContext(), "Password mismatch (>=4)", Toast.LENGTH_SHORT).show();
                return;
            }
            ap.register(String.valueOf(etName.getText()).trim(), String.valueOf(etEmail.getText()).trim(), String.valueOf(etPass.getText()));
            Toast.makeText(getContext(), "Account created", Toast.LENGTH_SHORT).show();
            Navigation.findNavController(view).navigate(R.id.homeFragment);
        });
    }
}