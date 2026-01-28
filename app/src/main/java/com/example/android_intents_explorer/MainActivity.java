package com.example.android_intents_explorer;

import android.content.ComponentName;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

/**
 * MainActivity demonstrates various flavors of Android Intents.
 */
public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // 1. Activity to Activity (Explicit Intent)
        Button btnActivityToActivity = findViewById(R.id.btnActivityToActivity);
        btnActivityToActivity.setOnClickListener(v -> {
            // Explicit Intent: Specifying the exact class to start
            Intent intent = new Intent(MainActivity.this, SecondActivity.class);
            
            // Feature: Extra - Passing data to the next activity
            intent.putExtra("MESSAGE_KEY", "Hello from MainActivity!");
            
            // Feature: Flag - Clears the top of the stack if the activity is already running
            intent.setFlags(Intent.FLAG_ACTIVITY_SINGLE_TOP);
            
            startActivity(intent);
        });

        // 2. Activity to Service (Explicit Intent)
        Button btnActivityToService = findViewById(R.id.btnActivityToService);
        btnActivityToService.setOnClickListener(v -> {
            // Explicit Intent to start a service
            Intent intent = new Intent(MainActivity.this, MyService.class);
            
            // Feature: Extra - Passing task data
            intent.putExtra("TASK_KEY", "Perform Background Task #1");
            
            startService(intent);
        });

        // 3. Activity to System App (Implicit Intent with Action + Data)
        Button btnActivityToSystemApp = findViewById(R.id.btnActivityToSystemApp);
        btnActivityToSystemApp.setOnClickListener(v -> {
            // Feature: Action - Intent.ACTION_VIEW
            // Feature: Data - Uri.parse("https://...")
            Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse("https://www.google.com"));
            
            // Feature: Category - Browsable (usually implicit, but can be added)
            intent.addCategory(Intent.CATEGORY_BROWSABLE);
            
            // Verify there is an app to handle this intent
            if (intent.resolveActivity(getPackageManager()) != null) {
                startActivity(intent);
            } else {
                Toast.makeText(this, "No browser found", Toast.LENGTH_SHORT).show();
            }
        });

        // 4. Activity to Other App (Implicit Intent targeting a package)
        Button btnActivityToOtherApp = findViewById(R.id.btnActivityToOtherApp);
        btnActivityToOtherApp.setOnClickListener(v -> {
            // Example: Opening WhatsApp if installed. 
            // This is an implicit intent where we "suggest" a package or use a URI scheme.
            try {
                Intent intent = new Intent(Intent.ACTION_VIEW);
                intent.setData(Uri.parse("https://api.whatsapp.com/send?text=Hello"));
                // Feature: Package targeting
                intent.setPackage("com.whatsapp");
                startActivity(intent);
            } catch (Exception e) {
                Toast.makeText(this, "WhatsApp not installed", Toast.LENGTH_SHORT).show();
                // Fallback: Open Play Store for WhatsApp
                Intent playStoreIntent = new Intent(Intent.ACTION_VIEW, Uri.parse("market://details?id=com.whatsapp"));
                startActivity(playStoreIntent);
            }
        });

        // 5. Activity to Broadcast (Custom Broadcast)
        Button btnActivityToBroadcast = findViewById(R.id.btnActivityToBroadcast);
        btnActivityToBroadcast.setOnClickListener(v -> {
            // Feature: Action - Custom defined action
            Intent intent = new Intent();
            intent.setAction("com.example.android_intents_explorer.MY_CUSTOM_ACTION");
            
            // Feature: Extra - Data for the receiver
            intent.putExtra("BROADCAST_DATA", "Broadcast received successfully!");
            
            // In Android 8.0+, implicit broadcasts are limited. 
            // For internal app broadcasts, we should use explicit components or LocalBroadcastManager, 
            // but to demonstrate the "Broadcast" concept, we'll set the component/package.
            intent.setPackage(getPackageName());
            
            sendBroadcast(intent);
            Toast.makeText(this, "Broadcast Sent", Toast.LENGTH_SHORT).show();
        });
    }
}
