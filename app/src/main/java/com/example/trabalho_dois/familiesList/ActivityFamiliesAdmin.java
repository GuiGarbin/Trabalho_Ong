package com.example.trabalho_dois.familiesList;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.trabalho_dois.R;
import com.example.trabalho_dois.repository.DataBase;

import java.util.ArrayList;
import java.util.List;

public class ActivityFamiliesAdmin extends AppCompatActivity {
    private List<Families> familiesList = new ArrayList<>();
    private RecyclerView recyclerView;
    private FamiliesAdapter familiesAdapter;
    @Override
    protected void onCreate(Bundle instancedSaved){
        super.onCreate(instancedSaved);
        setContentView(R.layout.activity_families);
        configs();
    }

    private void configs(){
        familiesList = DataBase.getInstance(this).familiesDAO().getFamilies();
        familiesAdapter = new FamiliesAdapter(this, familiesList);
        recyclerView = findViewById(R.id.families_recycler);
        recyclerView.setAdapter(familiesAdapter);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
    }
}
