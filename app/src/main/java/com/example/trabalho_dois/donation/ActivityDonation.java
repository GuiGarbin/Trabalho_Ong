package com.example.trabalho_dois.donation;

import android.content.Intent;
import android.os.Bundle;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.LiveData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.trabalho_dois.R;
import com.example.trabalho_dois.necessityList.AddNecessity;
import com.example.trabalho_dois.repository.DataBase;

import java.util.ArrayList;
import java.util.List;

public class ActivityDonation extends AppCompatActivity implements ClickListenerDonation {
    private ActivityResultLauncher<Intent> launcher;
    private RecyclerView recyclerView;
    private List<Donation> donationList = new ArrayList<>();
    private DonationAdapter donationAdapter;

    @Override
    protected void onCreate(Bundle saveInstanced){
        super.onCreate(saveInstanced);
        setContentView(R.layout.activity_donation);
        initializeLauncher();
        configs();
    }

    private void initializeLauncher() {
        launcher = registerForActivityResult(
                new ActivityResultContracts.StartActivityForResult(),
                result -> {
                    // LiveData atualizará a lista automaticamente
                }
        );
    }

    private void observerData(){
        DataBase db = DataBase.getInstance(this);
        LiveData<List<Donation>> liveData;
        if(getIntent().hasExtra("type")){
            liveData = db.donationDAO().getDonationDone();
        } else {
            liveData = db.donationDAO().getDonationAvailable();
        }
        liveData.observe(this, list-> {
            donationList.clear();
            donationList.addAll(list);
            donationAdapter.notifyDataSetChanged();
        });
    }

    private void configs(){
        donationAdapter = new DonationAdapter(this, donationList, this);
        recyclerView = findViewById(R.id.recycler_donation_activity);
        recyclerView.setAdapter(donationAdapter);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        configButtons();
        observerData();
    }

    private void configButtons(){

    }

    @Override
    public void onClickListenerDonation(Donation donation) {
        Intent intent = new Intent(this, ActivityDonateNecessity.class);
        intent.putExtra("DOACAO", donation);
        launcher.launch(intent);
    }

    @Override
    public void onPointerCaptureChanged(boolean hasCapture) {
        super.onPointerCaptureChanged(hasCapture);
    }
}
