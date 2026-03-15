package com.example.lab10;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.lab10.adapter.PersonAdapter;
import com.example.lab10.data.AppDatabase;
import com.example.lab10.data.Person;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class MainActivity extends AppCompatActivity implements PersonAdapter.PersonActionListener {

    private AppDatabase database;
    private PersonAdapter adapter;
    private TextView txtEmpty;
    private final ExecutorService executor = Executors.newSingleThreadExecutor();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Toolbar toolbar = findViewById(R.id.toolbar);
        toolbar.setTitle(R.string.title_people);
        setSupportActionBar(toolbar);

        database = AppDatabase.getInstance(this);
        txtEmpty = findViewById(R.id.txtEmpty);

        RecyclerView rvPerson = findViewById(R.id.rvPerson);
        rvPerson.setLayoutManager(new LinearLayoutManager(this));
        adapter = new PersonAdapter(this, this);
        rvPerson.setAdapter(adapter);

        FloatingActionButton fabAdd = findViewById(R.id.fabAdd);
        fabAdd.setOnClickListener(v -> {
            Intent intent = new Intent(this, EditPersonActivity.class);
            startActivity(intent);
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadPeople();
    }

    private void loadPeople() {
        executor.execute(() -> {
            List<Person> people = database.personDao().getAll();
            runOnUiThread(() -> {
                adapter.setPeople(people);
                txtEmpty.setVisibility(people.isEmpty() ? View.VISIBLE : View.GONE);
            });
        });
    }

    @Override
    public void onEdit(Person person) {
        Intent intent = new Intent(this, EditPersonActivity.class);
        intent.putExtra(EditPersonActivity.EXTRA_PERSON_ID, person.getUid());
        startActivity(intent);
    }

    @Override
    public void onDelete(Person person) {
        new AlertDialog.Builder(this)
                .setTitle(R.string.delete_person)
                .setMessage(R.string.delete_person_message)
                .setPositiveButton(R.string.delete_person, (dialog, which) -> executor.execute(() -> {
                    database.personDao().delete(person);
                    runOnUiThread(this::loadPeople);
                }))
                .setNegativeButton(android.R.string.cancel, (dialog, which) -> dialog.dismiss())
                .show();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        executor.shutdown();
    }
}
