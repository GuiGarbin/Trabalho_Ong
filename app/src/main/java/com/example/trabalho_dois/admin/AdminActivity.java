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

import com.example.trabalho_dois.MainActivity;
import com.example.trabalho_dois.R;
import com.example.trabalho_dois.familiesList.ActivityFamiliesAdmin;
import com.example.trabalho_dois.familiesList.Families;
import com.example.trabalho_dois.necessityList.ActivityNecessity;
import com.example.trabalho_dois.necessityList.AddNecessity;
import com.example.trabalho_dois.necessityList.ClickListenerNecessity;
import com.example.trabalho_dois.necessityList.Necessity;
import com.example.trabalho_dois.necessityList.NecessityAdapter;
import com.example.trabalho_dois.repository.DataBase;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;

public class AdminActivity extends AppCompatActivity implements ClickListenerNecessity{
    private ActivityResultLauncher<Intent> launcher;
    private ClickListenerNecessity listenerNecessity;
    private Button openNecessityList;
    private Button openDoneList;
    private Button historyNecessity;
    private Button buttonFamilies;
    private ImageButton buttonBack;
    private List<Necessity> necessityList = new ArrayList<>();
    private List<Necessity> necessityDoneList = new ArrayList<>();
    private NecessityAdapter necessityAdapter;
    private RecyclerView recyclerViewNeeded;
    private NecessityAdapter necessityDoneAdapter;
    private RecyclerView recyclerViewDone;

    @Override
    protected void onCreate(Bundle savedInstance) {
        super.onCreate(savedInstance);
        setContentView(R.layout.admin_activity);
        initializeLauncher();
        config();
    }

    @Override
    protected void onResume(){
        super.onResume();
        config();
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

    private void config(){
        configRecycler();
        configButton();
    }

    private void configRecycler(){
        //configuracao dos itens necessarios
        necessityList = DataBase.getInstance(this).necessityDAO().getFiveNeeded();
        necessityAdapter = new NecessityAdapter(this,necessityList, this);
        recyclerViewNeeded = findViewById(R.id.recycler_donation_needed);
        recyclerViewNeeded.setAdapter(necessityAdapter);
        recyclerViewNeeded.setLayoutManager(new LinearLayoutManager(this));

        //configuracao dos itens ja feitos
        necessityDoneList = DataBase.getInstance(this).necessityDAO().getFiveDone();
        necessityDoneAdapter = new NecessityAdapter(this, necessityDoneList, this);
        recyclerViewDone = findViewById(R.id.recycler_donation_done);
        recyclerViewDone.setAdapter(necessityDoneAdapter);
        recyclerViewDone.setLayoutManager(new LinearLayoutManager(this));
    }

    private void configButton(){
        openNecessityList = findViewById(R.id.button_open_necessity);
        openNecessityList.setOnClickListener(v-> {
            Intent intent = new Intent(this, AddNecessity.class);
            launcher.launch(intent);
        });
        openDoneList = findViewById(R.id.button_show_all_done);

        historyNecessity = findViewById(R.id.button_show_history);
        historyNecessity.setOnClickListener(v-> {
            Intent intent = new Intent(this, ActivityNecessity.class);
            intent.putExtra("type", "HISTORY");
            launcher.launch(intent);
        });

        buttonBack = findViewById(R.id.button_back_admin_activity);
        buttonBack.setOnClickListener(v-> {
            finish();
        });

        buttonFamilies = findViewById(R.id.button_families_accounts);
        buttonFamilies.setOnClickListener(v-> {
            Intent intent = new Intent(this, ActivityFamiliesAdmin.class);
            launcher.launch(intent);
        });
    }

    @Override
    public void onClickListenerNecessity(Necessity necessity) {
        Intent intent = new Intent(this, ActivityNecessity.class);
        intent.putExtra("selected_item", necessity);

        if(necessity.isDone()){
            intent.putExtra("type", "DONE");
        } else {
            intent.putExtra("type", "NEEDED");
        }
        launcher.launch(intent);
    }

    private void addFalseData(){
        DataBase.getInstance(this).necessityDAO().deleteAll();
        DataBase.getInstance(this).familiesDAO().deleteAll();
        DataBase.getInstance(this).necessityDAO().insert(new Necessity("obj 1", new Date(), 3));
        DataBase.getInstance(this).necessityDAO().insert(new Necessity("obj 2", new Date(), 4));
        DataBase.getInstance(this).necessityDAO().insert(new Necessity("obj 3", new Date(), 1));
        DataBase.getInstance(this).necessityDAO().insert(new Necessity("obj 4", new Date(), 5));
        Necessity obj5 = new Necessity("obj 5", new Date(), 5);
        obj5.setDone(true);
        DataBase.getInstance(this).necessityDAO().insert(obj5);
        DataBase.getInstance(this).necessityDAO().insert(new Necessity("obj 6", new Date(), 5));
        DataBase.getInstance(this).necessityDAO().insert(new Necessity("obj 7", new Date(), 5));


        List<String> nomes = new ArrayList<>(Arrays.asList("João Souza", "Maria Oliveira Souza", "Pedro Santos Souza"));
        DataBase.getInstance(this).familiesDAO().insert(new Families("Souza", nomes));
    }
}
