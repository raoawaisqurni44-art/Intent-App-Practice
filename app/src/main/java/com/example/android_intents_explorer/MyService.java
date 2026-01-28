package com.example.android_intents_explorer;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import android.widget.Toast;

import androidx.annotation.Nullable;

/**
 * MyService demonstrates receiving data via an Intent to a Service.
 */
public class MyService extends Service {

    @Override
    public int onStartCommand(Intent intent, int flags, int startId) {
        // Retrieve data from Intent Extras
        if (intent != null && intent.hasExtra("TASK_KEY")) {
            String task = intent.getStringExtra("TASK_KEY");
            Toast.makeText(this, "Service received task: " + task, Toast.LENGTH_SHORT).show();
        }

        // Stop the service after showing the toast to avoid it running forever
        stopSelf();
        
        return START_NOT_STICKY;
    }

    @Nullable
    @Override
    public IBinder onBind(Intent intent) {
        return null; // We are not binding to this service
    }
}
