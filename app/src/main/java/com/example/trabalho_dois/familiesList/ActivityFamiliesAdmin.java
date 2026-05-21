package com.example.trabalho_dois.familiesList;

import android.content.Intent;
import android.os.Bundle;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.trabalho_dois.MainActivity;
import com.example.trabalho_dois.R;
import com.example.trabalho_dois.repository.DataBase;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.ArrayList;
import java.util.List;

public class ActivityFamiliesAdmin extends AppCompatActivity {
    private ActivityResultLauncher<Intent> launcher;
    private List<Families> familiesList;
    private RecyclerView recyclerView;
    private FamiliesAdapter familiesAdapter;
    private FloatingActionButton buttonAddFamily;
    @Override
    protected void onCreate(Bundle instancedSaved){
        super.onCreate(instancedSaved);
        setContentView(R.layout.activity_families);
        initializeLauncher();
        configs();
    }

    @Override
    protected void onResume() {
        super.onResume();
        new Thread(() -> {
            List<Families> updatedList = DataBase.getInstance(this).familiesDAO().getFamilies();
            runOnUiThread(() -> {
                familiesList.clear();
                if (updatedList != null) {
                    familiesList.addAll(updatedList);
                }
                familiesAdapter.notifyDataSetChanged();
            });
        }).start();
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

    private void configs(){
        familiesList  = new ArrayList<>();
        familiesAdapter = new FamiliesAdapter(this, familiesList);
        recyclerView = findViewById(R.id.families_recycler);
        recyclerView.setAdapter(familiesAdapter);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        configButton();
    }

    private void configButton(){
        buttonAddFamily = findViewById(R.id.button_add_family);
        buttonAddFamily.setOnClickListener(v-> {
            Intent intent = new Intent(this, AddFamily.class);
            launcher.launch(intent);
        });
    }
}
