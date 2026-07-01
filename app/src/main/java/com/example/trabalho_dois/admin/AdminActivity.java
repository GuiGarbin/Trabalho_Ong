package com.example.trabalho_dois.admin;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageButton;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.work.ExistingPeriodicWorkPolicy;
import androidx.work.PeriodicWorkRequest;
import androidx.work.WorkManager;

import com.example.trabalho_dois.MainActivity;
import com.example.trabalho_dois.R;
import com.example.trabalho_dois.donation.ActivityDonation;
import com.example.trabalho_dois.donation.ClickListenerDonation;
import com.example.trabalho_dois.donation.Donation;
import com.example.trabalho_dois.donation.DonationAdapter;
import com.example.trabalho_dois.families.ActivityFamiliesAdmin;
import com.example.trabalho_dois.families.Families;
import com.example.trabalho_dois.firebase.BackupWorker;
import com.example.trabalho_dois.firebase.FirebaseHelper;
import com.example.trabalho_dois.necessityList.ActivityNecessity;
import com.example.trabalho_dois.necessityList.ActivityRequired;
import com.example.trabalho_dois.necessityList.AddNecessity;
import com.example.trabalho_dois.necessityList.ClickListenerNecessity;
import com.example.trabalho_dois.necessityList.Necessity;
import com.example.trabalho_dois.necessityList.NecessityAdapter;
import com.example.trabalho_dois.repository.DataBase;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.concurrent.TimeUnit;

public class AdminActivity extends AppCompatActivity implements ClickListenerNecessity, ClickListenerDonation {
    private ActivityResultLauncher<Intent> launcher;
    private Button openNecessityList;
    private Button openDonationMade;
    private Button historyNecessity;
    private Button buttonFamilies;
    private Button openRequiredNecessity;
    private Button buttonBackup;
    private Button buttonRestore;
    private ImageButton buttonBack;
    private List<Necessity> necessityList = new ArrayList<>();
    private List<Necessity> necessityDoneList = new ArrayList<>();
    private List<Necessity> requiredList = new ArrayList<>();
    private List<Donation> donationList = new ArrayList<>();
    private DonationAdapter donationAdapter;
    private NecessityAdapter requiredAdapter;
    private NecessityAdapter necessityAdapter;
    private NecessityAdapter necessityDoneAdapter;
    private RecyclerView recyclerViewDone;
    private RecyclerView recyclerViewNeeded;
    private RecyclerView recyclerViewRequired;
    private RecyclerView recyclerViewDonation;
    private FirebaseHelper firebaseHelper;

    @Override
    protected void onCreate(Bundle savedInstance) {
        super.onCreate(savedInstance);
        setContentView(R.layout.admin_activity);
        
        firebaseHelper = new FirebaseHelper(this);
        
        initializeLauncher();
        config();
        observeData();
        
        schedulePeriodicBackup();
    }

    private void schedulePeriodicBackup() {
        PeriodicWorkRequest backupRequest = new PeriodicWorkRequest.Builder(BackupWorker.class, 24, TimeUnit.HOURS)
                .build();
        WorkManager.getInstance(this).enqueueUniquePeriodicWork(
                "backup_nuvem",
                ExistingPeriodicWorkPolicy.KEEP,
                backupRequest
        );
    }

    private void observeData() {
        DataBase.getInstance(this).necessityDAO().getFiveNeeded().observe(this, list -> {
            if (list != null) {
                necessityList.clear();
                necessityList.addAll(list);
                necessityAdapter.notifyDataSetChanged();
            }
        });

        DataBase.getInstance(this).necessityDAO().getFiveDone().observe(this, list -> {
            if (list != null) {
                necessityDoneList.clear();
                necessityDoneList.addAll(list);
                necessityDoneAdapter.notifyDataSetChanged();
            }
        });

        DataBase.getInstance(this).necessityDAO().getFiveSent().observe(this, list-> {
            if(list!=null){
                necessityDoneList.addAll(list);
                necessityAdapter.notifyDataSetChanged();
            }
        });

        DataBase.getInstance(this).necessityDAO().getFiveAsked().observe(this, list -> {
            if(list != null){
                requiredList.clear();
                requiredList.addAll(list);
                requiredAdapter.notifyDataSetChanged();
            }
        });

        DataBase.getInstance(this).donationDAO().getFive().observe(this, list-> {
            if(list!=null){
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
                    if (result.getResultCode() == MainActivity.RESULT_OK) {
                        // LiveData atualizará a UI automaticamente
                    }
                }
        );
    }

    private void config() {
        configRecycler();
        configButton();
    }

    private void configRecycler() {
        necessityAdapter = new NecessityAdapter(this, necessityList, this);
        recyclerViewNeeded = findViewById(R.id.recycler_donation_needed);
        recyclerViewNeeded.setAdapter(necessityAdapter);
        recyclerViewNeeded.setLayoutManager(new LinearLayoutManager(this));

        necessityDoneAdapter = new NecessityAdapter(this, necessityDoneList, this);
        recyclerViewDone = findViewById(R.id.recycler_donation_done);
        recyclerViewDone.setAdapter(necessityDoneAdapter);
        recyclerViewDone.setLayoutManager(new LinearLayoutManager(this));

        requiredAdapter = new NecessityAdapter(this, requiredList, this);
        recyclerViewRequired = findViewById(R.id.required_recycler_admin);
        recyclerViewRequired.setAdapter(requiredAdapter);
        recyclerViewRequired.setLayoutManager(new LinearLayoutManager(this));

        donationAdapter = new DonationAdapter(this, donationList, this);
        recyclerViewDonation = findViewById(R.id.donation_recycler_admin);
        recyclerViewDonation.setAdapter(donationAdapter);
        recyclerViewDonation.setLayoutManager(new LinearLayoutManager(this));
    }

    private void configButton() {
        openNecessityList = findViewById(R.id.button_open_necessity);
        openNecessityList.setOnClickListener(v -> {
            Intent intent = new Intent(this, AddNecessity.class);
            intent.putExtra("USER", "admin");
            launcher.launch(intent);
        });
        
        historyNecessity = findViewById(R.id.button_show_history);
        historyNecessity.setOnClickListener(v -> {
            Intent intent = new Intent(this, ActivityNecessity.class);
            intent.putExtra("type", "HISTORY");
            launcher.launch(intent);
        });

        buttonBack = findViewById(R.id.button_back_admin_activity);
        buttonBack.setOnClickListener(v -> finish());

        buttonFamilies = findViewById(R.id.button_families_accounts);
        buttonFamilies.setOnClickListener(v -> {
            Intent intent = new Intent(this, ActivityFamiliesAdmin.class);
            launcher.launch(intent);
        });

        openRequiredNecessity = findViewById(R.id.button_all_required);
        openRequiredNecessity.setOnClickListener(v-> {
            Intent intent = new Intent(this, ActivityNecessity.class);
            intent.putExtra("type", "REQUIRED");
            launcher.launch(intent);
        });

        openDonationMade = findViewById(R.id.button_all_donation);
        openDonationMade.setOnClickListener(v-> {
            Intent intent = new Intent(this, ActivityDonation.class);
            intent.putExtra("type", "DONE");
            launcher.launch(intent);
        });

        buttonBackup = findViewById(R.id.button_backup);
        buttonBackup.setOnClickListener(v -> firebaseHelper.backupData());

        buttonRestore = findViewById(R.id.button_restore);
        buttonRestore.setOnClickListener(v -> firebaseHelper.restoreData());
    }

    @Override
    public void onClickListenerNecessity(Necessity necessity) {
        Intent intent = new Intent(this, ActivityNecessity.class);
        if(necessity.getStatus()==Necessity.STATUS_ASKED){
            intent = new Intent(this, ActivityRequired.class);
        } else if(necessity.getStatus()==Necessity.STATUS_NEEDED) {
            intent.putExtra("type", "NEEDED");
        }else if(necessity.getStatus()==Necessity.STATUS_DONE){
            intent.putExtra("type", "HISTORY");
        }
        launcher.launch(intent);
    }

    private void addFalseData() {
        new Thread(() -> {
            DataBase.getInstance(this).necessityDAO().deleteAll();
            DataBase.getInstance(this).familiesDAO().deleteAll();
            Necessity obj1 = new Necessity("obj 1", new Date(), 3);
            obj1.setStatus(Necessity.STATUS_ASKED);
            DataBase.getInstance(this).necessityDAO().insert(obj1);
            DataBase.getInstance(this).necessityDAO().insert(new Necessity("obj 2", 2, 1));
            DataBase.getInstance(this).necessityDAO().insert(new Necessity("obj 3", 4, 3, new Date()));
            DataBase.getInstance(this).necessityDAO().insert(new Necessity("obj 4", new Date(), 5));
            Necessity obj5 = new Necessity("obj 5", new Date(), 5);
            obj5.setStatus(Necessity.STATUS_DONE);
            DataBase.getInstance(this).necessityDAO().insert(obj5);
            DataBase.getInstance(this).donationDAO().insert(new Donation("fralda", 4));
            
            List<String> nomes = new ArrayList<>(Arrays.asList("João Souza", "Maria Oliveira Souza", "Pedro Santos Souza"));
            DataBase.getInstance(this).familiesDAO().insert(new Families("Souza", nomes));
        }).start();
    }

    @Override
    public void onClickListenerDonation(Donation donation) {
        Intent intent = new Intent(this, ActivityDonation.class);
        launcher.launch(intent);
    }

    @Override
    public void onPointerCaptureChanged(boolean hasCapture) {
        super.onPointerCaptureChanged(hasCapture);
    }
}
