package com.example.trabalho_dois;

import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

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
    private final ActivityResultLauncher<String> requestPermission =
            registerForActivityResult(new ActivityResultContracts.RequestPermission(), isGranted-> {
                if(isGranted) {
                    Log.d("FCM_TESTE", "o usuario permitiu");
                } else {
                    Log.d("FCM_TESTE", "o usuario n permitiu");
                }
            });

    @Override
    protected void onCreate(Bundle instancedSaved){
        super.onCreate(instancedSaved);
        setContentView(R.layout.main_activity);
        askPermition();
        initializeLauncher();
        config();
        //test();
    }

    private void askPermition(){
        if(Build.VERSION.SDK_INT>=Build.VERSION_CODES.TIRAMISU){
            if (ContextCompat.checkSelfPermission(this, Manifest.permission.POST_NOTIFICATIONS) ==
                    PackageManager.PERMISSION_GRANTED) {
            } else {
                requestPermission.launch(Manifest.permission.POST_NOTIFICATIONS);
            }
        }
    }

    private void test() {
        new Thread(() -> {
            DataBase.getInstance(this).userDao().deleteAll();

            String senhaTeste = "admin";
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

            User userTest = new User("gui", 1, "admin", passwordHashed);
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
