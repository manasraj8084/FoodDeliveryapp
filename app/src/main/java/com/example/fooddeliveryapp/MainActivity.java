package com.example.fooddeliveryapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.fooddeliveryapp.adapters.FoodAdapter;
import com.example.fooddeliveryapp.models.Food;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    ListView listView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        listView = findViewById(R.id.foodList);

        ArrayList<Food> list = new ArrayList<>();
        list.add(new Food("Burger", 120));
        list.add(new Food("Pizza", 250));
        list.add(new Food("Pasta", 180));
        list.add(new Food("Sandwich", 100));

        FoodAdapter adapter = new FoodAdapter(this, list);
        listView.setAdapter(adapter);
    }

    public void openCart(View view) {
        startActivity(new Intent(this, CartActivity.class));
    }
}