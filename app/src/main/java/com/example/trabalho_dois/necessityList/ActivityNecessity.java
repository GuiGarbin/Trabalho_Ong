package com.example.trabalho_dois.necessityList;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.trabalho_dois.MainActivity;
import com.example.trabalho_dois.R;
import com.example.trabalho_dois.repository.DataBase;

import java.util.ArrayList;
import java.util.List;

public class ActivityNecessity extends AppCompatActivity implements ClickListenerNecessity{
    private ActivityResultLauncher<Intent> launcher;
    private RecyclerView recyclerView;
    private List<Necessity> listNecessity = new ArrayList<>();
    private NecessityAdapter adapter;
    private Button addNecessity;
    @Override
    protected void onCreate(Bundle savedIntanced){
        super.onCreate(savedIntanced);
        setContentView(R.layout.activity_necessity);
        configs();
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
        listNecessity = DataBase.getInstance(this).necessityDAO().getAllNeeded();
        adapter = new NecessityAdapter(this, listNecessity, this);
        recyclerView = findViewById(R.id.recycler_full_necessity);
        recyclerView.setAdapter(adapter);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
    }

    @Override
    public void onClickListenerNecessity(int position) {
        Intent intent = new Intent(this, ActivityNecessity.class);
        launcher.launch(intent);
    }
}
