package com.example.myapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class userprofile extends AppCompatActivity {

    TextView displayInfo;
    Button loginButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_userprofile);

        // Apply system bars padding
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Initialize login button
        loginButton = findViewById(R.id.mainhome); // match the button ID in XML
        loginButton.setOnClickListener(v -> {
            Intent intent = new Intent(userprofile.this, MainActivity.class);
            startActivity(intent);
            finish(); // Close user profile
        });

        // Get data from Intent
        String fName = getIntent().getStringExtra("firstName");
        String lName = getIntent().getStringExtra("lastName");
        String uName = getIntent().getStringExtra("username");
        String eMail = getIntent().getStringExtra("email");

        // Display user info in a TextView
        displayInfo = findViewById(R.id.display_info); // Add this TextView in XML
        String info = "First Name: " + fName + "\n" +
                "Last Name: " + lName + "\n" +
                "Username: " + uName + "\n" +
                "Email: " + eMail;

        displayInfo.setText(info);
    }
}
