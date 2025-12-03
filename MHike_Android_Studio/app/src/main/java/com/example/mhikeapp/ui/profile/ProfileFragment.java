package com.example.mhikeapp.ui.profile;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.navigation.Navigation;
import com.example.mhikeapp.R;
import com.example.mhikeapp.util.AuthPrefs;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;
import android.widget.TextView;

public class ProfileFragment extends Fragment {
    @Nullable @Override public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_profile, container, false);
    }
    @Override public void onViewCreated(@NonNull View v, @Nullable Bundle b) {
        TextInputEditText etEmail = v.findViewById(R.id.etEmailProfile);
        TextInputEditText etName = v.findViewById(R.id.etNameProfile);
        MaterialButton btnSave = v.findViewById(R.id.btnSaveProfile);
        MaterialButton btnLogout = v.findViewById(R.id.btnLogout);
        TextView msg = v.findViewById(R.id.tvMsg);
        AuthPrefs ap = new AuthPrefs(requireContext());

        etEmail.setText(ap.getEmail());
        etName.setText(ap.getName());

        btnSave.setOnClickListener(v1 -> { ap.setName(String.valueOf(etName.getText()).trim()); msg.setText("Saved"); });
        btnLogout.setOnClickListener(v12 -> {
            ap.logout();
            Toast.makeText(getContext(), "Logged out", Toast.LENGTH_SHORT).show();
            Navigation.findNavController(v12).navigate(R.id.loginFragment);
        });
    }
}