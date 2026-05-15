package com.example.trabalho_dois;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;

import com.example.trabalho_dois.admin.AdminActivity;
import com.example.trabalho_dois.donnor.DonnorActive;
import com.example.trabalho_dois.repository.DataBase;
import com.example.trabalho_dois.user.LoginActivity;
import com.example.trabalho_dois.user.User;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

public class MainActivity extends AppCompatActivity {
    private Button adminButton;
    private Button donnorButton;
    private Button beneficiaryButton;
    ActivityResultLauncher<Intent> launcher;
    @Override
    protected void onCreate(Bundle instancedSaved){
        super.onCreate(instancedSaved);
        setContentView(R.layout.main_activity);
        initializeLauncher();
        config();
        test();
    }

    private void test() {
        new Thread(() -> {
            // 1. Limpa todos os usuários antigos para evitar conflitos de Hash
            DataBase.getInstance(this).userDao().deleteAll();

            // 2. Define a senha de teste e gera o Hash SHA-256
            String senhaTeste = "12345";
            String passwordHashed = "";

            try {
                MessageDigest digest = MessageDigest.getInstance("SHA-256");
                byte[] hash = digest.digest(senhaTeste.getBytes(StandardCharsets.UTF_8));
                StringBuilder hexString = new StringBuilder();
                for (byte b : hash) { hexString.append(String.format("%02x", b)); }
                passwordHashed = hexString.toString();
            } catch (NoSuchAlgorithmException e) {
                e.printStackTrace();
            }

            // 3. Cria o usuário Guilherme como ADMIN (role 1) com a senha HASHEADA
            User userTest = new User("gui", 1, "gui@gui", passwordHashed);
            DataBase.getInstance(this).userDao().insert(userTest);

            // 4. Volta para a Main Thread para abrir a LoginActivity
            runOnUiThread(() -> {
                Intent intent = new Intent(this, LoginActivity.class);
                startActivity(intent); // Use startActivity se não precisar de retorno específico
            });
        }).start();
    }

    private void config(){
        configButton();
    }

    private void configButton(){
        adminButton = findViewById(R.id.admin_profile);
        adminButton.setOnClickListener(v-> {
            Intent intent = new Intent(this, AdminActivity.class);
            launcher.launch(intent);
        });

        donnorButton = findViewById(R.id.donor_profile);
        donnorButton.setOnClickListener(v-> {
            Intent intent = new Intent(this, DonnorActive.class);
            launcher.launch(intent);
        });

        beneficiaryButton = findViewById(R.id.beneficiary_profile);
        beneficiaryButton.setOnClickListener(v-> {

        });
    }

    private void initializeLauncher(){
        launcher = registerForActivityResult(
                new ActivityResultContracts.StartActivityForResult(),
                result-> {
                    if(result.getResultCode()== MainActivity.RESULT_OK){

                    }
                }
        );
    }
}
