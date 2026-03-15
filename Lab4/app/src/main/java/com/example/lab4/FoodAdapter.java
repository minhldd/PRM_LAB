package com.example.lab4;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.ArrayList;

public class FoodAdapter extends BaseAdapter {

    private Context context;
    private ArrayList<Food> list;
    private int selectedIndex = -1;

    public FoodAdapter(Context context, ArrayList<Food> list) {
        this.context = context;
        this.list = list;
    }

    public void setSelectedIndex(int index) {
        selectedIndex = index;
        notifyDataSetChanged();
    }

    public Food getSelectedFood() {
        if (selectedIndex >= 0) return list.get(selectedIndex);
        return null;
    }

    @Override
    public int getCount() {
        return list.size();
    }

    @Override
    public Object getItem(int position) {
        return list.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {

        if (convertView == null) {
            convertView = LayoutInflater.from(context)
                    .inflate(R.layout.item_food, parent, false);
        }

        ImageView img = convertView.findViewById(R.id.imgFood);
        TextView name = convertView.findViewById(R.id.txtName);
        TextView desc = convertView.findViewById(R.id.txtDesc);
        TextView price = convertView.findViewById(R.id.txtPrice);

        Food f = list.get(position);

        img.setImageResource(f.getImage());
        name.setText(f.getName());
        desc.setText(f.getDesc());
        price.setText(f.getPrice() + " VND");

        // highlight item được chọn
        if (position == selectedIndex)
            convertView.setBackgroundColor(0xFFE1BEE7);
        else
            convertView.setBackgroundColor(0x00000000);

        return convertView;
    }
}
