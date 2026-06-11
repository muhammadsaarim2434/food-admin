package com.example.foodadmin.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;

import com.example.foodadmin.R;
import com.example.foodadmin.models.Order;

import java.util.List;
import java.util.Locale;

public class OrderAdapter extends RecyclerView.Adapter<OrderAdapter.OrderViewHolder> {

    public interface OnOrderActionListener {
        void onUpdateStatus(int position, Order order);
    }

    private final List<Order> orders;
    private final OnOrderActionListener listener;

    public OrderAdapter(List<Order> orders, OnOrderActionListener listener) {
        this.orders = orders;
        this.listener = listener;
    }

    @NonNull
    @Override
    public OrderViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_order, parent, false);
        return new OrderViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull OrderViewHolder holder, int position) {
        Order order = orders.get(position);
        holder.tvId.setText(order.getOrderId());
        holder.tvCustomer.setText(order.getCustomerName());
        holder.tvItems.setText(order.getItemsSummary());
        holder.tvTotal.setText(String.format(Locale.US, "$%.2f", order.getTotal()));
        holder.tvDate.setText(order.getDate());

        holder.tvStatus.setText(order.getStatus());
        int color;
        switch (order.getStatus()) {
            case Order.STATUS_DELIVERED:
                color = R.color.status_delivered;
                break;
            case Order.STATUS_CANCELLED:
                color = R.color.status_cancelled;
                break;
            default:
                color = R.color.status_pending;
                break;
        }
        holder.tvStatus.setTextColor(ContextCompat.getColor(holder.itemView.getContext(), color));

        holder.btnUpdate.setOnClickListener(v -> {
            if (listener != null) listener.onUpdateStatus(holder.getAdapterPosition(), order);
        });
    }

    @Override
    public int getItemCount() {
        return orders.size();
    }

    static class OrderViewHolder extends RecyclerView.ViewHolder {
        TextView tvId, tvStatus, tvTotal, tvCustomer, tvItems, tvDate;
        Button btnUpdate;

        OrderViewHolder(@NonNull View itemView) {
            super(itemView);
            tvId = itemView.findViewById(R.id.tvOrderId);
            tvStatus = itemView.findViewById(R.id.tvOrderStatus);
            tvTotal = itemView.findViewById(R.id.tvOrderTotal);
            tvCustomer = itemView.findViewById(R.id.tvOrderCustomer);
            tvItems = itemView.findViewById(R.id.tvOrderItems);
            tvDate = itemView.findViewById(R.id.tvOrderDate);
            btnUpdate = itemView.findViewById(R.id.btnUpdateStatus);
        }
    }
}
