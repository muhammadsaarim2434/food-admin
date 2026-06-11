package com.example.foodadmin.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.foodadmin.R;
import com.google.android.material.button.MaterialButton;

public class DashboardFragment extends Fragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View root = inflater.inflate(R.layout.fragment_dashboard, container, false);

        MaterialButton btnAddItem = root.findViewById(R.id.btnQuickAddItem);
        MaterialButton btnViewOrders = root.findViewById(R.id.btnQuickViewOrders);

        btnAddItem.setOnClickListener(v ->
                Toast.makeText(getContext(), "Open Manage Menu to add an item", Toast.LENGTH_SHORT).show());
        btnViewOrders.setOnClickListener(v ->
                Toast.makeText(getContext(), "Open Orders from the menu", Toast.LENGTH_SHORT).show());

        return root;
    }
}
