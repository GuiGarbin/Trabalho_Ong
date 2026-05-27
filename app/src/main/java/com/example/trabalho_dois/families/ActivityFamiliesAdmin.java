package com.example.trabalho_dois.families;

import android.content.Intent;
import android.os.Bundle;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.trabalho_dois.MainActivity;
import com.example.trabalho_dois.R;
import com.example.trabalho_dois.necessityList.ActivityNecessity;
import com.example.trabalho_dois.necessityList.AddNecessity;
import com.example.trabalho_dois.repository.DataBase;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.ArrayList;
import java.util.List;

public class ActivityFamiliesAdmin extends AppCompatActivity implements ClickListenerFamily{
    private ActivityResultLauncher<Intent> launcher;
    private List<Families> familiesList;
    private RecyclerView recyclerView;
    private FamiliesAdapter familiesAdapter;
    private FloatingActionButton buttonAddFamily;

    @Override
    protected void onCreate(Bundle instancedSaved) {
        super.onCreate(instancedSaved);
        setContentView(R.layout.activity_families);
        initializeLauncher();
        configs();
        observeData();
    }

    private void observeData() {
        DataBase.getInstance(this).familiesDAO().getFamilies().observe(this, updatedList -> {
            if (updatedList != null) {
                familiesList.clear();
                familiesList.addAll(updatedList);
                familiesAdapter.notifyDataSetChanged();
            }
        });
    }

    private void initializeLauncher() {
        launcher = registerForActivityResult(
                new ActivityResultContracts.StartActivityForResult(),
                result -> {
                    if (result.getResultCode() == MainActivity.RESULT_OK) {
                        // LiveData atualizará a lista automaticamente
                    }
                }
        );
    }

    private void configs() {
        familiesList = new ArrayList<>();
        familiesAdapter = new FamiliesAdapter(this, familiesList, this);
        recyclerView = findViewById(R.id.families_recycler);
        recyclerView.setAdapter(familiesAdapter);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        configButton();
    }

    private void configButton() {
        buttonAddFamily = findViewById(R.id.button_add_family);
        buttonAddFamily.setOnClickListener(v -> {
            Intent intent = new Intent(this, AddFamily.class);
            launcher.launch(intent);
        });
    }

    @Override
    public void onClickListenerFamily(Families family) {
        new AlertDialog.Builder(this)
                .setTitle("Gerenciar Familia")
                .setMessage("O que deseja fazer com: " + family.getFamilyName() + "?")
                .setPositiveButton("Excluir", (dialog, which) -> {
                    new Thread(() -> {
                        DataBase.getInstance(this).familiesDAO().delete(family);
                    }).start();
                })
                .setNegativeButton("Editar", (dialog, which) -> {
                    Intent intent = new Intent(this, AddFamily.class);
                    intent.putExtra("OBJETO_PARA_EDITAR", family);
                    startActivity(intent);
                }).setNeutralButton("Vizualizar", (dialog, which)-> {
                    Intent intent = new Intent(this, ActivityNecessity.class);
                    intent.putExtra("type", "VISUALIZE");
                    intent.putExtra("id", family.getId());
                    startActivity(intent);
                })
                .show();
    }

    @Override
    public void onPointerCaptureChanged(boolean hasCapture) {
        super.onPointerCaptureChanged(hasCapture);
    }
}
