package com.example.trabalho_dois.firebase;

import android.content.Context;

import androidx.annotation.NonNull;
import androidx.work.Worker;
import androidx.work.WorkerParameters;

public class BackupWorker extends Worker {
    public BackupWorker(@NonNull Context context, @NonNull WorkerParameters workerParams) {
        super(context, workerParams);
    }

    @NonNull
    @Override
    public Result doWork() {
        FirebaseHelper firebaseHelper = new FirebaseHelper(getApplicationContext());
        firebaseHelper.backupData();
        return Result.success();
    }
}
