package com.example.trabalho_dois.necessityList;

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
import com.example.trabalho_dois.repository.DataBase;

import java.util.ArrayList;
import java.util.List;

public class AddRequestNecessity extends AppCompatActivity implements ClickListenerNecessity{
    private ActivityResultLauncher<Intent> launcher;
    private RecyclerView recyclerView;
    private NecessityAdapter necessityAdapter;
    private List<Necessity> necessityList = new ArrayList<>();
    private Button button_add_item;
    private Button button_save_request;

    @Override
    protected void onCreate(Bundle savedInstance){
        super.onCreate(savedInstance);
        setContentView(R.layout.activity_do_request);
        initializeLauncher();
        configs();
    }

    @Override
    protected void onResume(){
        super.onResume();
    }

    private void configs(){
        configButton();

        necessityAdapter = new NecessityAdapter(this, necessityList, this);
        recyclerView = findViewById(R.id.recycler_request);
        recyclerView.setAdapter(necessityAdapter);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
    }

    private void configButton(){
        button_add_item = findViewById(R.id.button_add_item_request);
        button_add_item.setOnClickListener(v-> {
            Intent intent = new Intent(this, AddNecessity.class);
            intent.putExtra("NOVO_ITEM", new Necessity());
            launcher.launch(intent);
        });

        button_save_request = findViewById(R.id.button_save_request);
        button_save_request.setOnClickListener(v-> {
            if(!necessityList.isEmpty()){
                saveRequest();
            } else {
                finish();
            }
        });
    }

    private void saveRequest(){
        new Thread(()-> {
            int id = getIntent().getIntExtra("ID", -1);
            for(Necessity n : necessityList){
                n.setIdFamily(id);
                n.setStatus(Necessity.STATUS_ASKED);
                DataBase.getInstance(this).necessityDAO().insert(n);
            }
            runOnUiThread(this::finish);
        }).start();
    }

    private void initializeLauncher() {
        launcher = registerForActivityResult(
                new ActivityResultContracts.StartActivityForResult(),
                result -> {
                    if(result.getResultCode()==RESULT_OK){
                        Necessity itemDevolvido = (Necessity) result.getData().getSerializableExtra("ITEM_DEVOLVIDO");
                        if(itemDevolvido!=null){
                            if(!necessityList.contains(itemDevolvido)){
                                necessityList.add(itemDevolvido);
                            }
                            necessityAdapter.notifyDataSetChanged();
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
    public void onPointerCaptureChanged(boolean hasCapture) {
        super.onPointerCaptureChanged(hasCapture);
    }
}
