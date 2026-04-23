package com.example.fooddeliveryapp.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.*;

import com.example.fooddeliveryapp.CartManager;
import com.example.fooddeliveryapp.R;
import com.example.fooddeliveryapp.models.Food;

import java.util.ArrayList;

public class FoodAdapter extends BaseAdapter {

    Context context;
    ArrayList<Food> foodList;

    public FoodAdapter(Context context, ArrayList<Food> foodList) {
        this.context = context;
        this.foodList = foodList;
    }

    @Override
    public int getCount() {
        return foodList.size();
    }

    @Override
    public Object getItem(int i) {
        return foodList.get(i);
    }

    @Override
    public long getItemId(int i) {
        return i;
    }

    @Override
    public View getView(int i, View view, ViewGroup parent) {

        if (view == null) {
            view = LayoutInflater.from(context).inflate(R.layout.item_food, parent, false);
        }

        TextView name = view.findViewById(R.id.foodName);
        TextView price = view.findViewById(R.id.foodPrice);
        Button addBtn = view.findViewById(R.id.addBtn);

        Food food = foodList.get(i);

        name.setText(food.getName());
        price.setText("₹" + food.getPrice());

        addBtn.setOnClickListener(v -> {
            CartManager.cartList.add(food);
            Toast.makeText(context, "Added to cart", Toast.LENGTH_SHORT).show();
        });

        return view;
    }
}