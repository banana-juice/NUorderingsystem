package com.lontoc.nuorderingsystem;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class DashboardActivity extends AppCompatActivity {

    // Sender and receiver must use the same keys.
    public static final String EXTRA_USERNAME = "username";
    public static final String EXTRA_FOOD = "food";
    public static final String EXTRA_PRICE = "price";

    // Menu items. Index i matches the i-th radio button in activity_dashboard.xml.
    private static final int[] FOOD_BUTTON_IDS = {
            R.id.rdoBurger, R.id.rdoFries, R.id.rdoIcedTea
    };
    private static final String[] FOOD_NAMES = {"Burger", "Fries", "Iced Tea"};
    private static final double[] FOOD_PRICES = {65.0, 45.0, 35.0};

    private RadioGroup rgFood;
    private String username;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        // Keep the content clear of the status bar, navigation bar and display cutouts.
        View root = findViewById(R.id.dashboardRoot);
        ViewCompat.setOnApplyWindowInsetsListener(root, (view, insets) -> {
            Insets bars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            view.setPadding(bars.left, bars.top, bars.right, bars.bottom);
            return insets;
        });

        TextView txtWelcome = findViewById(R.id.txtWelcome);
        rgFood = findViewById(R.id.rgFood);
        Button btnViewOrder = findViewById(R.id.btnViewOrder);
        Button btnShare = findViewById(R.id.btnShare);

        // getIntent() returns the Intent that launched this Activity.
        username = getIntent().getStringExtra(EXTRA_USERNAME);

        // Fallback avoids displaying "null" when the extra is missing.
        if (username == null || username.isEmpty()) {
            username = getString(R.string.guest);
        }

        txtWelcome.setText(getString(R.string.welcome_user, username));

        // Explicit Intent: open the order summary and hand it the selected food.
        btnViewOrder.setOnClickListener(v -> {
            int index = selectedFoodIndex();
            if (index < 0) {
                Toast.makeText(this, R.string.choose_food_first, Toast.LENGTH_SHORT).show();
                return;
            }
            Intent intent = new Intent(DashboardActivity.this, OrderSummaryActivity.class);
            intent.putExtra(EXTRA_USERNAME, username);
            intent.putExtra(EXTRA_FOOD, FOOD_NAMES[index]);
            intent.putExtra(EXTRA_PRICE, FOOD_PRICES[index]);
            startActivity(intent);
        });

        // Implicit Intent: share the food that is actually selected.
        btnShare.setOnClickListener(v -> {
            int index = selectedFoodIndex();
            if (index < 0) {
                Toast.makeText(this, R.string.choose_food_first, Toast.LENGTH_SHORT).show();
                return;
            }
            OrderSharer.share(this, username, FOOD_NAMES[index], FOOD_PRICES[index]);
        });
    }

    /** Returns the position of the checked food, or -1 when nothing is selected. */
    private int selectedFoodIndex() {
        int checkedId = rgFood.getCheckedRadioButtonId();
        for (int i = 0; i < FOOD_BUTTON_IDS.length; i++) {
            if (FOOD_BUTTON_IDS[i] == checkedId) {
                return i;
            }
        }
        return -1;
    }
}
