package com.example.myapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.activity.EdgeToEdge;

public class MainActivity extends AppCompatActivity {

    EditText usernameEdit, passwordEdit;
    Button loginButton, signupButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        // Apply system bars padding
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Initialize fields
        usernameEdit = findViewById(R.id.username);
        passwordEdit = findViewById(R.id.password_toggle);

        loginButton = findViewById(R.id.button);
        signupButton = findViewById(R.id.button2);

        // Login button click → validate credentials (example)
        loginButton.setOnClickListener(v -> {
            String username = usernameEdit.getText().toString().trim();
            String password = passwordEdit.getText().toString();

            if (username.isEmpty() || password.isEmpty()) {
                Toast.makeText(MainActivity.this, "Please enter username and password", Toast.LENGTH_SHORT).show();
            } else {
                // Simple hardcoded validation example
                if (username.equals("amarabibi") && password.equals("1234")) {
                    Toast.makeText(MainActivity.this, "Login successful!", Toast.LENGTH_SHORT).show();
                    // You can navigate to another page here if you have a home screen
                } else {
                    Toast.makeText(MainActivity.this, "Invalid username or password", Toast.LENGTH_SHORT).show();
                }
            }
        });

        // SignUp button click → navigate to signup page
        signupButton.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, signup.class); // Use your signup activity class here
            startActivity(intent);
        });
        loginButton.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, home.class); // Use your signup activity class here
            startActivity(intent);
        });
    }
}
