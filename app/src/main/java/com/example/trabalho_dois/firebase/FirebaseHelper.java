package com.example.trabalho_dois.firebase;

import android.content.Context;
import android.util.Log;
import android.widget.Toast;

import com.example.trabalho_dois.donation.Donation;
import com.example.trabalho_dois.donnor.Donnor;
import com.example.trabalho_dois.families.Families;
import com.example.trabalho_dois.necessityList.Necessity;
import com.example.trabalho_dois.repository.DataBase;
import com.example.trabalho_dois.user.User;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.WriteBatch;

import java.util.List;

public class FirebaseHelper {
    private static final String TAG = "FirebaseHelper";
    private final FirebaseFirestore db = FirebaseFirestore.getInstance();
    private final Context context;
    private final DataBase localDb;

    public FirebaseHelper(Context context) {
        this.context = context;
        this.localDb = DataBase.getInstance(context);
    }

    public void backupData() {
        new Thread(() -> {
            try {
                WriteBatch batch = db.batch();

                List<Necessity> necessities = localDb.necessityDAO().getAllList();
                for (Necessity n : necessities) {
                    batch.set(db.collection("necessities").document(String.valueOf(n.getId())), n);
                }

                List<Donation> donations = localDb.donationDAO().getAllList();
                for (Donation d : donations) {
                    batch.set(db.collection("donations").document(String.valueOf(d.getId())), d);
                }

                List<Families> families = localDb.familiesDAO().getAllList();
                for (Families f : families) {
                    batch.set(db.collection("families").document(String.valueOf(f.getId())), f);
                }
                
                List<User> users = localDb.userDao().getAllList();
                for (User u : users) {
                    batch.set(db.collection("users").document(String.valueOf(u.getId())), u);
                }

                batch.commit().addOnSuccessListener(aVoid -> {
                    Log.d(TAG, "Backup successfully committed!");
                    Toast.makeText(context, "Backup concluído com sucesso!", Toast.LENGTH_SHORT).show();
                }).addOnFailureListener(e -> {
                    Log.w(TAG, "Error committing backup", e);
                });

            } catch (Exception e) {
                Log.e(TAG, "Error during backup", e);
            }
        }).start();
    }

    public void restoreData() {
        // Restore Necessities
        db.collection("necessities").get().addOnSuccessListener(queryDocumentSnapshots -> {
            List<Necessity> list = queryDocumentSnapshots.toObjects(Necessity.class);
            new Thread(() -> {
                for (Necessity n : list) {
                    localDb.necessityDAO().insert(n);
                }
            }).start();
        });

        db.collection("donations").get().addOnSuccessListener(queryDocumentSnapshots -> {
            List<Donation> list = queryDocumentSnapshots.toObjects(Donation.class);
            new Thread(() -> {
                for (Donation d : list) {
                    localDb.donationDAO().insert(d);
                }
            }).start();
        });

        db.collection("families").get().addOnSuccessListener(queryDocumentSnapshots -> {
            List<Families> list = queryDocumentSnapshots.toObjects(Families.class);
            new Thread(() -> {
                for (Families f : list) {
                    localDb.familiesDAO().insert(f);
                }
            }).start();
        });

        Toast.makeText(context, "Restauração iniciada...", Toast.LENGTH_SHORT).show();
    }
}
