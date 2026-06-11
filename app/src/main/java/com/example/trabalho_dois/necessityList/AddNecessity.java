package com.example.trabalho_dois.necessityList;

import android.app.DatePickerDialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.trabalho_dois.R;
import com.example.trabalho_dois.repository.DataBase;

import java.util.Calendar;
import java.util.Date;

public class AddNecessity extends AppCompatActivity {
    private Button buttonSave;
    private EditText necessityName;
    private EditText urgencyLevel;
    private EditText quantityEditText;
    private EditText deadlineEditText;
    private String userType;
    private int quantity;
    private Necessity editNecessity;
    private Necessity newNecessity;
    @Override
    protected void onCreate(Bundle savedIntence){
        super.onCreate(savedIntence);
        setContentView(R.layout.activity_add_necessity);
        configs();
    }

    private void configs(){
        configButton();
        editNecessity = (Necessity) getIntent().getSerializableExtra("OBJETO_PARA_EDITAR");
        newNecessity = (Necessity) getIntent().getSerializableExtra("NOVO_ITEM");
        necessityName = findViewById(R.id.edit_text_add_necessity);
        urgencyLevel = findViewById(R.id.edit_text_add_urgency_level);
        quantityEditText = findViewById(R.id.edit_text_add_quantity);
        deadlineEditText = findViewById(R.id.edit_text_deadline);
        deadlineEditText.setOnClickListener(V-> {
            Calendar cal = Calendar.getInstance();
            new DatePickerDialog(this, (view, year, month, day) -> {
                String dataFormat = String.format("%02d/%02d/%d", day, month+1, year);
                deadlineEditText.setText(dataFormat);
            }, cal.get(Calendar.YEAR), cal.get(Calendar.MONTH), cal.get(Calendar.DAY_OF_MONTH)).show();
        });
        userType = getIntent().getStringExtra("USER");
        if(userType==null){
            userType = "admin";
        }
        if(userType.equals("family")){
            buttonSave.setText("Realizar Solicitacao");
            urgencyLevel.setVisibility(View.GONE);
        }
        if(editNecessity!=null){
            necessityName.setText(editNecessity.getName());
            urgencyLevel.setText(String.valueOf(editNecessity.getUrgencyLevel()));
            quantityEditText.setText(String.valueOf(editNecessity.getQuantity()));
            buttonSave.setText("Salvar edicao");
        }
    }

    private void configButton(){
        buttonSave = findViewById(R.id.button_save_necessity);
        buttonSave.setOnClickListener(v-> {
            if(checkInfo()){
                saveNecessity();
            }
        });
    }

    private void saveNecessity(){
        new Thread(()-> {
            String name = necessityName.getText().toString();
            int urgency = 0;
            if (!userType.equals("family")) {
                String urgencyS = urgencyLevel.getText().toString();
                urgency = Integer.parseInt(urgencyS);
            }
            String quantityS = quantityEditText.getText().toString();
            quantity = Integer.parseInt(quantityS);
            if(editNecessity!=null){
                editNecessity.setName(name);
                editNecessity.setUrgencyLevel(urgency);
                editNecessity.setQuantity(quantity);
                DataBase.getInstance(this).necessityDAO().update(editNecessity);
                runOnUiThread(this::finish);
            }

            if(userType.equals("family")){
                int id = getIntent().getIntExtra("ID", -1);
                if(id!=-1){
                    if(newNecessity!=null) {
                        newNecessity.setName(name);
                        newNecessity.setQuantity(quantity);
                        newNecessity.setIdFamily(id);
                        newNecessity.setDate(new Date());
                        Intent intent = new Intent();
                        intent.putExtra("ITEM_DEVOLVIDO", newNecessity);
                        runOnUiThread(()-> {
                            setResult(RESULT_OK, intent);
                            finish();
                        });
                        return;
                    }
//                    DataBase.getInstance(this).necessityDAO().insert(
//                            new Necessity(name, quantity, id)
//                    );
                } else {
                    runOnUiThread(()->{
                        Toast.makeText(this, "Erro ao cadastrar a solicitacao", Toast.LENGTH_SHORT).show();
                        finish();
                    });
                }
            } else {
                Date data = new Date();
                DataBase.getInstance(this).necessityDAO().insert(
                        new Necessity(name,quantity, urgency, data)
                );
            }
            runOnUiThread(()-> {
                setResult(RESULT_OK);
                finish();
            });
        }).start();
    }

    private boolean checkInfo(){
        String name = necessityName.getText().toString();
        String urgencyS = urgencyLevel.getText().toString();
        String quantityS = quantityEditText.getText().toString();
        if(name.isBlank()){
            necessityName.setError("Campo obrigatorio");
            necessityName.requestFocus();
            return false;
        } else if(urgencyS.isBlank() && !userType.equals("family")) {
            urgencyLevel.setError("Campo obrigatorio");
            urgencyLevel.requestFocus();
            return false;
        } else if(quantityS.isBlank()){
            quantityEditText.setError("Campo obrigatorio");
            quantityEditText.requestFocus();
            return false;
        }

        return true;
    }
}
