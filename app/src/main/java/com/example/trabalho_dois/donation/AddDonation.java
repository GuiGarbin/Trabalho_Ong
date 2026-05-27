package com.example.trabalho_dois.donation;

import android.content.Intent;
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
    private Donation donation;
    private Donation editDonation;

    @Override
    protected void onCreate(Bundle savedInstance){
        super.onCreate(savedInstance);
        setContentView(R.layout.activity_add_donation);
        configs();
    }

    private void configs(){
        name = findViewById(R.id.add_name_donation);
        quantity = findViewById(R.id.add_quantity_donation);
        donation = (Donation) getIntent().getSerializableExtra("NOVO_ITEM");
        editDonation = (Donation) getIntent().getSerializableExtra("OBJETO_PARA_EDITAR");
        if(editDonation!=null){
            name.setText(editDonation.getName());
            quantity.setText(String.valueOf(editDonation.getQuantity()));
        }
        configButton();
    }

    private void configButton(){
        buttonSave = findViewById(R.id.button_save_donation);
        buttonSave.setOnClickListener(v->{
            if(checkInfo()){
                saveDonation();
            }
        });
    }

    private void saveDonation(){
        String nameS = name.getText().toString().trim();
        String quantityS = quantity.getText().toString().trim();
        int quan = Integer.parseInt(quantityS);
        if(donation!=null){
            donation.setName(nameS);
            donation.setQuantity(quan);
            Intent intent = new Intent();
            intent.putExtra("ITEM_DEVOLVIDO", donation);
            runOnUiThread(()-> {
                setResult(RESULT_OK, intent);
                finish();
            });
            return;
        } else if(editDonation!=null){
            editDonation.setName(nameS);
            editDonation.setQuantity(quan);
            new Thread(()->{
                DataBase.getInstance(this).donationDAO().update(editDonation);
                runOnUiThread(this::finish);
            }).start();
            return;
        }
        new Thread(()-> {
            DataBase.getInstance(this).donationDAO().insert(new Donation(nameS, quan));
            runOnUiThread(()-> {
                setResult(RESULT_OK);
                finish();
            });
        }).start();
    }

    private boolean checkInfo(){
        String nameS = name.getText().toString().trim();
        String quantityS = quantity.getText().toString().trim();
        if(nameS.isEmpty()){
            return false;
        } else if(quantityS.isEmpty()){
            return false;
        }

        return true;
    }
}
