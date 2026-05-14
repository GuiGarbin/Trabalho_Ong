package com.example.trabalho_dois.beneficiary;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;

import com.example.trabalho_dois.R;
import com.example.trabalho_dois.donnor.donation.Donation;
import com.example.trabalho_dois.necessityList.Necessity;

import java.util.List;

public class BeneficiaryActivity extends AppCompatActivity {
    private TextView beneficiaryName;
    private RecyclerView recyclerViewDonation;
    private List<Donation> donationList;
    private Button buttonAddSolicitation;
    private RecyclerView recyclerViewSolicitation;
    private List<Necessity> necessityList;

    @Override
    protected void onCreate(Bundle savedInstance){
        super.onCreate(savedInstance);
        setContentView(R.layout.activity_beneficiary);
    }
}
