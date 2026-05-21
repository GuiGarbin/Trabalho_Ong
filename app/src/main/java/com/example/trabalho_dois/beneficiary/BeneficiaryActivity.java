package com.example.trabalho_dois.beneficiary;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.trabalho_dois.R;
import com.example.trabalho_dois.donnor.donation.ClickListenerDonation;
import com.example.trabalho_dois.donnor.donation.Donation;
import com.example.trabalho_dois.donnor.donation.DonationAdapter;
import com.example.trabalho_dois.necessityList.ClickListenerNecessity;
import com.example.trabalho_dois.necessityList.Necessity;
import com.example.trabalho_dois.necessityList.NecessityAdapter;
import com.example.trabalho_dois.repository.DataBase;

import java.util.List;

public class BeneficiaryActivity extends AppCompatActivity implements ClickListenerNecessity, ClickListenerDonation {
    private TextView beneficiaryName;
    private RecyclerView recyclerViewDonation;
    private List<Donation> donationList;
    private DonationAdapter donationAdapter;
    private Button buttonAddSolicitation;
    private RecyclerView recyclerViewSolicitation;
    private List<Necessity> necessityList;
    private NecessityAdapter necessityAdapter;

    @Override
    protected void onCreate(Bundle savedInstance){
        super.onCreate(savedInstance);
        setContentView(R.layout.activity_beneficiary);
        configs();
    }

    private void configs(){
        donationList = DataBase.getInstance(this).donationDAO().getAll();
        donationAdapter = new DonationAdapter(this, donationList, this);
        recyclerViewDonation = findViewById(R.id.recycler_donation_beneficiary);
        recyclerViewDonation.setAdapter(donationAdapter);
        recyclerViewDonation.setLayoutManager(new LinearLayoutManager(this));

        necessityList = DataBase.getInstance(this).necessityDAO().getSolicitation(1);
        necessityAdapter = new NecessityAdapter(this, necessityList, this);
        recyclerViewSolicitation = findViewById(R.id.recycler_donation_beneficiary);
        recyclerViewSolicitation.setAdapter(necessityAdapter);
        recyclerViewSolicitation.setLayoutManager(new LinearLayoutManager(this));

        beneficiaryName=findViewById(R.id.beneficiary_name);
        beneficiaryName.setText(getIntent().getStringExtra("name"));
    }


    @Override
    public void onClickListenerDonation(Donation donation) {

    }

    @Override
    public void onClickListenerNecessity(Necessity necessity) {

    }
}
