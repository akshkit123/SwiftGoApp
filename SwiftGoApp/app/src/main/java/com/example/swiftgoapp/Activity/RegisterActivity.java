package com.example.swiftgoapp.Activity;

import android.content.Intent;
import android.os.Bundle;
import android.util.Patterns;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import com.example.swiftgoapp.R;

public class RegisterActivity extends AppCompatActivity {

    EditText etRgUser,etRgEmail,etRgPassword,etConPassword;
    Button btnReg;

    TextView txtLogin;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_register);


        etRgUser=findViewById(R.id.etRgUser);
        etRgEmail=findViewById(R.id.etRgEmail);
        etRgPassword=findViewById(R.id.etRgPwd);
        etConPassword=findViewById(R.id.etrgConPwd);
        btnReg=findViewById(R.id.btn_rgstr);
        txtLogin=findViewById(R.id.txtLog);

        txtLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(RegisterActivity.this,LoginActivity.class);
                startActivity(intent);
            }
        });

        btnReg.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String username = etRgUser.getText().toString().trim();
                String email = etRgEmail.getText().toString().trim();
                String password = etRgPassword.getText().toString().trim();
                String confirmpassword = etConPassword.getText().toString().trim();

                if (username.isEmpty()) {
                    Toast.makeText(RegisterActivity.this, "Username is required", Toast.LENGTH_SHORT).show();
                } else if (email.isEmpty()|| !Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                    Toast.makeText(RegisterActivity.this, "Enter a valid email", Toast.LENGTH_SHORT).show();
                } else if (password.isEmpty() || password.length() < 6) {
                    Toast.makeText(RegisterActivity.this, "Password must be at least 6 characters", Toast.LENGTH_SHORT).show();
                } else if (!password.equals(confirmpassword)) {
                    Toast.makeText(RegisterActivity.this, "Passwords do not match", Toast.LENGTH_SHORT).show();
                } else {

//                    SharedPreferences preferences = getSharedPreferences("user_session", MODE_PRIVATE);
//                    SharedPreferences.Editor editor = preferences.edit();
//                    editor.putBoolean("isLoggedIn", true);
//                    editor.apply();
//
//                    Intent intent = new Intent(RegisterActivity.this, HomeActivity.class);
//                    intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
//                    startActivity(intent);

                     Intent intent = new Intent(RegisterActivity.this, MobileActivity.class);
                    intent.putExtra("username", username);
                    intent.putExtra("email", email);
                   intent.putExtra("password", password);
                    startActivity(intent);
                }
            }
        });

    }
}