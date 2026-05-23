package com.example.trabalho_dois.user;

import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.trabalho_dois.R;
import com.example.trabalho_dois.donnor.Donnor;
import com.example.trabalho_dois.families.Families;
import com.example.trabalho_dois.repository.DataBase;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;

public class CreateProfileActivity extends AppCompatActivity {
    private EditText nameEditText;
    private EditText emailEditText;
    private EditText passwordEditText;
    private CheckBox donnorCheckbox;
    private CheckBox beneficiaryCheckbox;
    private Button buttonCreateAccount;

    @Override
    protected void onCreate(Bundle savedInstance) {
        super.onCreate(savedInstance);
        setContentView(R.layout.create_account_activity);
        configs();
    }

    private void configs() {
        nameEditText = findViewById(R.id.edit_text_create_name);
        emailEditText = findViewById(R.id.edit_text_create_email);
        passwordEditText = findViewById(R.id.edit_text_create_password);
        donnorCheckbox = findViewById(R.id.checkbox_donnor);
        beneficiaryCheckbox = findViewById(R.id.checkbox_beneficiary);

        donnorCheckbox.setOnClickListener(v -> {
            if (beneficiaryCheckbox.isChecked()) {
                beneficiaryCheckbox.setChecked(false);
                Toast.makeText(this, "So pode selecionar um tipo de perfil", Toast.LENGTH_SHORT).show();
            }
        });
        beneficiaryCheckbox.setOnClickListener(v -> {
            if (donnorCheckbox.isChecked()) {
                donnorCheckbox.setChecked(false);
                Toast.makeText(this, "So pode selecionar um tipo de perfil", Toast.LENGTH_SHORT).show();
            }
        });
        configButton();
    }

    private void configButton() {
        buttonCreateAccount = findViewById(R.id.button_save_profile);
        buttonCreateAccount.setOnClickListener(v -> {
            if (checkInfo()) {
                saveProfile();
            }
        });
    }

    private void saveProfile() {
        String name = nameEditText.getText().toString().trim();
        String email = emailEditText.getText().toString().trim();
        String password = passwordEditText.getText().toString().trim();

        boolean isDonner = donnorCheckbox.isChecked();
        boolean isBeneficiary = beneficiaryCheckbox.isChecked();
        int role = isDonner ? 2 : (isBeneficiary ? 3 : 0);

        new Thread(() -> {
            String passwordHashed = generateHash(password);
            int ownerId = 0;

            try {
                if (isDonner) {
                    Donnor donnor = new Donnor(name);
                    ownerId = (int) DataBase.getInstance(this).donnorDAO().insert(donnor);
                } else if (isBeneficiary) {
                    Families families = new Families(name, new ArrayList<>());
                    ownerId = (int) DataBase.getInstance(this).familiesDAO().insert(families);
                }

                User user = new User(ownerId, name, role, email, passwordHashed);
                DataBase.getInstance(this).userDao().insert(user);

                runOnUiThread(() -> {
                    Toast.makeText(this, "Perfil criado com sucesso!", Toast.LENGTH_SHORT).show();
                    finish();
                });
            } catch (Exception e) {
                Log.e("DATABASE_ERROR", "Error saving profile", e);
                runOnUiThread(() -> Toast.makeText(this, "Erro ao salvar perfil", Toast.LENGTH_SHORT).show());
            }
        }).start();
    }

    private String generateHash(String password) {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] hash = digest.digest(password.getBytes(StandardCharsets.UTF_8));
            StringBuilder hexString = new StringBuilder();
            for (byte b : hash) {
                hexString.append(String.format("%02x", b));
            }
            return hexString.toString();
        } catch (NoSuchAlgorithmException e) {
            e.printStackTrace();
            return "";
        }
    }

    private boolean checkInfo() {
        String name = nameEditText.getText().toString().trim();
        if (name.isEmpty()) {
            nameEditText.setError("Esse campo precisa estar preenchido");
            nameEditText.requestFocus();
            return false;
        }
        String email = emailEditText.getText().toString().trim();
        if (email.isEmpty()) {
            emailEditText.setError("Esse campo precisa estar preenchido");
            emailEditText.requestFocus();
            return false;
        }
        String password = passwordEditText.getText().toString().trim();
        if (password.isEmpty()) {
            passwordEditText.setError("Esse campo precisa estar preenchido");
            passwordEditText.requestFocus();
            return false;
        }
        if (!donnorCheckbox.isChecked() && !beneficiaryCheckbox.isChecked()) {
            Toast.makeText(this, "Você precisa selecionar um tipo de perfil", Toast.LENGTH_SHORT).show();
            return false;
        }
        return true;
    }
}
