package com.example.android_intents_explorer;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

/**
 * SecondActivity receives and displays data passed from MainActivity.
 */
public class SecondActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_second);

        TextView tvReceivedMessage = findViewById(R.id.tvReceivedMessage);

        // Retrieve the Intent that started this activity
        Intent intent = getIntent();
        
        // Extract the message using the key provided in MainActivity
        if (intent != null && intent.hasExtra("MESSAGE_KEY")) {
            String message = intent.getStringExtra("MESSAGE_KEY");
            tvReceivedMessage.setText(message);
        }
    }
}
