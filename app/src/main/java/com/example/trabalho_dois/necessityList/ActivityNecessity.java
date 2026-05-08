package com.example.trabalho_dois.necessityList;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;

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

public class ActivityNecessity extends AppCompatActivity implements ClickListenerNecessity{
    private ActivityResultLauncher<Intent> launcher;
    private RecyclerView recyclerView;
    private List<Necessity> listNecessity = new ArrayList<>();
    private NecessityAdapter adapter;
    private FloatingActionButton addNecessity;
    private ImageButton buttonBack;
    @Override
    protected void onCreate(Bundle savedIntanced){
        super.onCreate(savedIntanced);
        setContentView(R.layout.activity_necessity);
        initializeLauncher();
        configs();
    }

    @Override
    protected void onResume(){
        super.onResume();
        configs();
    }

    private void initializeLauncher(){
        launcher = registerForActivityResult(
                new ActivityResultContracts.StartActivityForResult(),
                result-> {
                    if(result.getResultCode()== AddNecessity.RESULT_OK){
                        configs();
                    }
                }
        );
    }

    private void configuButtons(){
        addNecessity = findViewById(R.id.add_necessity);
        addNecessity.setOnClickListener(v-> {
            Intent intent = new Intent(this, AddNecessity.class);
            launcher.launch(intent);
        });

        buttonBack = findViewById(R.id.button_back_activity_necessity);
        buttonBack.setOnClickListener(v-> {
            finish();
        });
    }

    private void configs(){
        configuButtons();
        String type = getIntent().getStringExtra("type");
        if("DONE".equals(type)){
            listNecessity = DataBase.getInstance(this).necessityDAO().getAllDone();
            addNecessity.setVisibility(View.GONE);
        } else if("NEEDED".equals(type)){
            listNecessity = DataBase.getInstance(this).necessityDAO().getAllNeeded();
        } else if("HISTORY".equals(type)){
            listNecessity = DataBase.getInstance(this).necessityDAO().getAllDone();
            addNecessity.setVisibility(View.GONE);
        }
        adapter = new NecessityAdapter(this, listNecessity, this);
        recyclerView = findViewById(R.id.recycler_full_necessity);
        recyclerView.setAdapter(adapter);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
    }

    @Override
    public void onClickListenerNecessity(Necessity necessity) {
        Intent intent = new Intent(this, ActivityNecessity.class);
        launcher.launch(intent);
    }
}
