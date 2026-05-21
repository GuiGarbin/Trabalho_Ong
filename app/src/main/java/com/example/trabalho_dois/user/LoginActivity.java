package com.example.trabalho_dois.user;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.trabalho_dois.R;
import com.example.trabalho_dois.admin.AdminActivity;
import com.example.trabalho_dois.beneficiary.BeneficiaryActivity;
import com.example.trabalho_dois.donnor.DonnorActive;
import com.example.trabalho_dois.repository.DataBase;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

public class LoginActivity extends AppCompatActivity {
    private EditText email;
    private EditText password;
    private Button login;

    @Override
    protected void onCreate(Bundle savedInstance) {
        super.onCreate(savedInstance);
        setContentView(R.layout.login_activity);
        configs();
    }

    private void configs() {
        email = findViewById(R.id.edit_text_email);
        password = findViewById(R.id.edit_text_senha);
        login = findViewById(R.id.button_login);
        login.setOnClickListener(v -> log());
    }


    private void log() {
        String inputEmail = email.getText().toString().trim();
        String rawPassword = password.getText().toString().trim();

        if (inputEmail.isEmpty()) {
            email.setError("Campo obrigatório");
            return;
        }
        if (rawPassword.isEmpty()) {
            password.setError("Campo obrigatório");
            return;
        }

        MessageDigest digest;
        try {
            digest = MessageDigest.getInstance("SHA-256");
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException(e);
        }
        byte[] hash = digest.digest(rawPassword.getBytes(StandardCharsets.UTF_8));
        StringBuilder hexString = new StringBuilder();
        for (byte b : hash) {
            hexString.append(String.format("%02x", b));
        }

        new Thread(() -> {
            User user = DataBase.getInstance(this).userDao().login(inputEmail, hexString.toString());
            runOnUiThread(() -> checkLogin(user));
        }).start();
    }

    private void checkLogin(User user) {
        if (user != null) {
            Intent intent;

            switch (user.getRole()) {
                case 1:
                    intent = new Intent(this, AdminActivity.class);
                    break;
                case 2:
                    intent = new Intent(this, DonnorActive.class);
                    break;
                case 3:
                    intent = new Intent(this, BeneficiaryActivity.class);
                    intent.putExtra("id", user.getId());
                    break;
                default:
                    Toast.makeText(this, "Perfil de acesso inválido", Toast.LENGTH_SHORT).show();
                    return;
            }
            intent.putExtra("name", user.getName());
            startActivity(intent);
            finish();
        } else {
            Toast.makeText(this, "E-mail ou senha incorretos", Toast.LENGTH_LONG).show();
            password.setText("");
        }
    }
}
