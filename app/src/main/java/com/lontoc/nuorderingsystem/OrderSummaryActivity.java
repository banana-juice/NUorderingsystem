package com.lontoc.nuorderingsystem;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

/** Shows the order received through Intent extras and lets the user share it. */
public class OrderSummaryActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_order_summary);

        View root = findViewById(R.id.summaryRoot);
        ViewCompat.setOnApplyWindowInsetsListener(root, (view, insets) -> {
            Insets bars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            view.setPadding(bars.left, bars.top, bars.right, bars.bottom);
            return insets;
        });

        TextView txtFood = findViewById(R.id.txtSummaryFood);
        TextView txtPrice = findViewById(R.id.txtSummaryPrice);
        TextView txtCustomer = findViewById(R.id.txtSummaryCustomer);
        Button btnShare = findViewById(R.id.btnShare);

        // Retrieve the data sent by DashboardActivity, with fallbacks for missing extras.
        String username = getIntent().getStringExtra(DashboardActivity.EXTRA_USERNAME);
        String food = getIntent().getStringExtra(DashboardActivity.EXTRA_FOOD);
        double price = getIntent().getDoubleExtra(DashboardActivity.EXTRA_PRICE, 0.0);

        if (username == null || username.isEmpty()) {
            username = getString(R.string.guest);
        }
        if (food == null || food.isEmpty()) {
            food = getString(R.string.no_food);
        }

        txtFood.setText(food);
        txtPrice.setText(getString(R.string.price_format, price));
        txtCustomer.setText(getString(R.string.customer_format, username));

        final String customer = username;
        final String item = food;
        final double total = price;
        btnShare.setOnClickListener(v -> OrderSharer.share(this, customer, item, total));
    }
}
