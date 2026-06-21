package com.example.publictransportF115515.services;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import android.util.Log;

public class TransportUpdateService extends Service{
    private static final String TAG = "TransportService";

    @Override
    public void onCreate(){
        super.onCreate();

        Log.d(TAG,"Service sreated");
    }

    @Override
    public int onStartCommand(Intent intent, int flags, int startId){
        Log.d(TAG, "Service started");
        return START_STICKY;
    }

    @Override
    public void onDestroy() {
        super.onDestroy();

        Log.d(TAG, "Service stopped");
    }

    @Override
    public IBinder onBind(Intent intent) {
        return null;
    }
}

