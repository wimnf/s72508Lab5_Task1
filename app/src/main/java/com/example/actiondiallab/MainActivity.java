package com.example.actiondiallab;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText etPhone;
    Button btnDial;
    // --- Task 3: New Buttons ---
    Button btnPolice, btnAmbulance, btnFire;
    // ---------------------------

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Bind Views
        etPhone = findViewById(R.id.etPhone);
        btnDial = findViewById(R.id.btnDial);
        // --- Task 3: Bind New Buttons ---
        btnPolice = findViewById(R.id.btnPolice);
        btnAmbulance = findViewById(R.id.btnAmbulance);
        btnFire = findViewById(R.id.btnFire);
        // --------------------------------

        // The existing btnDial listener (incorporating Task 1 and Task 2 logic)
        btnDial.setOnClickListener(v -> {
            String phoneNumber = etPhone.getText().toString().trim();

            // Task 1: Default Number
            if (phoneNumber.isEmpty()) {
                phoneNumber = "999";
            }
            // Task 2: Country Code
            else if (phoneNumber.startsWith("0")) {
                phoneNumber = "+60" + phoneNumber.substring(1);
            }

            dialNumber(phoneNumber);
        });

        // --- Task 3: Set Listeners for Emergency Buttons ---
        btnPolice.setOnClickListener(v -> dialNumber("999"));
        btnAmbulance.setOnClickListener(v -> dialNumber("999"));
        btnFire.setOnClickListener(v -> dialNumber("994")); // Assuming 994 for Fire, 999 is common for Police/Ambulance/General Emergency
        // ----------------------------------------------------
    }

    // Reusable method to create and launch the ACTION_DIAL intent
    private void dialNumber(String phoneNumber) {
        Intent dialIntent = new Intent(Intent.ACTION_DIAL);
        // We do not need a check for an empty number here, as the callers ensure the number is a valid string.
        dialIntent.setData(Uri.parse("tel:" + phoneNumber));
        startActivity(dialIntent);
    }
}