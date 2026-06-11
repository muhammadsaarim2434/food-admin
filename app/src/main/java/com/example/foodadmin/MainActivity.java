package com.example.foodadmin;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.fragment.app.Fragment;

import com.example.foodadmin.fragments.DashboardFragment;
import com.example.foodadmin.fragments.MenuFragment;
import com.example.foodadmin.fragments.NotificationsFragment;
import com.example.foodadmin.fragments.OrdersFragment;
import com.example.foodadmin.fragments.ReportsFragment;
import com.example.foodadmin.fragments.SettingsFragment;
import com.example.foodadmin.fragments.UsersFragment;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.navigation.NavigationView;

public class MainActivity extends AppCompatActivity {

    private DrawerLayout drawerLayout;
    private NavigationView navigationView;
    private BottomNavigationView bottomNav;
    private Toolbar toolbar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        toolbar = findViewById(R.id.toolbar);
        drawerLayout = findViewById(R.id.drawerLayout);
        navigationView = findViewById(R.id.navigationView);
        bottomNav = findViewById(R.id.bottomNav);

        setSupportActionBar(toolbar);

        ActionBarDrawerToggle toggle = new ActionBarDrawerToggle(
                this, drawerLayout, toolbar,
                R.string.nav_drawer_open, R.string.nav_drawer_close);
        drawerLayout.addDrawerListener(toggle);
        toggle.syncState();

        navigationView.setNavigationItemSelectedListener(item -> {
            handleNavigation(item.getItemId());
            drawerLayout.closeDrawer(GravityCompat.START);
            return true;
        });

        bottomNav.setOnItemSelectedListener(item -> {
            handleNavigation(item.getItemId());
            return true;
        });

        if (savedInstanceState == null) {
            navigationView.setCheckedItem(R.id.nav_dashboard);
            loadFragment(new DashboardFragment(), getString(R.string.dashboard));
        }
    }

    private void handleNavigation(int id) {
        if (id == R.id.nav_dashboard) {
            loadFragment(new DashboardFragment(), getString(R.string.dashboard));
        } else if (id == R.id.nav_menu) {
            loadFragment(new MenuFragment(), getString(R.string.manage_menu));
        } else if (id == R.id.nav_users) {
            loadFragment(new UsersFragment(), getString(R.string.manage_users));
        } else if (id == R.id.nav_orders) {
            loadFragment(new OrdersFragment(), getString(R.string.orders));
        } else if (id == R.id.nav_reports) {
            loadFragment(new ReportsFragment(), getString(R.string.reports));
        } else if (id == R.id.nav_notifications) {
            loadFragment(new NotificationsFragment(), getString(R.string.notifications));
        } else if (id == R.id.nav_settings) {
            loadFragment(new SettingsFragment(), getString(R.string.settings));
        } else if (id == R.id.nav_logout) {
            showLogoutDialog();
        }
    }

    private void loadFragment(Fragment fragment, String title) {
        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.fragmentContainer, fragment)
                .commit();
        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle(title);
        }
    }

    private void showLogoutDialog() {
        new AlertDialog.Builder(this)
                .setTitle(R.string.logout)
                .setMessage("Are you sure you want to logout?")
                .setIcon(R.drawable.ic_logout)
                .setPositiveButton(R.string.logout, (dialog, which) -> {
                    Toast.makeText(this, "Logged out", Toast.LENGTH_SHORT).show();
                    startActivity(new Intent(this, LoginActivity.class));
                    finish();
                })
                .setNegativeButton(R.string.cancel, null)
                .show();
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.toolbar_menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        int id = item.getItemId();
        if (id == R.id.action_search) {
            Toast.makeText(this, "Search (demo)", Toast.LENGTH_SHORT).show();
            return true;
        } else if (id == R.id.action_notifications) {
            loadFragment(new NotificationsFragment(), getString(R.string.notifications));
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    @Override
    public void onBackPressed() {
        if (drawerLayout.isDrawerOpen(GravityCompat.START)) {
            drawerLayout.closeDrawer(GravityCompat.START);
        } else {
            super.onBackPressed();
        }
    }
}
