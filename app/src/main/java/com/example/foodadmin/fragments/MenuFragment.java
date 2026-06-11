package com.example.foodadmin.fragments;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.foodadmin.R;
import com.example.foodadmin.adapters.MenuAdapter;
import com.example.foodadmin.data.DummyData;
import com.example.foodadmin.models.MenuItem;
import com.google.android.material.chip.Chip;
import com.google.android.material.chip.ChipGroup;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.snackbar.Snackbar;
import com.google.android.material.switchmaterial.SwitchMaterial;
import com.google.android.material.textfield.TextInputEditText;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class MenuFragment extends Fragment implements MenuAdapter.OnItemActionListener {

    private final List<MenuItem> allItems = new ArrayList<>();
    private final List<MenuItem> visibleItems = new ArrayList<>();
    private MenuAdapter adapter;
    private TextView tvEmpty;
    private View rootView;
    private String currentQuery = "";
    private String currentCategory = "All";

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        rootView = inflater.inflate(R.layout.fragment_menu, container, false);

        allItems.addAll(DummyData.getMenuItems());
        visibleItems.addAll(allItems);

        RecyclerView recycler = rootView.findViewById(R.id.recyclerMenu);
        tvEmpty = rootView.findViewById(R.id.tvEmpty);
        recycler.setLayoutManager(new LinearLayoutManager(getContext()));
        adapter = new MenuAdapter(visibleItems, this);
        recycler.setAdapter(adapter);

        EditText etSearch = rootView.findViewById(R.id.etSearch);
        etSearch.addTextChangedListener(new TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s, int a, int b, int c) {}
            @Override public void onTextChanged(CharSequence s, int a, int b, int c) {
                currentQuery = s.toString();
                filter();
            }
            @Override public void afterTextChanged(Editable s) {}
        });

        ChipGroup chipGroup = rootView.findViewById(R.id.chipGroupCategory);
        chipGroup.setOnCheckedStateChangeListener((group, checkedIds) -> {
            if (checkedIds.isEmpty()) {
                currentCategory = "All";
            } else {
                Chip chip = group.findViewById(checkedIds.get(0));
                currentCategory = chip != null ? chip.getText().toString() : "All";
            }
            filter();
        });

        FloatingActionButton fab = rootView.findViewById(R.id.fabAddItem);
        fab.setOnClickListener(v -> showItemDialog(null, -1));

        return rootView;
    }

    private void filter() {
        visibleItems.clear();
        String q = currentQuery.toLowerCase(Locale.US);
        for (MenuItem item : allItems) {
            boolean matchesCategory = "All".equals(currentCategory)
                    || item.getCategory().equalsIgnoreCase(currentCategory);
            boolean matchesQuery = TextUtils.isEmpty(q)
                    || item.getName().toLowerCase(Locale.US).contains(q)
                    || item.getCategory().toLowerCase(Locale.US).contains(q);
            if (matchesCategory && matchesQuery) {
                visibleItems.add(item);
            }
        }
        adapter.notifyDataSetChanged();
        tvEmpty.setVisibility(visibleItems.isEmpty() ? View.VISIBLE : View.GONE);
    }

    private void showItemDialog(@Nullable MenuItem existing, int position) {
        View dialogView = LayoutInflater.from(getContext()).inflate(R.layout.dialog_item, null);
        TextInputEditText etName = dialogView.findViewById(R.id.etItemName);
        TextInputEditText etPrice = dialogView.findViewById(R.id.etItemPrice);
        Spinner spinner = dialogView.findViewById(R.id.spinnerCategory);
        SwitchMaterial switchAvailable = dialogView.findViewById(R.id.switchDialogAvailable);

        String[] categories = DummyData.getCategories();
        ArrayAdapter<String> spinnerAdapter = new ArrayAdapter<>(requireContext(),
                android.R.layout.simple_spinner_dropdown_item, categories);
        spinner.setAdapter(spinnerAdapter);

        boolean isEdit = existing != null;
        if (isEdit) {
            etName.setText(existing.getName());
            etPrice.setText(String.format(Locale.US, "%.2f", existing.getPrice()));
            switchAvailable.setChecked(existing.isAvailable());
            for (int i = 0; i < categories.length; i++) {
                if (categories[i].equals(existing.getCategory())) {
                    spinner.setSelection(i);
                    break;
                }
            }
        }

        AlertDialog dialog = new AlertDialog.Builder(requireContext())
                .setTitle(isEdit ? "Edit Item" : "Add New Item")
                .setView(dialogView)
                .setPositiveButton(R.string.save, null)
                .setNegativeButton(R.string.cancel, null)
                .create();

        dialog.setOnShowListener(d -> dialog.getButton(AlertDialog.BUTTON_POSITIVE).setOnClickListener(v -> {
            String name = etName.getText() != null ? etName.getText().toString().trim() : "";
            String priceStr = etPrice.getText() != null ? etPrice.getText().toString().trim() : "";

            if (TextUtils.isEmpty(name)) {
                etName.setError("Enter a name");
                return;
            }
            if (TextUtils.isEmpty(priceStr)) {
                etPrice.setError("Enter a price");
                return;
            }
            double price;
            try {
                price = Double.parseDouble(priceStr);
            } catch (NumberFormatException e) {
                etPrice.setError("Invalid price");
                return;
            }

            String category = (String) spinner.getSelectedItem();
            boolean available = switchAvailable.isChecked();

            if (isEdit) {
                existing.setName(name);
                existing.setCategory(category);
                existing.setPrice(price);
                existing.setAvailable(available);
                adapter.notifyDataSetChanged();
                Toast.makeText(getContext(), "Item updated", Toast.LENGTH_SHORT).show();
            } else {
                MenuItem newItem = new MenuItem(name, category, price, available, 0f);
                allItems.add(0, newItem);
                filter();
                Toast.makeText(getContext(), "Item added", Toast.LENGTH_SHORT).show();
            }
            dialog.dismiss();
        }));

        dialog.show();
    }

    @Override
    public void onEdit(int position, MenuItem item) {
        showItemDialog(item, position);
    }

    @Override
    public void onDelete(int position, MenuItem item) {
        new AlertDialog.Builder(requireContext())
                .setTitle(R.string.delete)
                .setMessage("Delete \"" + item.getName() + "\"?")
                .setIcon(R.drawable.ic_delete)
                .setPositiveButton(R.string.delete, (d, w) -> {
                    allItems.remove(item);
                    visibleItems.remove(item);
                    adapter.notifyDataSetChanged();
                    tvEmpty.setVisibility(visibleItems.isEmpty() ? View.VISIBLE : View.GONE);
                    Snackbar.make(rootView, "\"" + item.getName() + "\" deleted", Snackbar.LENGTH_LONG)
                            .setAction("UNDO", v -> {
                                allItems.add(0, item);
                                filter();
                                Toast.makeText(getContext(), "Restored", Toast.LENGTH_SHORT).show();
                            })
                            .show();
                })
                .setNegativeButton(R.string.cancel, null)
                .show();
    }

    @Override
    public void onAvailabilityChanged(MenuItem item, boolean available) {
        Toast.makeText(getContext(),
                item.getName() + (available ? " is now available" : " marked out of stock"),
                Toast.LENGTH_SHORT).show();
    }
}
