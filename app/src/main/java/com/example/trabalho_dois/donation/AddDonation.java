package com.example.trabalho_dois.donation;

import android.app.AlarmManager;
import android.app.DatePickerDialog;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;

import com.example.trabalho_dois.R;
import com.example.trabalho_dois.firebase.NotificationLocal;
import com.example.trabalho_dois.repository.DataBase;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;

public class AddDonation extends AppCompatActivity {
    private EditText name;
    private EditText quantity;
    private EditText dateEditText;
    private Button buttonSave;
    private Donation donation;
    private Donation editDonation;
    private final Calendar calendar = Calendar.getInstance();

    @Override
    protected void onCreate(Bundle savedInstance){
        super.onCreate(savedInstance);
        setContentView(R.layout.activity_add_donation);
        configs();
    }

    private void configs(){
        name = findViewById(R.id.add_name_donation);
        quantity = findViewById(R.id.add_quantity_donation);
        dateEditText = findViewById(R.id.add_date_donation);

        donation = (Donation) getIntent().getSerializableExtra("NOVO_ITEM");
        editDonation = (Donation) getIntent().getSerializableExtra("OBJETO_PARA_EDITAR");

        if(editDonation != null){
            name.setText(editDonation.getName());
            quantity.setText(String.valueOf(editDonation.getQuantity()));
            if (editDonation.getDate() != null) {
                calendar.setTime(editDonation.getDate());
                updateLabel();
            }
        }

        dateEditText.setOnClickListener(v -> showDatePicker());
        configButton();
    }

    private void showDatePicker() {
        new DatePickerDialog(this, (view, year, month, dayOfMonth) -> {
            calendar.set(Calendar.YEAR, year);
            calendar.set(Calendar.MONTH, month);
            calendar.set(Calendar.DAY_OF_MONTH, dayOfMonth);
            updateLabel();
        }, calendar.get(Calendar.YEAR), calendar.get(Calendar.MONTH), calendar.get(Calendar.DAY_OF_MONTH)).show();
    }

    private void updateLabel() {
        String format = "dd/MM/yyyy";
        SimpleDateFormat sdf = new SimpleDateFormat(format, Locale.getDefault());
        dateEditText.setText(sdf.format(calendar.getTime()));
    }

    private void configButton(){
        buttonSave = findViewById(R.id.button_save_donation);
        buttonSave.setOnClickListener(v->{
            if(checkInfo()){
                saveDonation();
            }
        });
    }

    private void saveDonation(){
        String nameS = name.getText().toString().trim();
        int quan = Integer.parseInt(quantity.getText().toString().trim());

        if(donation != null){
            donation.setName(nameS);
            donation.setQuantity(quan);
            donation.setDate(calendar.getTime());
            
            scheduleNotification(donation);

            Intent intent = new Intent();
            intent.putExtra("ITEM_DEVOLVIDO", donation);
            runOnUiThread(() -> {
                setResult(RESULT_OK, intent);
                finish();
            });
            return;
        } else if(editDonation != null){
            editDonation.setName(nameS);
            editDonation.setQuantity(quan);
            editDonation.setDate(calendar.getTime());

            new Thread(() -> {
                DataBase.getInstance(this).donationDAO().update(editDonation);
                scheduleNotification(editDonation);
                runOnUiThread(this::finish);
            }).start();
            return;
        }

        Donation newDonation = new Donation(nameS, quan);
        newDonation.setDate(calendar.getTime());
        new Thread(() -> {
            long id = DataBase.getInstance(this).donationDAO().insert(newDonation);
            newDonation.setId((int) id);
            scheduleNotification(newDonation);
            runOnUiThread(() -> {
                setResult(RESULT_OK);
                finish();
            });
        }).start();
    }

    private void scheduleNotification(Donation d) {
        Intent intent = new Intent(this, NotificationLocal.class);
        intent.putExtra("DONATION_NAME", d.getName());
        PendingIntent pendingIntent = PendingIntent.getBroadcast(
                this, d.getId(), intent, PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE);

        AlarmManager alarmManager = (AlarmManager) getSystemService(Context.ALARM_SERVICE);
        if (alarmManager != null) {
            alarmManager.set(AlarmManager.RTC_WAKEUP, calendar.getTimeInMillis(), pendingIntent);
        }
    }

    private boolean checkInfo(){
        String nameS = name.getText().toString().trim();
        String quantityS = quantity.getText().toString().trim();
        String dateS = dateEditText.getText().toString().trim();
        
        return !nameS.isEmpty() && !quantityS.isEmpty() && !dateS.isEmpty();
    }
}
