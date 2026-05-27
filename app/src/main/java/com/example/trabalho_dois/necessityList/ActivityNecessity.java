package com.example.trabalho_dois.necessityList;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageButton;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.LiveData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.trabalho_dois.R;
import com.example.trabalho_dois.repository.DataBase;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.ArrayList;
import java.util.List;

public class ActivityNecessity extends AppCompatActivity implements ClickListenerNecessity {
    private ActivityResultLauncher<Intent> launcher;
    private RecyclerView recyclerView;
    private List<Necessity> listNecessity = new ArrayList<>();
    private NecessityAdapter adapter;
    private FloatingActionButton addNecessity;
    private ImageButton buttonBack;

    @Override
    protected void onCreate(Bundle savedIntanced) {
        super.onCreate(savedIntanced);
        setContentView(R.layout.activity_necessity);
        initializeLauncher();
        configs();
        observeData();
    }

    private void observeData() {
        DataBase db = DataBase.getInstance(this);
        String type = getIntent().getStringExtra("type");
        LiveData<List<Necessity>> liveData;

        if ("DONE".equals(type)) {
            liveData = db.necessityDAO().getAllDone();
            addNecessity.setVisibility(View.GONE);
        } else if ("NEEDED".equals(type)) {
            liveData = db.necessityDAO().getAllNeeded();
        } else if ("HISTORY".equals(type)) {
            liveData = db.necessityDAO().getAllDone();
            addNecessity.setVisibility(View.GONE);
        } else if("REQUIRED".equals(type)) {
            liveData = db.necessityDAO().getAllAsked();
            addNecessity.setVisibility(View.GONE);
        } else if("VISUALIZE".equals(type)){
            liveData = db.necessityDAO().getAllFromFamily(getIntent().getIntExtra("id", -1));
            addNecessity.setVisibility(View.GONE);
        }else {
            liveData = db.necessityDAO().getAll();
        }

        liveData.observe(this, updatedList -> {
            if (updatedList != null) {
                listNecessity.clear();
                listNecessity.addAll(updatedList);
                adapter.notifyDataSetChanged();
            }
        });
    }

    private void initializeLauncher() {
        launcher = registerForActivityResult(
                new ActivityResultContracts.StartActivityForResult(),
                result -> {
                    // LiveData atualizará a lista automaticamente
                }
        );
    }

    private void configButtons() {
        addNecessity = findViewById(R.id.add_necessity);
        addNecessity.setOnClickListener(v -> {
            Intent intent = new Intent(this, AddNecessity.class);
            launcher.launch(intent);
        });

        buttonBack = findViewById(R.id.button_back_activity_necessity);
        buttonBack.setOnClickListener(v -> {
            finish();
        });
    }

    private void configs() {
        configButtons();
        adapter = new NecessityAdapter(this, listNecessity, this);
        recyclerView = findViewById(R.id.recycler_full_necessity);
        recyclerView.setAdapter(adapter);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
    }

    @Override
    public void onClickListenerNecessity(Necessity necessity) {

        new AlertDialog.Builder(this)
                .setTitle("Gerenciar Solicitação")
                .setMessage("O que deseja fazer com: " + necessity.getName() + "?")
                .setPositiveButton("Excluir", (dialog, which) -> {
                    new Thread(() -> {
                        DataBase.getInstance(this).necessityDAO().delete(necessity);
                    }).start();
                })
                .setNegativeButton("Editar", (dialog, which) -> {
                    Intent intent = new Intent(this, AddNecessity.class);
                    intent.putExtra("OBJETO_PARA_EDITAR", necessity);
                    startActivity(intent);
                })
                .show();
    }
}
