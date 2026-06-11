package com.example.foodadmin.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.foodadmin.R;
import com.example.foodadmin.adapters.UserAdapter;
import com.example.foodadmin.data.DummyData;
import com.example.foodadmin.models.User;
import com.google.android.material.snackbar.Snackbar;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class UsersFragment extends Fragment implements UserAdapter.OnUserActionListener {

    private final List<User> users = new ArrayList<>();
    private UserAdapter adapter;
    private TextView tvTotal, tvActive, tvInactive;
    private View rootView;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        rootView = inflater.inflate(R.layout.fragment_users, container, false);

        users.addAll(DummyData.getUsers());

        tvTotal = rootView.findViewById(R.id.tvTotalUsers);
        tvActive = rootView.findViewById(R.id.tvActiveUsers);
        tvInactive = rootView.findViewById(R.id.tvInactiveUsers);

        RecyclerView recycler = rootView.findViewById(R.id.recyclerUsers);
        recycler.setLayoutManager(new LinearLayoutManager(getContext()));
        adapter = new UserAdapter(users, this);
        recycler.setAdapter(adapter);

        updateCounters();
        return rootView;
    }

    private void updateCounters() {
        int active = 0;
        for (User u : users) {
            if (u.isActive()) active++;
        }
        tvTotal.setText(String.valueOf(users.size()));
        tvActive.setText(String.valueOf(active));
        tvInactive.setText(String.valueOf(users.size() - active));
    }

    @Override
    public void onDelete(int position, User user) {
        new AlertDialog.Builder(requireContext())
                .setTitle("Remove Customer")
                .setMessage("Remove " + user.getName() + " from the customer list?")
                .setIcon(R.drawable.ic_delete)
                .setPositiveButton(R.string.delete, (d, w) -> {
                    users.remove(user);
                    adapter.notifyDataSetChanged();
                    updateCounters();
                    Snackbar.make(rootView, user.getName() + " removed", Snackbar.LENGTH_LONG)
                            .setAction("UNDO", v -> {
                                users.add(0, user);
                                adapter.notifyDataSetChanged();
                                updateCounters();
                            })
                            .show();
                })
                .setNegativeButton(R.string.cancel, null)
                .show();
    }

    @Override
    public void onClick(User user) {
        Toast.makeText(getContext(),
                String.format(Locale.US, "%s • %s", user.getName(), user.getPhone()),
                Toast.LENGTH_SHORT).show();
    }
}
