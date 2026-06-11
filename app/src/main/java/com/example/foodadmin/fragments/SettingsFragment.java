package com.example.foodadmin.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.SeekBar;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.foodadmin.R;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.snackbar.Snackbar;

import java.util.Locale;

public class SettingsFragment extends Fragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View root = inflater.inflate(R.layout.fragment_settings, container, false);

        Spinner spinnerLanguage = root.findViewById(R.id.spinnerLanguage);
        String[] languages = {"English", "Urdu", "Spanish", "French", "Chinese"};
        spinnerLanguage.setAdapter(new ArrayAdapter<>(requireContext(),
                android.R.layout.simple_spinner_dropdown_item, languages));

        SeekBar seekPrepTime = root.findViewById(R.id.seekPrepTime);
        TextView tvPrepValue = root.findViewById(R.id.tvPrepValue);
        seekPrepTime.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                tvPrepValue.setText(String.format(Locale.US, "%d min", progress));
            }

            @Override public void onStartTrackingTouch(SeekBar seekBar) {}
            @Override public void onStopTrackingTouch(SeekBar seekBar) {}
        });

        MaterialButton btnSave = root.findViewById(R.id.btnSaveSettings);
        btnSave.setOnClickListener(v ->
                Snackbar.make(root, "Settings saved", Snackbar.LENGTH_SHORT).show());

        MaterialButton btnEditProfile = root.findViewById(R.id.btnEditProfile);
        btnEditProfile.setOnClickListener(v ->
                Toast.makeText(getContext(), "Edit profile (demo)", Toast.LENGTH_SHORT).show());

        return root;
    }
}
