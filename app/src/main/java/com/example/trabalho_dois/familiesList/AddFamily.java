package com.example.trabalho_dois.familiesList;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;

import com.example.trabalho_dois.R;
import com.example.trabalho_dois.necessityList.Necessity;
import com.example.trabalho_dois.repository.DataBase;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;

public class AddFamily extends AppCompatActivity {
    private Button buttonSave;
    private EditText familyName;
    private EditText membersFamily;
    @Override
    protected void onCreate(Bundle savedIntence){
        super.onCreate(savedIntence);
        setContentView(R.layout.activity_add_family);
        configs();
    }

    private void configs(){
        confiButton();
        familyName = findViewById(R.id.edit_text_add_family);
        membersFamily = findViewById(R.id.edit_text_add_members);
    }

    private void confiButton(){
        buttonSave = findViewById(R.id.button_save_family);
        buttonSave.setOnClickListener(v-> {
            new Thread(this::saveFamily);
            finish();
        });
    }

    private void saveFamily(){
        String name = familyName.getText().toString();
        String input = membersFamily.getText().toString();
        List<String> list = new ArrayList<>(Arrays.asList(input.split("\\s*,\\s*")));
        checkInfo();
        DataBase.getInstance(this).familiesDAO().insert(new Families(name, list));
    }

    private void checkInfo(){
        String name = familyName.getText().toString();
        String input = membersFamily.getText().toString();

        if(name.isBlank()){
            familyName.setError("Campo obrigatorio");
            familyName.requestFocus();
        } else if(input.isBlank()) {
            membersFamily.setError("Campo obrigatorio");
            membersFamily.requestFocus();
        }
    }
}
