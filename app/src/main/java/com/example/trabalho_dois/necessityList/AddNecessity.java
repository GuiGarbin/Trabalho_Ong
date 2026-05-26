package com.example.trabalho_dois.necessityList;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.trabalho_dois.R;
import com.example.trabalho_dois.repository.DataBase;

import java.util.Date;

public class AddNecessity extends AppCompatActivity {
    private Button buttonSave;
    private EditText necessityName;
    private EditText urgencyLevel;
    private String userType;
    private int quantity;
    private Necessity editNecessity;
    @Override
    protected void onCreate(Bundle savedIntence){
        super.onCreate(savedIntence);
        setContentView(R.layout.activity_add_necessity);
        configs();
    }

    private void configs(){
        configButton();
        editNecessity = (Necessity) getIntent().getSerializableExtra("OBJETO_PARA_EDITAR");
        necessityName = findViewById(R.id.edit_text_add_necessity);
        urgencyLevel = findViewById(R.id.edit_text_add_urgency_level);
        userType = getIntent().getStringExtra("USER");
        if(userType==null){
            userType = "admin";
        }
        if(userType.equals("family")){
            buttonSave.setText("Realizar Solicitacao");
            urgencyLevel.setHint("Quantidade Necessaria");
        }
        if(editNecessity!=null){
            necessityName.setText(editNecessity.getName());
            urgencyLevel.setText(String.valueOf(editNecessity.getUrgencyLevel()));
            buttonSave.setText("Salvar edicao");
        }
    }

    private void configButton(){
        buttonSave = findViewById(R.id.button_save_necessity);
        buttonSave.setOnClickListener(v-> {
            if(checkInfo()){
                saveNecessity();
            }
            setResult(RESULT_OK);
            finish();
        });
    }

    private void saveNecessity(){
        new Thread(()-> {
            String name = necessityName.getText().toString();
            String urgencyS = urgencyLevel.getText().toString();
            int urgency = Integer.parseInt(urgencyS);
            if(editNecessity!=null){
                editNecessity.setName(name);
                editNecessity.setUrgencyLevel(urgency);
                DataBase.getInstance(this).necessityDAO().update(editNecessity);
                return;
            }
            if(userType.equals("family")){
                quantity = urgency;
                int id = getIntent().getIntExtra("ID", -1);
                if(id!=-1){
                    DataBase.getInstance(this).necessityDAO().insert(
                            new Necessity(name, quantity, id)
                    );
                } else {
                    runOnUiThread(()->{
                        Toast.makeText(this, "Erro ao cadastrar a solicitacao", Toast.LENGTH_SHORT).show();
                        finish();
                    });
                }
            } else {
                Date data = new Date();
                DataBase.getInstance(this).necessityDAO().insert(
                        new Necessity(name, data, urgency)
                );
            }
        }).start();
    }

    private boolean checkInfo(){
        String name = necessityName.getText().toString();
        String urgencyS = urgencyLevel.getText().toString();

        if(name.isBlank()){
            necessityName.setError("Campo obrigatorio");
            necessityName.requestFocus();
            return false;
        } else if(urgencyS.isBlank()) {
            urgencyLevel.setError("Campo obrigatorio");
            urgencyLevel.requestFocus();
            return false;
        }

        return true;
    }
}
