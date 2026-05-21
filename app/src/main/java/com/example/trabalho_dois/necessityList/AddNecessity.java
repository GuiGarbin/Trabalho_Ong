package com.example.trabalho_dois.necessityList;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;

import com.example.trabalho_dois.R;
import com.example.trabalho_dois.repository.DataBase;

import java.util.Date;

public class AddNecessity extends AppCompatActivity {
    private Button buttonSave;
    private EditText necessityName;
    private EditText urgencyLevel;
    @Override
    protected void onCreate(Bundle savedIntence){
        super.onCreate(savedIntence);
        setContentView(R.layout.activity_add_necessity);
        configs();
    }

    private void configs(){
        confiButton();
        necessityName = findViewById(R.id.edit_text_add_necessity);
        urgencyLevel = findViewById(R.id.edit_text_add_urgency_level);
    }

    private void confiButton(){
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
        String name = necessityName.getText().toString();
        String urgencyS = urgencyLevel.getText().toString();
        int urgency = Integer.parseInt(urgencyS);
        Date data = new Date();
        DataBase.getInstance(this).necessityDAO().insert(new Necessity(name, data, urgency));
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
