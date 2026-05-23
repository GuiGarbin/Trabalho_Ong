package com.example.trabalho_dois.families;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;

import com.example.trabalho_dois.R;
import com.example.trabalho_dois.repository.DataBase;

import java.util.ArrayList;
import java.util.Arrays;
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
        configButton();
        familyName = findViewById(R.id.edit_text_add_family);
        membersFamily = findViewById(R.id.edit_text_add_members);
    }

    private void configButton(){
        buttonSave = findViewById(R.id.button_save_family);
        buttonSave.setOnClickListener(v-> {
            if(checkInfo()){
                saveFamily();
            }
            finish();
        });
    }

    private void saveFamily(){
        new Thread(()-> {
            String name = familyName.getText().toString();
            String input = membersFamily.getText().toString();
            List<String> list = new ArrayList<>(Arrays.asList(input.split("\\s*,\\s*")));
            DataBase.getInstance(this).familiesDAO().insert(new Families(name, list));
        }).start();
    }

    private boolean checkInfo(){
        String name = familyName.getText().toString();
        String input = membersFamily.getText().toString();

        if(name.isBlank()){
            familyName.setError("Campo obrigatorio");
            familyName.requestFocus();
            return false;
        } else if(input.isBlank()) {
            membersFamily.setError("Campo obrigatorio");
            membersFamily.requestFocus();
            return false;
        }
        return true;
    }
}
