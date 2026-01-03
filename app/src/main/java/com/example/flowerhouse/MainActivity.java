package com.example.flowerhouse;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

public class MainActivity extends AppCompatActivity {

    Button btnCart, btnOrders;

    CardView cardBouquet1, cardBouquet2, cardBouquet3, cardBouquet4, cardBouquet5,
            cardBouquet6, cardBouquet7, cardBouquet8, cardBouquet9, cardBouquet10;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Footer buttons
        btnCart = findViewById(R.id.btnCart);
        btnOrders = findViewById(R.id.btnOrders);

        // Bouquet cards
        cardBouquet1 = findViewById(R.id.cardBouquet1);
        cardBouquet2 = findViewById(R.id.cardBouquet2);
        cardBouquet3 = findViewById(R.id.cardBouquet3);
        cardBouquet4 = findViewById(R.id.cardBouquet4);
        cardBouquet5 = findViewById(R.id.cardBouquet5);
        cardBouquet6 = findViewById(R.id.cardBouquet6);
        cardBouquet7 = findViewById(R.id.cardBouquet7);
        cardBouquet8 = findViewById(R.id.cardBouquet8);
        cardBouquet9 = findViewById(R.id.cardBouquet9);
        cardBouquet10 = findViewById(R.id.cardBouquet10);

        // Footer buttons click
        btnCart.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, CartActivity.class)));

        btnOrders.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, OrdersActivity.class)));

        // Bouquet clicks (ALL 10)
        openBouquet(cardBouquet1, "Bouquet style1", "Fragrant, high-quality flowers.", 1200, R.drawable.bouquet1);
        openBouquet(cardBouquet2, "Bouquet style2", "Fragrant, high-quality flowers.", 1500, R.drawable.bouquet2);
        openBouquet(cardBouquet3, "Bouquet style3", "Fragrant, high-quality flowers.", 1300, R.drawable.bouquet3);
        openBouquet(cardBouquet4, "Bouquet style4", "Fragrant, high-quality flowers.", 2000, R.drawable.bouquet4);
        openBouquet(cardBouquet5, "Bouquet style5", "Fragrant, high-quality flowers.", 1400, R.drawable.bouquet5);
        openBouquet(cardBouquet6, "Bouquet style6", "Fragrant, high-quality flowers.", 1100, R.drawable.bouquet6);
        openBouquet(cardBouquet7, "Bouquet style7", "Fragrant, high-quality flowers.", 1800, R.drawable.bouquet7);
        openBouquet(cardBouquet8, "Bouquet style8", "Fragrant, high-quality flowers.", 1250, R.drawable.bouquet8);
        openBouquet(cardBouquet9, "Bouquet style9", "Fragrant, high-quality flowers.", 1700, R.drawable.bouquet9);
        openBouquet(cardBouquet10, "Bouquet style10", "Fragrant, high-quality flowers.", 2200, R.drawable.bouquet10);
    }

    private void openBouquet(CardView card, String name, String desc,
                             int price, int image) {

        card.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, BouquetDetailActivity.class);
            intent.putExtra("name", name);
            intent.putExtra("desc", desc); // key matches BouquetDetailActivity
            intent.putExtra("price", price); // send price as int
            intent.putExtra("image", image);
            startActivity(intent);
        });
    }
}