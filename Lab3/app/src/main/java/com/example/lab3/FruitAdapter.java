package com.example.lab3;

import android.content.Context;
import android.graphics.Color;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.List;

public class FruitAdapter extends BaseAdapter {

    private Context context;
    private List<Fruit> list;
    private int selectedIndex = -1;

    public FruitAdapter(Context context, List<Fruit> list) {
        this.context = context;
        this.list = list;
    }

    public void setSelectedIndex(int index) {
        selectedIndex = index;
        notifyDataSetChanged();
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
                    .inflate(R.layout.item_fruit, parent, false);
        }

        ImageView img = convertView.findViewById(R.id.imgFruit);
        TextView title = convertView.findViewById(R.id.txtTitle);
        TextView desc = convertView.findViewById(R.id.txtDesc);

        Fruit fruit = list.get(position);

        // Kiểm tra hiển thị ảnh từ Uri hoặc Resource
        if (fruit.getImageUri() != null) {
            img.setImageURI(Uri.parse(fruit.getImageUri()));
        } else {
            img.setImageResource(fruit.getImage());
        }

        title.setText(fruit.getTitle());
        desc.setText(fruit.getDesc());

        if (position == selectedIndex) {
            convertView.setBackgroundColor(Color.parseColor("#E0E0E0"));
        } else {
            convertView.setBackgroundColor(Color.TRANSPARENT);
        }

        return convertView;
    }
}
