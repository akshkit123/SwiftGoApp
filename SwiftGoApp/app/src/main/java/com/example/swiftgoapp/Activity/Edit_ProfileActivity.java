package com.example.swiftgoapp.Activity;

import android.content.Intent;
import android.os.Bundle;
import android.view.Window;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.swiftgoapp.R;
import com.example.swiftgoapp.api.Login_Register_Api;

public class Edit_ProfileActivity extends AppCompatActivity {

    ImageView imgEditProfile;
    Button btnEditProfile;
String Path;
    EditText etUsername, etEmail, etPhoneNumber;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_edit_profile);


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        Window window = getWindow();
        window.setStatusBarColor(ContextCompat.getColor(this, R.color.lightgreen));

        imgEditProfile = findViewById(R.id.imgEditProfile);
        btnEditProfile = findViewById(R.id.btnEditProfile);
        etEmail=findViewById(R.id.etEmail);
        etUsername=findViewById(R.id.etUsername);
        etPhoneNumber=findViewById(R.id.etPhoneNumber);

        btnEditProfile.setOnClickListener(v -> {

            String name=etUsername.getText().toString();
            String email=etEmail.getText().toString();
            String phone=etPhoneNumber.getText().toString();

            if (name.trim().length()==0 || email.trim().length()==0 || phone.trim().length()==0){
                Toast.makeText(this, "Please fill all the fields", Toast.LENGTH_SHORT).show();

            }else {

                new Login_Register_Api().edit_user(this,name, "none",email,phone);

                Intent i1 = new Intent(Edit_ProfileActivity.this, ProfileActivity.class);
                startActivity(i1);
            }


        });

        imgEditProfile.setOnClickListener(v -> {
            Intent i1 = new Intent(Edit_ProfileActivity.this, ProfileActivity.class);
            startActivity(i1);

        });
    }
}