package com.grocery.planner;

import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import java.util.ArrayList;
import java.util.Collections;

public class MainActivity extends AppCompatActivity {
    private final ArrayList<String> groceryItems = new ArrayList<>();
    private MaterialToolbar toolbar;
    private int selectedTab = R.id.nav_grocery;

    @Override protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        groceryItems.add("Tomatoes"); groceryItems.add("Milk"); groceryItems.add("Apples");
        groceryItems.add("Spinach"); groceryItems.add("Eggs"); groceryItems.add("Bread");
        toolbar = findViewById(R.id.toolbar);
        toolbar.setOnMenuItemClickListener(this::onToolbarAction);
        BottomNavigationView nav = findViewById(R.id.bottom_navigation);
        nav.setOnItemSelectedListener(item -> {
            selectedTab = item.getItemId();
            showScreen(selectedTab);
            return true;
        });
        if (savedInstanceState == null) showScreen(R.id.nav_grocery);
    }

    private void showScreen(int id) {
        Fragment fragment;
        if (id == R.id.nav_meals) {
            fragment = new MealPlannerFragment();
            toolbar.setTitle("Meal Planner");
        } else if (id == R.id.nav_favorites) {
            fragment = new FavoritesFragment();
            toolbar.setTitle("Favorites");
        } else if (id == R.id.nav_profile) {
            fragment = new ProfileFragment();
            toolbar.setTitle("My Profile");
        } else {
            fragment = GroceryFragment.newInstance(groceryItems.size());
            toolbar.setTitle("Smart Grocery");
        }
        getSupportFragmentManager().beginTransaction()
            .replace(R.id.fragment_container, fragment).commit();
    }

    private boolean onToolbarAction(MenuItem item) {
        int id = item.getItemId();
        if (id == R.id.action_add) {
            EditText input = new EditText(this);
            input.setHint("e.g. Bananas");
            new AlertDialog.Builder(this).setTitle("Add grocery item").setView(input)
                .setPositiveButton("Add", (d, w) -> {
                    String value = input.getText().toString().trim();
                    if (!value.isEmpty()) {
                        groceryItems.add(value);
                        Toast.makeText(this, value + " added to your list", Toast.LENGTH_SHORT).show();
                        if (selectedTab == R.id.nav_grocery) showScreen(R.id.nav_grocery);
                    }
                }).setNegativeButton("Cancel", null).show();
            return true;
        } else if (id == R.id.action_sort) {
            Collections.sort(groceryItems, String.CASE_INSENSITIVE_ORDER);
            Toast.makeText(this, "Grocery list sorted A–Z", Toast.LENGTH_SHORT).show();
            if (selectedTab == R.id.nav_grocery) showScreen(R.id.nav_grocery);
            return true;
        } else if (id == R.id.action_settings) {
            new AlertDialog.Builder(this).setTitle("Settings")
                .setMessage("Smart Grocery Planner\nVersion 1.0\n\nThis demo stores sample data locally in memory.")
                .setPositiveButton("OK", null).show();
            return true;
        }
        return false;
    }
}
