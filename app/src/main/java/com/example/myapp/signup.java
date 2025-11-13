package com.example.myapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class signup extends AppCompatActivity {

    EditText firstName, lastName, username, email, password, confirmPassword;
    Button submitButton, signInButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_signup);

        // Apply system bars padding
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Initialize fields
        firstName = findViewById(R.id.firstname);
        lastName = findViewById(R.id.lastname);
        username = findViewById(R.id.username);
        email = findViewById(R.id.email);
        password = findViewById(R.id.password);
        confirmPassword = findViewById(R.id.confirmpassword);

        submitButton = findViewById(R.id.profile);
        signInButton = findViewById(R.id.button2);

        // Submit button click → send data to UserProfile
        submitButton.setOnClickListener(v -> {
            String fName = firstName.getText().toString().trim();
            String lName = lastName.getText().toString().trim();
            String uName = username.getText().toString().trim();
            String eMail = email.getText().toString().trim();
            String pwd = password.getText().toString();
            String confirmPwd = confirmPassword.getText().toString();

            // Validation
            if (fName.isEmpty() || lName.isEmpty() || uName.isEmpty() || eMail.isEmpty() || pwd.isEmpty() || confirmPwd.isEmpty()) {
                Toast.makeText(signup.this, "Please fill all fields", Toast.LENGTH_SHORT).show();
            } else if (!pwd.equals(confirmPwd)) {
                Toast.makeText(signup.this, "Passwords do not match", Toast.LENGTH_SHORT).show();
            } else {
                // Send data to UserProfile
                Intent intent = new Intent(signup.this, userprofile.class);
                intent.putExtra("firstName", fName);
                intent.putExtra("lastName", lName);
                intent.putExtra("username", uName);
                intent.putExtra("email", eMail);
                startActivity(intent);
            }
        });

        // SignIn button click → go back to MainActivity
        signInButton.setOnClickListener(v -> {
            Intent intent = new Intent(signup.this, MainActivity.class);
            startActivity(intent);
            finish();
        });
    }
}
