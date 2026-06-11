package com.example.foodadmin.fragments;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;

import com.example.foodadmin.R;
import com.example.foodadmin.adapters.OrderAdapter;
import com.example.foodadmin.data.DummyData;
import com.example.foodadmin.models.Order;
import com.google.android.material.tabs.TabLayout;

import java.util.ArrayList;
import java.util.List;

public class OrdersFragment extends Fragment implements OrderAdapter.OnOrderActionListener {

    private final List<Order> allOrders = new ArrayList<>();
    private final List<Order> visibleOrders = new ArrayList<>();
    private OrderAdapter adapter;
    private String currentFilter = "All";

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View root = inflater.inflate(R.layout.fragment_orders, container, false);

        allOrders.addAll(DummyData.getOrders());
        visibleOrders.addAll(allOrders);

        RecyclerView recycler = root.findViewById(R.id.recyclerOrders);
        recycler.setLayoutManager(new LinearLayoutManager(getContext()));
        adapter = new OrderAdapter(visibleOrders, this);
        recycler.setAdapter(adapter);

        TabLayout tabLayout = root.findViewById(R.id.tabOrders);
        tabLayout.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() {
            @Override
            public void onTabSelected(TabLayout.Tab tab) {
                currentFilter = tab.getText() != null ? tab.getText().toString() : "All";
                applyFilter();
            }

            @Override public void onTabUnselected(TabLayout.Tab tab) {}
            @Override public void onTabReselected(TabLayout.Tab tab) {}
        });

        SwipeRefreshLayout swipe = root.findViewById(R.id.swipeOrders);
        swipe.setOnRefreshListener(() ->
                new Handler(Looper.getMainLooper()).postDelayed(() -> {
                    swipe.setRefreshing(false);
                    Toast.makeText(getContext(), "Orders refreshed", Toast.LENGTH_SHORT).show();
                }, 800));

        return root;
    }

    private void applyFilter() {
        visibleOrders.clear();
        if ("All".equals(currentFilter)) {
            visibleOrders.addAll(allOrders);
        } else {
            for (Order o : allOrders) {
                if (o.getStatus().equals(currentFilter)) {
                    visibleOrders.add(o);
                }
            }
        }
        adapter.notifyDataSetChanged();
    }

    @Override
    public void onUpdateStatus(int position, Order order) {
        final String[] statuses = {Order.STATUS_PENDING, Order.STATUS_DELIVERED, Order.STATUS_CANCELLED};
        new AlertDialog.Builder(requireContext())
                .setTitle("Update Order " + order.getOrderId())
                .setItems(statuses, (dialog, which) -> {
                    order.setStatus(statuses[which]);
                    applyFilter();
                    adapter.notifyDataSetChanged();
                    Toast.makeText(getContext(),
                            order.getOrderId() + " marked " + statuses[which],
                            Toast.LENGTH_SHORT).show();
                })
                .setNegativeButton(R.string.cancel, null)
                .show();
    }
}
