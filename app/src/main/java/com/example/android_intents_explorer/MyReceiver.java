package com.example.android_intents_explorer;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.widget.Toast;

/**
 * MyReceiver demonstrates receiving a custom broadcast Intent.
 */
public class MyReceiver extends BroadcastReceiver {

    @Override
    public void onReceive(Context context, Intent intent) {
        // Retrieve data from Intent Extras
        if (intent != null && intent.hasExtra("BROADCAST_DATA")) {
            String data = intent.getStringExtra("BROADCAST_DATA");
            Toast.makeText(context, "BroadcastReceiver: " + data, Toast.LENGTH_LONG).show();
        }
    }
}
