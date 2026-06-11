package com.example.foodadmin.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;

import com.example.foodadmin.R;
import com.example.foodadmin.models.User;

import java.util.List;
import java.util.Locale;

public class UserAdapter extends RecyclerView.Adapter<UserAdapter.UserViewHolder> {

    public interface OnUserActionListener {
        void onDelete(int position, User user);
        void onClick(User user);
    }

    private final List<User> users;
    private final OnUserActionListener listener;

    public UserAdapter(List<User> users, OnUserActionListener listener) {
        this.users = users;
        this.listener = listener;
    }

    @NonNull
    @Override
    public UserViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_user, parent, false);
        return new UserViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull UserViewHolder holder, int position) {
        User user = users.get(position);
        holder.tvName.setText(user.getName());
        holder.tvEmail.setText(user.getEmail());
        holder.tvOrders.setText(String.format(Locale.US, "%d orders", user.getTotalOrders()));

        if (user.isActive()) {
            holder.tvStatus.setText("Active");
            holder.tvStatus.setTextColor(ContextCompat.getColor(holder.itemView.getContext(), R.color.green));
            holder.tvStatus.setBackgroundTintList(
                    ContextCompat.getColorStateList(holder.itemView.getContext(), R.color.green_light));
        } else {
            holder.tvStatus.setText("Inactive");
            holder.tvStatus.setTextColor(ContextCompat.getColor(holder.itemView.getContext(), R.color.red));
            holder.tvStatus.setBackgroundTintList(
                    ContextCompat.getColorStateList(holder.itemView.getContext(), R.color.red_light));
        }

        holder.btnDelete.setOnClickListener(v -> {
            if (listener != null) listener.onDelete(holder.getAdapterPosition(), user);
        });
        holder.itemView.setOnClickListener(v -> {
            if (listener != null) listener.onClick(user);
        });
    }

    @Override
    public int getItemCount() {
        return users.size();
    }

    static class UserViewHolder extends RecyclerView.ViewHolder {
        TextView tvName, tvEmail, tvOrders, tvStatus;
        ImageButton btnDelete;

        UserViewHolder(@NonNull View itemView) {
            super(itemView);
            tvName = itemView.findViewById(R.id.tvUserName);
            tvEmail = itemView.findViewById(R.id.tvUserEmail);
            tvOrders = itemView.findViewById(R.id.tvUserOrders);
            tvStatus = itemView.findViewById(R.id.tvUserStatus);
            btnDelete = itemView.findViewById(R.id.btnUserDelete);
        }
    }
}
