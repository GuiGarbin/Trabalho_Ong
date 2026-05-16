package com.example.trabalho_dois.donnor.donation;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;

import com.example.trabalho_dois.R;
import com.example.trabalho_dois.repository.DataBase;

public class AddDonation extends AppCompatActivity {
    private EditText name;
    private EditText quantity;
    private Button buttonSave;

    @Override
    protected void onCreate(Bundle savedInstance){
        super.onCreate(savedInstance);
        setContentView(R.layout.activity_add_donation);
        configs();
    }

    private void configs(){
        name = findViewById(R.id.add_name_donation);
        quantity = findViewById(R.id.add_quantity_donation);
        configButton();
    }

    private void configButton(){
        buttonSave = findViewById(R.id.button_save_donation);
        buttonSave.setOnClickListener(v->{
            new Thread(this::saveDonation);
            setResult(RESULT_OK);
            finish();
        });
    }

    private void saveDonation(){
        String nameS = name.getText().toString().trim();
        String quantityS = quantity.getText().toString().trim();
        int quan = Integer.parseInt(quantityS);
        DataBase.getInstance(this).donationDAO().insert(new Donation(nameS, quan));
    }
}
