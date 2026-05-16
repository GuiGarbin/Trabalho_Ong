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
import com.example.trabalho_dois.user.CreateProfileActivity;
import com.example.trabalho_dois.user.LoginActivity;
import com.example.trabalho_dois.user.User;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

public class MainActivity extends AppCompatActivity {
    private Button doLogin;
    private Button createProfile;
    ActivityResultLauncher<Intent> launcher;
    @Override
    protected void onCreate(Bundle instancedSaved){
        super.onCreate(instancedSaved);
        setContentView(R.layout.main_activity);
        initializeLauncher();
        config();
        //test();
    }

    private void test() {
        new Thread(() -> {
            DataBase.getInstance(this).userDao().deleteAll();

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

            User userTest = new User("gui", 1, "gui@gui", passwordHashed);
            DataBase.getInstance(this).userDao().insert(userTest);

            runOnUiThread(() -> {
                Intent intent = new Intent(this, LoginActivity.class);
                startActivity(intent);
            });
        }).start();
    }

    private void config(){
        configButton();
    }

    private void configButton(){
        doLogin = findViewById(R.id.button_have_login);
        doLogin.setOnClickListener(v-> {
            Intent intent = new Intent(this, LoginActivity.class);
            intent.putExtra("type", "login");
            launcher.launch(intent);
        });

        createProfile = findViewById(R.id.button_create_profile);
        createProfile.setOnClickListener(v-> {
            Intent intent = new Intent(this, CreateProfileActivity.class);
            intent.putExtra("type", "create");
            launcher.launch(intent);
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
