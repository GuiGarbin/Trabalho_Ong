package com.example.trabalho_dois.donnor;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.trabalho_dois.MainActivity;
import com.example.trabalho_dois.R;
import com.example.trabalho_dois.donation.AddDonation;
import com.example.trabalho_dois.donation.ClickListenerDonation;
import com.example.trabalho_dois.donation.Donation;
import com.example.trabalho_dois.donation.DonationAdapter;
import com.example.trabalho_dois.necessityList.AddRequestNecessity;
import com.example.trabalho_dois.necessityList.ClickListenerNecessity;
import com.example.trabalho_dois.necessityList.Necessity;
import com.example.trabalho_dois.necessityList.NecessityAdapter;
import com.example.trabalho_dois.repository.DataBase;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.ArrayList;
import java.util.List;

public class DonnorActive extends AppCompatActivity implements ClickListenerNecessity, ClickListenerDonation {
    private ActivityResultLauncher<Intent> launcher;
    private RecyclerView recyclerHistory;
    private RecyclerView recyclerViewNeeds;
    private TextView donnorName;
    private FloatingActionButton buttonAddDonation;
    private ImageButton buttonBack;
    private List<Necessity> necessityList = new ArrayList<>();
    private NecessityAdapter necessityAdapter;
    private List<Donation> donationList = new ArrayList<>();
    private DonationAdapter donationAdapter;

    @Override
    protected void onCreate(Bundle savedInstance) {
        super.onCreate(savedInstance);
        setContentView(R.layout.donnor_activity);
        initializeLauncher();
        config();
        observeData();
    }

    private void observeData() {
        DataBase db = DataBase.getInstance(this);

        // Observa as necessidades recentes (Top 5)
        db.necessityDAO().getFiveNeeded().observe(this, list -> {
            if (list != null) {
                necessityList.clear();
                necessityList.addAll(list);
                necessityAdapter.notifyDataSetChanged();
            }
        });

        // Observa o histórico de doações
        db.donationDAO().getAll().observe(this, list -> {
            if (list != null) {
                donationList.clear();
                donationList.addAll(list);
                donationAdapter.notifyDataSetChanged();
            }
        });
    }

    private void initializeLauncher() {
        launcher = registerForActivityResult(
                new ActivityResultContracts.StartActivityForResult(),
                result -> {
                    // O LiveData atualizará a UI automaticamente
                }
        );
    }

    private void config() {
        String name = getIntent().getStringExtra("name");
        donnorName = findViewById(R.id.welcome_donnor_name);
        donnorName.setText(name);
        configRecycler();
        configButton();
    }

    private void configRecycler() {
        // Setup inicial dos adapters com as listas vazias
        necessityAdapter = new NecessityAdapter(this, necessityList, this);
        recyclerViewNeeds = findViewById(R.id.recycler_necessity_donation);
        recyclerViewNeeds.setAdapter(necessityAdapter);
        recyclerViewNeeds.setLayoutManager(new LinearLayoutManager(this));

        donationAdapter = new DonationAdapter(this, donationList, this);
        recyclerHistory = findViewById(R.id.recycler_history_donation);
        recyclerHistory.setAdapter(donationAdapter);
        recyclerHistory.setLayoutManager(new LinearLayoutManager(this));
    }

    private void configButton() {
        buttonAddDonation = findViewById(R.id.button_add_donation);
        buttonAddDonation.setOnClickListener(v -> {
            Intent intent = new Intent(this, AddRequestNecessity.class);
            intent.putExtra("USER", "donor");
            launcher.launch(intent);
        });

        buttonBack = findViewById(R.id.button_back_donnor);
        buttonBack.setOnClickListener(v -> {
            finish();
        });
    }

    @Override
    public void onClickListenerNecessity(Necessity necessity) {}

    @Override
    public void onClickListenerDonation(Donation donation) {}
}
