package com.example.trabalho_dois.repository;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.room.TypeConverters;

import com.example.trabalho_dois.necessityList.Necessity;
import com.example.trabalho_dois.necessityList.NecessityDAO;

@Database(entities = {Necessity.class}, version = 3, exportSchema=false)
@TypeConverters({Converter.class})
public abstract class DataBase extends RoomDatabase{

    public abstract NecessityDAO necessityDAO();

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
