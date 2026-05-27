package com.example.trabalho_dois.families;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.trabalho_dois.MainActivity;
import com.example.trabalho_dois.R;
import com.example.trabalho_dois.donation.ClickListenerDonation;
import com.example.trabalho_dois.donation.Donation;
import com.example.trabalho_dois.donation.DonationAdapter;
import com.example.trabalho_dois.necessityList.AddNecessity;
import com.example.trabalho_dois.necessityList.AddRequestNecessity;
import com.example.trabalho_dois.necessityList.ClickListenerNecessity;
import com.example.trabalho_dois.necessityList.Necessity;
import com.example.trabalho_dois.necessityList.NecessityAdapter;
import com.example.trabalho_dois.repository.DataBase;
import com.example.trabalho_dois.user.User;

import java.util.ArrayList;
import java.util.List;

public class FamiliesActivity extends AppCompatActivity implements ClickListenerNecessity, ClickListenerDonation {
    private ActivityResultLauncher<Intent> launcher;
    private TextView beneficiaryName;
    private RecyclerView recyclerViewDonation;
    private List<Donation> donationList = new ArrayList<>();
    private List<Necessity> necessityListDelivered = new ArrayList<>();
    private NecessityAdapter necessityAdapterDelivered;
    private RecyclerView recyclerViewDelivered;
    private DonationAdapter donationAdapter;
    private Button buttonAddSolicitation;
    private RecyclerView recyclerViewSolicitation;
    private List<Necessity> necessityList = new ArrayList<>();
    private NecessityAdapter necessityAdapter;
    private User user;

    @Override
    protected void onCreate(Bundle savedInstance) {
        super.onCreate(savedInstance);
        setContentView(R.layout.activity_beneficiary);
        initializeLauncher();
        configs();
        observeData();
    }

    private void observeData() {
        DataBase db = DataBase.getInstance(this);
        if (user == null) return;

        db.donationDAO().getDonationAvailable().observe(this, list -> {
            if (list != null) {
                donationList.clear();
                donationList.addAll(list);
                donationAdapter.notifyDataSetChanged();
            }
        });

        db.necessityDAO().getSolicitation(user.getOwnerId()).observe(this, list -> {
            if (list != null) {
                necessityList.clear();
                necessityList.addAll(list);
                necessityAdapter.notifyDataSetChanged();
            }
        });

        db.necessityDAO().getDelivered(user.getOwnerId()).observe(this, list-> {
            if(list != null){
                necessityListDelivered.clear();
                necessityListDelivered.addAll(list);
                necessityAdapterDelivered.notifyDataSetChanged();
            }
        });
    }

    private void configs() {
        configButton();
        beneficiaryName = findViewById(R.id.beneficiary_name);
        user = (User) getIntent().getSerializableExtra("TYPEUSER");
        if (user != null) {
            beneficiaryName.setText(user.getName());
        }

        donationAdapter = new DonationAdapter(this, donationList, this);
        recyclerViewDonation = findViewById(R.id.recycler_donation_beneficiary);
        recyclerViewDonation.setAdapter(donationAdapter);
        recyclerViewDonation.setLayoutManager(new LinearLayoutManager(this));

        necessityAdapter = new NecessityAdapter(this, necessityList, this);
        recyclerViewSolicitation = findViewById(R.id.recycler_solicitations);
        recyclerViewSolicitation.setAdapter(necessityAdapter);
        recyclerViewSolicitation.setLayoutManager(new LinearLayoutManager(this));

        necessityAdapterDelivered = new NecessityAdapter(this, necessityListDelivered, this);
        recyclerViewDelivered = findViewById(R.id.recycler_solicitations_delivered);
        recyclerViewDelivered.setAdapter(necessityAdapterDelivered);
        recyclerViewDelivered.setLayoutManager(new LinearLayoutManager(this));
    }

    private void configButton() {
        buttonAddSolicitation = findViewById(R.id.button_add_solicitation);
        buttonAddSolicitation.setOnClickListener(v -> {
            Intent intent = new Intent(this, AddRequestNecessity.class);
            intent.putExtra("USER", "family");
            intent.putExtra("ID", user.getOwnerId());
            launcher.launch(intent);
        });
    }

    private void initializeLauncher() {
        launcher = registerForActivityResult(
                new ActivityResultContracts.StartActivityForResult(),
                result -> {
                    // O LiveData atualizará a lista automaticamente
                }
        );
    }

    @Override
    public void onClickListenerDonation(Donation donation) {}

    @Override
    public void onClickListenerNecessity(Necessity necessity) {
        if(necessity.getStatus()==Necessity.STATUS_SENT){
            new AlertDialog.Builder(this)
                    .setTitle("Gerenciar Solicitação")
                    .setMessage("Voce recebeu: " + necessity.getName() + "?")
                    .setPositiveButton("Sim", (dialog, which) -> {
                        new Thread(() -> {
                            necessity.setStatus(Necessity.STATUS_DONE);
                            DataBase.getInstance(this).necessityDAO().update(necessity);
                        }).start();
                    }).show();
        }
    }
}
