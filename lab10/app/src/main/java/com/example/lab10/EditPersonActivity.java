package com.example.lab10;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import com.example.lab10.data.AppDatabase;
import com.example.lab10.data.Person;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class EditPersonActivity extends AppCompatActivity {
    public static final String EXTRA_PERSON_ID = "extra_person_id";

    private EditText etFirstName;
    private EditText etLastName;
    private AppDatabase database;
    private final ExecutorService executor = Executors.newSingleThreadExecutor();
    private int personId = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit_person);

        Toolbar toolbar = findViewById(R.id.toolbarEdit);
        toolbar.setTitle(R.string.title_edit_person);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        database = AppDatabase.getInstance(this);
        etFirstName = findViewById(R.id.etFirstName);
        etLastName = findViewById(R.id.etLastName);
        Button btnSave = findViewById(R.id.btnSave);

        if (getIntent() != null) {
            personId = getIntent().getIntExtra(EXTRA_PERSON_ID, -1);
        }

        if (personId != -1) {
            loadPerson(personId);
        }

        btnSave.setOnClickListener(v -> onSaveButtonClicked());
    }

    private void loadPerson(int id) {
        executor.execute(() -> {
            Person person = database.personDao().findById(id);
            if (person == null) {
                return;
            }
            runOnUiThread(() -> {
                etFirstName.setText(person.getFirstName());
                etLastName.setText(person.getLastName());
            });
        });
    }

    private void onSaveButtonClicked() {
        String firstName = etFirstName.getText().toString().trim();
        String lastName = etLastName.getText().toString().trim();

        if (firstName.isEmpty() || lastName.isEmpty()) {
            Toast.makeText(this, R.string.validation_required, Toast.LENGTH_SHORT).show();
            return;
        }

        executor.execute(() -> {
            if (personId == -1) {
                database.personDao().insert(new Person(firstName, lastName));
            } else {
                Person person = new Person(firstName, lastName);
                person.setUid(personId);
                database.personDao().update(person);
            }
            runOnUiThread(this::finish);
        });
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        executor.shutdown();
    }
}
