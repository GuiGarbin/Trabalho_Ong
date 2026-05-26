package com.example.trabalho_dois.necessityList;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.LiveData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.trabalho_dois.R;
import com.example.trabalho_dois.donation.Donation;
import com.example.trabalho_dois.donation.DonationAdapter;
import com.example.trabalho_dois.repository.DataBase;

import java.util.ArrayList;
import java.util.List;

public class ActivityRequired extends AppCompatActivity implements ClickListenerNecessity {
    private RecyclerView recyclerView;
    private List<Necessity> necessityList = new ArrayList<>();
    private NecessityAdapter necessityAdapter;

    @Override
    protected void onCreate(Bundle saveInstanced){
        super.onCreate(saveInstanced);
        setContentView(R.layout.activity_required_necessity);
        configs();
    }

    private void observerData(){
        DataBase db = DataBase.getInstance(this);
        LiveData<List<Necessity>> liveData = db.necessityDAO().getAllAsked();
        liveData.observe(this, list-> {
            necessityList.clear();
            necessityList.addAll(list);
            necessityAdapter.notifyDataSetChanged();
        });
    }

    private void configs(){
        necessityAdapter = new NecessityAdapter(this, necessityList, this);
        recyclerView = findViewById(R.id.recycler_required_activity);
        recyclerView.setAdapter(necessityAdapter);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        configButtons();
        observerData();
    }

    private void configButtons(){

    }


    @Override
    public void onPointerCaptureChanged(boolean hasCapture) {
        super.onPointerCaptureChanged(hasCapture);
    }

    @Override
    public void onClickListenerNecessity(Necessity necessity) {
        new AlertDialog.Builder(this)
                .setTitle("Gerenciar Solicitação")
                .setMessage("O que deseja fazer com: " + necessity.getName() + "?")
                .setPositiveButton("Nao Aprovar", (dialog, which) -> {
                    new Thread(() -> {
                        DataBase.getInstance(this).necessityDAO().delete(necessity);
                    }).start();
                })
                .setNegativeButton("Aprovar", (dialog, which) -> {
                    new Thread(()-> {
                        necessity.setStatus(Necessity.STATUS_NEEDED);
                        DataBase.getInstance(this).necessityDAO().update(necessity);
                    }).start();
                })
                .show();
    }
}
