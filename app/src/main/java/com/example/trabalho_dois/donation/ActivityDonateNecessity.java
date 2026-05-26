package com.example.trabalho_dois.donation;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.LiveData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.trabalho_dois.R;
import com.example.trabalho_dois.necessityList.ClickListenerNecessity;
import com.example.trabalho_dois.necessityList.Necessity;
import com.example.trabalho_dois.necessityList.NecessityAdapter;
import com.example.trabalho_dois.repository.DataBase;

import java.util.ArrayList;
import java.util.List;

public class ActivityDonateNecessity extends AppCompatActivity implements ClickListenerNecessity {
    private List<Necessity> listNecessity = new ArrayList<>();
    private NecessityAdapter necessityAdapter;
    private RecyclerView recyclerView;
    private TextView name;
    private Donation donation;

    protected void onCreate(Bundle savedInstance){
        super.onCreate(savedInstance);
        setContentView(R.layout.activity_donate_necessity);
        configs();
        observeData();
    }

    private void configs(){
        necessityAdapter = new NecessityAdapter(this, listNecessity, this);
        recyclerView = findViewById(R.id.recycler_donate_necessity);
        recyclerView.setAdapter(necessityAdapter);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        name = findViewById(R.id.header_donate_necessity);
        donation = (Donation) getIntent().getSerializableExtra("DOACAO");
        name.setText(donation.getName());
    }

    private void observeData() {
        DataBase db = DataBase.getInstance(this);
        LiveData<List<Necessity>> liveData = db.necessityDAO().getAllNeeded();
        liveData.observe(this, list -> {
            if (list != null) {
                listNecessity.clear();
                listNecessity.addAll(list);
                necessityAdapter.notifyDataSetChanged();
            }
        });
    }

    @Override
    public void onPointerCaptureChanged(boolean hasCapture) {
        super.onPointerCaptureChanged(hasCapture);
    }

    @Override
    public void onClickListenerNecessity(Necessity necessity) {
        donation.setStatus(Donation.STATUS_DONE);
        donation.setIdNecessity(necessity.getId());
        necessity.setStatus(Necessity.STATUS_SENT);

        new Thread(()-> {
            DataBase.getInstance(this).donationDAO().update(donation);
            DataBase.getInstance(this).necessityDAO().update(necessity);
        }).start();
        finish();
    }
}
