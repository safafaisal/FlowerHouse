package com.example.flowerhouse;

import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.flowerhouse.CartItem;

public class BouquetDetailActivity extends AppCompatActivity {

    int quantity = 0;
    String itemName;
    int itemPrice;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_bouquet_detail);

        ImageView image = findViewById(R.id.bouquetImage);
        TextView name = findViewById(R.id.bouquetName);
        TextView desc = findViewById(R.id.bouquetDescription);
        TextView price = findViewById(R.id.bouquetPrice);
        TextView qtyText = findViewById(R.id.tvQuantity);

        Button plus = findViewById(R.id.btnPlus);
        Button minus = findViewById(R.id.btnMinus);
        Button addToCart = findViewById(R.id.btnAddToCart);

        // Get data from Intent
        int imageRes = getIntent().getIntExtra("image", 0);
        image.setImageResource(imageRes);

        itemName = getIntent().getStringExtra("name");
        name.setText(itemName);

        desc.setText(getIntent().getStringExtra("desc"));

        // FIXED: Handle price correctly whether sent as int or String
        if (getIntent().hasExtra("price")) {
            try {
                // Try getting price as int
                itemPrice = getIntent().getIntExtra("price", 0);
            } catch (Exception e) {
                // Fallback if price was sent as String
                String priceStr = getIntent().getStringExtra("price");
                if (priceStr != null && !priceStr.isEmpty()) {
                    itemPrice = Integer.parseInt(priceStr.replaceAll("[^0-9]", ""));
                }
            }
        }
        price.setText("PKR " + itemPrice);

        qtyText.setText(String.valueOf(quantity)); // initialize quantity display

        // Plus button
        plus.setOnClickListener(v -> {
            quantity++;
            qtyText.setText(String.valueOf(quantity));
        });

        // Minus button
        minus.setOnClickListener(v -> {
            if (quantity > 0) {
                quantity--;
                qtyText.setText(String.valueOf(quantity));
            }
        });

        // Add to cart button
        addToCart.setOnClickListener(v -> {
            if (quantity > 0) {
                CartManager.cartList.add(new CartItem(itemName, itemPrice, quantity));
                Toast.makeText(this, "Item added to cart", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "Select quantity first", Toast.LENGTH_SHORT).show();
            }
        });
    }
}