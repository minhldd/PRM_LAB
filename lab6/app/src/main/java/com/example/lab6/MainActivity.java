package com.example.lab6;

import android.graphics.Color;
import android.os.Bundle;
import android.view.ContextMenu;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.PopupMenu;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

public class MainActivity extends AppCompatActivity {

    private LinearLayout mainLayout;
    private Button popupButton;
    private Button contextButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        mainLayout = findViewById(R.id.main);
        popupButton = findViewById(R.id.btnPopupMenu);
        contextButton = findViewById(R.id.btnContextMenu);

        popupButton.setOnClickListener(this::showPopupMenu);
        registerForContextMenu(contextButton);
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.option_menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        String itemName = item.getTitle().toString();
        Toast.makeText(this, getString(R.string.toast_selected_item, itemName), Toast.LENGTH_SHORT).show();
        return true;
    }

    private void showPopupMenu(View anchor) {
        PopupMenu popupMenu = new PopupMenu(this, anchor);
        MenuInflater inflater = popupMenu.getMenuInflater();
        inflater.inflate(R.menu.menu_popup, popupMenu.getMenu());

        popupMenu.setOnMenuItemClickListener(item -> {
            popupButton.setText(item.getTitle());
            return true;
        });

        popupMenu.show();
    }

    @Override
    public void onCreateContextMenu(ContextMenu menu, View v, ContextMenu.ContextMenuInfo menuInfo) {
        super.onCreateContextMenu(menu, v, menuInfo);
        if (v.getId() == R.id.btnContextMenu) {
            menu.setHeaderTitle(R.string.context_menu_title);
            getMenuInflater().inflate(R.menu.context_menu, menu);
        }
    }

    @Override
    public boolean onContextItemSelected(MenuItem item) {
        int color = Color.WHITE;

        if (item.getItemId() == R.id.color_red) {
            color = Color.parseColor("#F28B82");
        } else if (item.getItemId() == R.id.color_green) {
            color = Color.parseColor("#CCFF90");
        } else if (item.getItemId() == R.id.color_blue) {
            color = Color.parseColor("#AECBFA");
        } else if (item.getItemId() == R.id.color_yellow) {
            color = Color.parseColor("#FFF475");
        } else {
            return super.onContextItemSelected(item);
        }

        mainLayout.setBackgroundColor(color);
        return true;
    }
}
