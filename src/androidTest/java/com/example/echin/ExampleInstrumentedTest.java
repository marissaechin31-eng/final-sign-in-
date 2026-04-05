package com.example.echin;

import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class ForgotPasswordActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_forgot_password);

        // Example toast, replace with your actual forgot password UI & logic
        Toast.makeText(this, "Forgot Password Screen", Toast.LENGTH_SHORT).show();
    }
}

