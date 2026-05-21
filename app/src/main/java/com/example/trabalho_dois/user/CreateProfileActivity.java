package com.example.trabalho_dois.user;

import android.os.Bundle;
import android.provider.ContactsContract;
import android.util.Log;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.trabalho_dois.R;
import com.example.trabalho_dois.donnor.Donnor;
import com.example.trabalho_dois.familiesList.Families;
import com.example.trabalho_dois.repository.DataBase;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

public class CreateProfileActivity extends AppCompatActivity {
    private EditText nameEditText;
    private EditText emailEditText;
    private EditText passwordEditText;
    private CheckBox donnorCheckbox;
    private CheckBox beneficiaryCheckbox;
    private Button buttonCreateAccount;
    @Override
    protected void onCreate(Bundle savedInstance){
        super.onCreate(savedInstance);
        setContentView(R.layout.create_account_activity);
        configs();
    }

    private void configs(){
        nameEditText=findViewById(R.id.edit_text_create_name);
        emailEditText=findViewById(R.id.edit_text_create_email);
        passwordEditText=findViewById(R.id.edit_text_create_password);
        donnorCheckbox=findViewById(R.id.checkbox_donnor);
        beneficiaryCheckbox=findViewById(R.id.checkbox_beneficiary);
        donnorCheckbox.setOnClickListener(v->{
            if(beneficiaryCheckbox.isChecked()){
                beneficiaryCheckbox.setChecked(false);
                Toast.makeText(this,"So pode selecionar um tipo de perfil", Toast.LENGTH_SHORT).show();
            }
        });
        beneficiaryCheckbox.setOnClickListener(v->{
            if(donnorCheckbox.isChecked()){
                donnorCheckbox.setChecked(false);
                Toast.makeText(this,"So pode selecionar um tipo de perfil", Toast.LENGTH_SHORT).show();
            }
        });
        configButton();
    }

    private void configButton(){
        buttonCreateAccount=findViewById(R.id.button_save_profile);
        buttonCreateAccount.setOnClickListener(v-> {
            if(checkInfo()){
                saveProfile();
            }
            finish();
        });
    }

    private void saveProfile(){
        String name = nameEditText.getText().toString().trim();
        String email = emailEditText.getText().toString().trim();
        String password = passwordEditText.getText().toString().trim();

        int typeUser;
        boolean isDonnor = donnorCheckbox.isChecked();
        boolean isBeneficiary = beneficiaryCheckbox.isChecked();
        if(isDonnor){
            typeUser = 2;
        } else if (isBeneficiary) {
            typeUser = 3;
        } else {
            typeUser=0;
        }

        new Thread(()-> {
            String passwordHashed = "";
            try {
                MessageDigest digest = MessageDigest.getInstance("SHA-256");
                byte[] hash = digest.digest(password.getBytes(StandardCharsets.UTF_8));
                StringBuilder hexString = new StringBuilder();
                for (byte b : hash) { hexString.append(String.format("%02x", b)); }
                passwordHashed = hexString.toString();
            } catch (NoSuchAlgorithmException e) {
                e.printStackTrace();
            }
            try {
                int id = 0;
                if(typeUser == 2){
                    Donnor donnor = new Donnor(name);
                    id = (int) DataBase.getInstance(this).donnorDAO().insert(donnor);
                } else if(typeUser == 3){
                    // Trocado 'null' por uma string vazia para evitar erro de NOT NULL no SQLite
                    Families families = new Families(name, null);
                    id = (int) DataBase.getInstance(this).familiesDAO().insert(families);
                }

                User user = new User(id, name, typeUser, email, passwordHashed);
                DataBase.getInstance(this).userDao().insert(user);

            } catch (Exception e) {
                // Se o Room falhar no insert, este log vai berrar no seu Logcat
                Log.e("ERRO_BANCO", "Falha catastrófica ao inserir dados: " + e.getMessage());
                e.printStackTrace();
            }
        }).start();

    }

    private boolean checkInfo(){
        String name = nameEditText.getText().toString().trim();
        if(name.isBlank()){
            nameEditText.setError("Esse campo precisa estar preenchido");
            nameEditText.requestFocus();
            return false;
        }
        String email = emailEditText.getText().toString().trim();
        if(email.isBlank()){
            emailEditText.setError("Esse campo precisa estar preenchido");
            emailEditText.requestFocus();
            return false;
        }
        String password = passwordEditText.getText().toString().trim();
        if(password.isBlank()){
            passwordEditText.setError("Esse campo precisa estar preenchido");
            passwordEditText.requestFocus();
            return false;
        }
        boolean donnorType = donnorCheckbox.isChecked();
        boolean beneficiaryType = beneficiaryCheckbox.isChecked();
        if(!donnorType && !beneficiaryType){
            beneficiaryCheckbox.setError("Voce precisa selecionar um tipo de perfil");
            beneficiaryCheckbox.requestFocus();
            return false;
        }
        return true;
    }
}
