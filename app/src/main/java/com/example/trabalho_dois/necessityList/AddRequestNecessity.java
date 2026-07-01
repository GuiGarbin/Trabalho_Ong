package com.example.trabalho_dois.necessityList;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.trabalho_dois.R;
import com.example.trabalho_dois.donation.AddDonation;
import com.example.trabalho_dois.donation.ClickListenerDonation;
import com.example.trabalho_dois.donation.Donation;
import com.example.trabalho_dois.donation.DonationAdapter;
import com.example.trabalho_dois.firebase.NotificationLocal;
import com.example.trabalho_dois.repository.DataBase;

import java.util.ArrayList;
import java.util.List;

public class AddRequestNecessity extends AppCompatActivity implements ClickListenerNecessity, ClickListenerDonation {
    private ActivityResultLauncher<Intent> launcher;
    private RecyclerView recyclerView;
    private NecessityAdapter necessityAdapter;
    private DonationAdapter donationAdapter;
    private List<Donation> donationList = new ArrayList<>();
    private List<Necessity> necessityList = new ArrayList<>();
    private Button button_add_item;
    private Button button_save_request;
    private String userRole;
    private int idFamily;

    @Override
    protected void onCreate(Bundle savedInstance){
        super.onCreate(savedInstance);
        setContentView(R.layout.activity_do_request);
        initializeLauncher();
        userRole  = getIntent().getStringExtra("USER");
        idFamily = getIntent().getIntExtra("ID", -1);
        configButton();
        if("donor".equals(userRole)){
            configsDonation();
        } else if("family".equals(userRole)){
            configsNecessity();
        } else {
            finish();
        }
    }

    private void configsDonation(){
        donationAdapter = new DonationAdapter(this, donationList, this);
        recyclerView = findViewById(R.id.recycler_request);
        recyclerView.setAdapter(donationAdapter);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
    }

    private void configsNecessity(){
        necessityAdapter = new NecessityAdapter(this, necessityList, this);
        recyclerView = findViewById(R.id.recycler_request);
        recyclerView.setAdapter(necessityAdapter);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
    }

    private void configButton(){
        button_add_item = findViewById(R.id.button_add_item_request);
        button_add_item.setOnClickListener(v-> {
            if(userRole.equals("family")){
                Intent intent = new Intent(this, AddNecessity.class);
                intent.putExtra("NOVO_ITEM", new Necessity());
                intent.putExtra("USER", "family");
                intent.putExtra("ID", idFamily);
                launcher.launch(intent);
            } else if (userRole.equals("donor")) {
                Intent intent = new Intent(this, AddDonation.class);
                intent.putExtra("NOVO_ITEM", new Donation());
                launcher.launch(intent);
            }
        });

        button_save_request = findViewById(R.id.button_save_request);
        button_save_request.setOnClickListener(v-> {
            if(userRole.equals("family")){
                if(!necessityList.isEmpty()){
                    saveRequest();
                } else {
                    finish();
                }
            } else if(userRole.equals("donor")) {
                if(!donationList.isEmpty()){
                    saveRequest();
                } else {
                    finish();
                }
            }

        });
    }

    private void scheduleDonationNotification(Donation donation) {
        if (donation.getDate() == null) return;

        Intent intent = new Intent(this, NotificationLocal.class);
        PendingIntent pendingIntent = PendingIntent.getBroadcast(
                this, donation.getId(), intent, PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE
        );

        AlarmManager alarmManager = (AlarmManager) getSystemService(Context.ALARM_SERVICE);
        if (alarmManager != null) {
            long triggerTime = donation.getDate().getTime() - (24 * 60 * 60 * 1000);
            
            if (triggerTime < System.currentTimeMillis()) {
                triggerTime = System.currentTimeMillis() + 10000;
            }

            alarmManager.set(AlarmManager.RTC_WAKEUP, triggerTime, pendingIntent);
        }
    }

    private void saveRequest(){
        if(userRole.equals("family")){
            new Thread(()-> {
                for(Necessity n : necessityList){
                    n.setIdFamily(idFamily);
                    n.setStatus(Necessity.STATUS_ASKED);
                    DataBase.getInstance(this).necessityDAO().insert(n);
                }
                runOnUiThread(this::finish);
            }).start();
        } else if(userRole.equals("donor")){
            new Thread(()-> {
                for(Donation d : donationList){
                    long id = DataBase.getInstance(this).donationDAO().insert(d);
                    d.setId((int) id);
                    scheduleDonationNotification(d);
                }
                runOnUiThread(this::finish);
            }).start();
        }
    }

    private void initializeLauncher() {
        launcher = registerForActivityResult(
                new ActivityResultContracts.StartActivityForResult(),
                result -> {
                    if(result.getResultCode()==RESULT_OK && userRole.equals("family")){
                        Necessity itemDevolvido = (Necessity) result.getData().getSerializableExtra("ITEM_DEVOLVIDO");
                        if(itemDevolvido!=null){
                            if(!necessityList.contains(itemDevolvido)){
                                necessityList.add(itemDevolvido);
                            }
                            necessityAdapter.notifyDataSetChanged();
                        }
                    } else if (result.getResultCode() == RESULT_OK && userRole.equals("donor")) {
                        Donation itemDevolvido = (Donation) result.getData().getSerializableExtra("ITEM_DEVOLVIDO");
                        if(itemDevolvido!=null){
                            if(!donationList.contains(itemDevolvido)){
                                donationList.add(itemDevolvido);
                            }
                            donationAdapter.notifyDataSetChanged();
                        }
                    }
                }
        );
    }

    @Override
    public void onClickListenerNecessity(Necessity necessity) {
        new AlertDialog.Builder(this)
                .setTitle("Gerenciar Solicitação")
                .setMessage("O que deseja fazer com: " + necessity.getName() + "?")
                .setPositiveButton("Excluir", (dialog, which) -> {
                    necessityList.remove(necessity);
                    necessityAdapter.notifyDataSetChanged();
                })
                .setNegativeButton("Editar", (dialog, which) -> {
                    Intent intent = new Intent(this, AddNecessity.class);
                    intent.putExtra("OBJETO_PARA_EDITAR", necessity);
                    intent.putExtra("USER", "family");
                    launcher.launch(intent);
                })
                .show();
    }

    @Override
    public void onClickListenerDonation(Donation donation) {
        new AlertDialog.Builder(this)
                .setTitle("Gerenciar Doacao")
                .setMessage("O que deseja fazer com: " + donation.getName() + "?")
                .setPositiveButton("Excluir", (dialog, which) -> {
                    donationList.remove(donation);
                    donationAdapter.notifyDataSetChanged();
                })
                .setNegativeButton("Editar", (dialog, which) -> {
                    Intent intent = new Intent(this, AddDonation.class);
                    intent.putExtra("OBJETO_PARA_EDITAR", donation);
                    launcher.launch(intent);
                })
                .show();
    }
}
