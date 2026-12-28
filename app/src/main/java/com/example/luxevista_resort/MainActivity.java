package com.example.luxevista_resort;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import android.os.Bundle;

import com.example.luxevista_resort.fragment.Discoveries;
import com.example.luxevista_resort.fragment.Home;
import com.example.luxevista_resort.fragment.Profile;
import com.example.luxevista_resort.fragment.Services;
import com.example.luxevista_resort.fragment.Stay;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.navigation.NavigationBarView;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_main);

        BottomNavigationView bottomNavigation = findViewById(R.id.bottom_navigation);

        // Get the extra from the Intent to check where to navigate
        String navigateTo = getIntent().getStringExtra("goTo");

        // Handle navigation based on the extra data passed
        if ("services".equals(navigateTo)) {
            bottomNavigation.setSelectedItemId(R.id.nav_services);
            getSupportFragmentManager().beginTransaction().replace(R.id.fragment_container, new Services()).commit();
        } else {
            bottomNavigation.setSelectedItemId(R.id.nav_home);
            getSupportFragmentManager().beginTransaction().replace(R.id.fragment_container, new Home()).commit();
        }

        bottomNavigation.setOnItemSelectedListener(nav_Listener);
    }

    private NavigationBarView.OnItemSelectedListener nav_Listener = item -> {
        int itemId = item.getItemId();

        Fragment selectedFragment = null;
        if (itemId == R.id.nav_home) {
            selectedFragment = new Home();
        } else if (itemId == R.id.nav_stay) {
            selectedFragment = new Stay();
        } else if (itemId == R.id.nav_services) {
            selectedFragment = new Services();
        } else if (itemId == R.id.nav_discoveries) {
            selectedFragment = new Discoveries();
        } else if (itemId == R.id.nav_profile) {
            selectedFragment = new Profile();
        }
        if (selectedFragment != null) {
            getSupportFragmentManager().beginTransaction().replace(R.id.fragment_container, selectedFragment).commit();
            return true;
        }
        return false;
    };
}