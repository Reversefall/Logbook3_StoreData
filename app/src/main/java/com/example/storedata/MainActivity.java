package com.example.storedata;

import android.content.Intent;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private ImageView imgAvatar;
    private EditText edtName, edtDob, edtEmail;
    private Button btnSave, btnView;

    private TypedArray avatarSet;
    private int selectedAvatar;
    private DatabaseHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        initViews();
        initDatabase();
        initAvatar();
        setupListeners();
    }

    private void initViews() {
        imgAvatar = findViewById(R.id.imageView);
        edtName = findViewById(R.id.edtName);
        edtDob = findViewById(R.id.edtDob);
        edtEmail = findViewById(R.id.edtEmail);
        btnSave = findViewById(R.id.btnSave);
        btnView = findViewById(R.id.btnView);
    }

    private void initDatabase() {
        db = new DatabaseHelper(this);
    }

    private void initAvatar() {
        avatarSet = getResources().obtainTypedArray(R.array.avatarSet);
        selectedAvatar = avatarSet.getResourceId(0, -1);
        imgAvatar.setImageResource(selectedAvatar);
    }

    private void setupListeners() {
        imgAvatar.setOnClickListener(v -> showAvatarDialog());
        btnSave.setOnClickListener(v -> saveContact());
        btnView.setOnClickListener(v -> openContactList());
    }

    private void showAvatarDialog() {
        String[] options = {"Avatar 1", "Avatar 2", "Avatar 3", "Avatar 4"};
        new AlertDialog.Builder(this)
                .setTitle("Choose Avatar")
                .setItems(options, (dialog, which) -> {
                    selectedAvatar = avatarSet.getResourceId(which, -1);
                    imgAvatar.setImageResource(selectedAvatar);
                })
                .show();
    }
    private void saveContact() {
        String name = edtName.getText().toString().trim();
        String dob = edtDob.getText().toString().trim();
        String email = edtEmail.getText().toString().trim();

        if (!name.isEmpty() && !dob.isEmpty() && !email.isEmpty()) {
            db.insertContact(name, dob, email, selectedAvatar);
            clearInputFields();
        }
    }

    private void openContactList() {
        startActivity(new Intent(this, ContactListActivity.class));
    }

    private void clearInputFields() {
        edtName.setText("");
        edtDob.setText("");
        edtEmail.setText("");
    }
}
