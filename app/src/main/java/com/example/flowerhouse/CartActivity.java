package com.example.flowerhouse;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.flowerhouse.CartAdapter;
import com.example.flowerhouse.CartItem;

import java.util.List;

public class CartActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private CartAdapter adapter;
    private List<CartItem> cartList;
    private TextView tvTotal;
    private int shippingCost = 200;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cart);

        recyclerView = findViewById(R.id.cartRecyclerView);
        tvTotal = findViewById(R.id.tvTotal);

        findViewById(R.id.btnOrder).setOnClickListener(v -> goToLogin());

        // Get cart items from CartManager
        cartList = CartManager.cartList;

        // Initialize RecyclerView and adapter
        adapter = new CartAdapter(cartList, this::updateTotal);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);

        // Initial total calculation
        updateTotal();
    }

    // Update total dynamically (includes shipping)
    public void updateTotal() {
        int productTotal = 0;
        for (CartItem item : cartList) {
            productTotal += item.getPrice() * item.getQuantity();
        }

        int grandTotal = productTotal + shippingCost;
        tvTotal.setText("Total (incl. shipping PKR " + shippingCost + "): PKR " + grandTotal);
    }

    // Navigate to LoginActivity when placing order
    private void goToLogin() {
        if (cartList.isEmpty()) {
            Toast.makeText(this, "Cart is empty!", Toast.LENGTH_SHORT).show();
            return;
        }

        Intent intent = new Intent(CartActivity.this, LoginActivity.class);
        startActivity(intent);
    }
}