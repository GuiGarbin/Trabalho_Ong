package com.example.trabalho_dois;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;

import com.example.trabalho_dois.admin.AdminActivity;
import com.example.trabalho_dois.donnor.DonnorActive;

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
