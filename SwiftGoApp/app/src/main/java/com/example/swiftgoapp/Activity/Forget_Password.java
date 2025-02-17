package com.example.swiftgoapp.Activity;

import android.content.Intent;
import android.os.Bundle;
import android.view.Window;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.swiftgoapp.R;

public class Forget_Password extends AppCompatActivity {

    EditText etOldPassword,etNewPassword,etConfirmPassword;
    ImageView imgChangePassword;

    Button btnChangePassword;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_forget_password);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        Window window = getWindow();
        window.setStatusBarColor(ContextCompat.getColor(this, R.color.lightgreen));

        ImageView imgChangePassword = findViewById(R.id.imgChangePassword);
        EditText etOldPassword = findViewById(R.id.etOldPassword);
        EditText etNewPassword = findViewById(R.id.etNewPassword);
        EditText etConfirmPassword = findViewById(R.id.etConfirmPassword);
        Button btnChangePassword = findViewById(R.id.btnChangePassword);

        imgChangePassword.setOnClickListener(v -> {
            Intent i1 = new Intent(Forget_Password.this, ProfileActivity.class);
            startActivity(i1);
        });
        btnChangePassword.setOnClickListener(v -> {
            Intent i1 = new Intent(Forget_Password.this, ProfileActivity.class);
            startActivity(i1);
        });

    }
}