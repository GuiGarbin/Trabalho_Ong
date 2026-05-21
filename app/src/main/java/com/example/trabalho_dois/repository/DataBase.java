package com.example.trabalho_dois.repository;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.room.TypeConverters;

import com.example.trabalho_dois.donnor.Donnor;
import com.example.trabalho_dois.donnor.DonnorDAO;
import com.example.trabalho_dois.donnor.donation.Donation;
import com.example.trabalho_dois.donnor.donation.DonationDAO;
import com.example.trabalho_dois.familiesList.Families;
import com.example.trabalho_dois.familiesList.FamiliesDAO;
import com.example.trabalho_dois.necessityList.Necessity;
import com.example.trabalho_dois.necessityList.NecessityDAO;
import com.example.trabalho_dois.user.User;
import com.example.trabalho_dois.user.UserDAO;

@Database(entities = {Necessity.class, Families.class, Donation.class, User.class, Donnor.class},
        version = 10, exportSchema=false)
@TypeConverters({Converter.class})
public abstract class DataBase extends RoomDatabase{

    public abstract NecessityDAO necessityDAO();
    public abstract FamiliesDAO familiesDAO();
    public abstract DonationDAO donationDAO();
    public abstract UserDAO userDao();
    public abstract DonnorDAO donnorDAO();

    private static DataBase INSTANCE;

    public static DataBase getInstance(Context context) {
        if (INSTANCE == null) {
            // Se não existe, cria o banco
            synchronized (DataBase.class) {
                if (INSTANCE == null) {
                    INSTANCE = Room.databaseBuilder(context.getApplicationContext(),
                                    DataBase.class, "necessity_list_database") // Nome do arquivo
                            .allowMainThreadQueries() // PERMISSÃO TEMPORÁRIA (Para facilitar agora)
                            .fallbackToDestructiveMigration() // Se mudar o banco, apaga e recria (útil em dev)
                            .build();
                }
            }
        }
        return INSTANCE;
    }
}
