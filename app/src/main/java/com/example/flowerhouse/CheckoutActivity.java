package com.example.flowerhouse;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import org.osmdroid.config.Configuration;
import org.osmdroid.util.GeoPoint;
import org.osmdroid.views.MapView;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.firestore.FirebaseFirestore;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

public class CheckoutActivity extends AppCompatActivity
        implements CartAdapter.OnCartChangeListener {

    private RecyclerView recyclerView;
    private CartAdapter adapter;
    private List<CartItem> cartList;

    private EditText etName, etPhone, etAddress, etCity, etCountry;
    private TextView tvTotal, tvPaymentInfo;
    private Button btnPlaceOrder;

    private final int shippingCost = 200;

    private FirebaseAuth mAuth;
    private FirebaseUser currentUser;
    private FirebaseFirestore db;

    private MapView map;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_checkout);

        // ---------------- OSMDROID MAP ----------------
        Configuration.getInstance().setUserAgentValue(getPackageName());
        map = findViewById(R.id.map);
        map.setMultiTouchControls(true);
        map.getController().setZoom(12.0);
        GeoPoint startPoint = new GeoPoint(24.8607, 67.0011); // Karachi
        map.getController().setCenter(startPoint);

        // ---------------- FIREBASE ----------------
        mAuth = FirebaseAuth.getInstance();
        currentUser = mAuth.getCurrentUser();
        db = FirebaseFirestore.getInstance();

        recyclerView = findViewById(R.id.checkoutRecyclerView);
        tvTotal = findViewById(R.id.tvTotal);
        etName = findViewById(R.id.etName);
        etPhone = findViewById(R.id.etPhone);
        etAddress = findViewById(R.id.etAddress);
        etCity = findViewById(R.id.etCity);
        etCountry = findViewById(R.id.etCountry);
        tvPaymentInfo = findViewById(R.id.tvPaymentInfo);
        btnPlaceOrder = findViewById(R.id.btnPlaceOrder);

        tvPaymentInfo.setText("COD is available only");

        cartList = CartManager.cartList;

        adapter = new CartAdapter(cartList, this);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);

        if (currentUser != null) {
            etName.setText(currentUser.getDisplayName());
            etPhone.setText(currentUser.getPhoneNumber());
        }

        updateTotal();

        btnPlaceOrder.setOnClickListener(v -> {
            if (cartList.isEmpty()) {
                Toast.makeText(this, "Cart is empty!", Toast.LENGTH_SHORT).show();
                return;
            }
            saveOrderToFirestore();
        });
    }

    private void saveOrderToFirestore() {
        if (currentUser == null) {
            Toast.makeText(this,"User not logged in!",Toast.LENGTH_SHORT).show();
            return;
        }

        String orderId = "ORD-" + System.currentTimeMillis();
        String currentDate = new SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.getDefault())
                .format(new Date());

        Map<String, Object> orderData = new HashMap<>();
        orderData.put("orderId", orderId);
        orderData.put("name", etName.getText().toString().trim());
        orderData.put("phone", etPhone.getText().toString().trim());
        orderData.put("address", etAddress.getText().toString().trim());
        orderData.put("city", etCity.getText().toString().trim());
        orderData.put("country", etCountry.getText().toString().trim());
        orderData.put("total", calculateTotal());
        orderData.put("date", currentDate);

        List<Map<String, Object>> itemsList = new ArrayList<>();
        for (CartItem item : cartList) {
            Map<String, Object> itemMap = new HashMap<>();
            itemMap.put("name", item.getName());
            itemMap.put("price", item.getPrice());
            itemMap.put("quantity", item.getQuantity());
            itemsList.add(itemMap);
        }
        orderData.put("items", itemsList);

        db.collection("users")
                .document(currentUser.getUid())
                .collection("orders")
                .document(orderId)
                .set(orderData)
                .addOnSuccessListener(aVoid -> showOrderConfirmation())
                .addOnFailureListener(e -> {
                    Toast.makeText(this, "Failed to place order: " + e.getMessage(), Toast.LENGTH_LONG).show();
                e.printStackTrace();
                });
    }

    private void showOrderConfirmation() {
        new AlertDialog.Builder(this)
                .setTitle("Order Placed")
                .setMessage("Your order has been placed successfully!")
                .setCancelable(false)
                .setPositiveButton("Continue Shopping", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        CartManager.cartList.clear(); // Clear cart
                        Intent intent = new Intent(CheckoutActivity.this, MainActivity.class);
                        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
                        startActivity(intent);
                        finish();
                    }
                })
                .show();
    }

    @Override
    public void onCartUpdated() {
        updateTotal();
    }

    private void updateTotal() {
        int productTotal = 0;
        for (CartItem item : cartList) {
            productTotal += item.getPrice() * item.getQuantity();
        }
        int grandTotal = productTotal + shippingCost;
        tvTotal.setText("Total (incl. shipping PKR " + shippingCost + "): PKR " + grandTotal);
    }

    private int calculateTotal() {
        int total = 0;
        for (CartItem item : cartList) {
            total += item.getPrice() * item.getQuantity();
        }
        return total + shippingCost;
    }
}