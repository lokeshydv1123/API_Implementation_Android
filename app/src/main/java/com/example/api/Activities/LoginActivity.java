package com.example.api.Activities;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.api.R;

import java.util.Objects;

public class LoginActivity extends AppCompatActivity {

    TextView register;
    EditText email, password;
    Button login;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_login);
        register = findViewById(R.id.register_here);
        email = findViewById(R.id.email);
        password = findViewById(R.id.password);
        login = findViewById(R.id.btnlogin);

        register.setOnClickListener( view -> {
            Intent register = new Intent(LoginActivity.this, MainActivity.class);
            startActivity(register);
        });

        // Handle login button click
        login.setOnClickListener(view -> {
            Intent intent = new Intent(LoginActivity.this, HomeActivity.class);
            startActivity(intent);
        });

    }
}