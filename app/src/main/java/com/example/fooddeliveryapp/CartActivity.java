package com.example.fooddeliveryapp;

import android.os.Bundle;
import android.widget.*;

import androidx.appcompat.app.AppCompatActivity;

import com.example.fooddeliveryapp.models.Food;

import java.util.ArrayList;

public class CartActivity extends AppCompatActivity {

    ListView listView;
    TextView totalText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cart);

        listView = findViewById(R.id.cartList);
        totalText = findViewById(R.id.totalPrice);

        ArrayList<String> items = new ArrayList<>();
        int total = 0;

        for (Food food : CartManager.cartList) {
            items.add(food.getName() + " - ₹" + food.getPrice());
            total += food.getPrice();
        }

        listView.setAdapter(new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, items));
        totalText.setText("Total: ₹" + total);
    }
}