package edu.cinec.salonappointment;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

public class adminlogin extends AppCompatActivity {

    EditText loginUsername, loginPassword;
    Button loginButton;

    // Hardcoded admin username and password
    private static final String ADMIN_USERNAME = "admin";
    private static final String ADMIN_PASSWORD = "admin123";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_adminlogin);

        loginUsername = findViewById(R.id.login_username);
        loginPassword = findViewById(R.id.login_password);
        loginButton = findViewById(R.id.login_button);

        loginButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (!validateUsername() | !validatePassword()) {
                    // Handle validation error
                } else {
                    checkUser();
                }
            }
        });
    }

    public Boolean validateUsername() {
        String val = loginUsername.getText().toString();
        if (val.isEmpty()) {
            loginUsername.setError("Username cannot be empty");
            return false;
        } else {
            loginUsername.setError(null);
            return true;
        }
    }

    public Boolean validatePassword() {
        String val = loginPassword.getText().toString();
        if (val.isEmpty()) {
            loginPassword.setError("Password cannot be empty");
            return false;
        } else {
            loginPassword.setError(null);
            return true;
        }
    }

    public void checkUser() {
        String enteredUsername = loginUsername.getText().toString().trim();
        String enteredPassword = loginPassword.getText().toString().trim();

        // Compare with hardcoded values
        if (enteredUsername.equals(ADMIN_USERNAME) && enteredPassword.equals(ADMIN_PASSWORD)) {
            // Hardcoded credentials are correct
            Toast.makeText(adminlogin.this, "Login Successful", Toast.LENGTH_SHORT).show();
            Intent intent = new Intent(adminlogin.this, dashboard.class);
            startActivity(intent);
        } else {
            // Hardcoded credentials are incorrect
            Toast.makeText(adminlogin.this, "Invalid Credentials", Toast.LENGTH_SHORT).show();
        }
    }
}
