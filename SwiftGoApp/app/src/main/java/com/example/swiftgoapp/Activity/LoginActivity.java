package com.example.swiftgoapp.Activity;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import com.example.swiftgoapp.R;
import com.example.swiftgoapp.api.Login_Register_Api;

public class LoginActivity extends AppCompatActivity {

    TextView txtRg;

    Button btn_login;

    EditText etEmail,etPwd;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_login);

        txtRg = findViewById(R.id.txtRg);
        etEmail = findViewById(R.id.etEmail);
        etPwd = findViewById(R.id.etPwd);
        btn_login = findViewById(R.id.btn_login);


//       ImageView gifImageView = findViewById(R.id.loginImg);
//       Glide.with(this)
//                .asGif()
//                .load(R.drawable.loginanim)
//                .into(gifImageView);



        txtRg.setOnClickListener(v -> {
            Intent i1 = new Intent(this, RegisterActivity.class);
            startActivity(i1);
        });

        btn_login.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                String email=etEmail.getText().toString();
                String password=etPwd.getText().toString();

                if (email.trim().length()==0){
                    Toast.makeText(LoginActivity.this, "Please Enter Username", Toast.LENGTH_SHORT).show();
                } else if (password.trim().length()==0) {
                    Toast.makeText(LoginActivity.this, "Please Enter Password", Toast.LENGTH_SHORT).show();
                }
              else {

                        new Login_Register_Api().login_user(LoginActivity.this,email,password);
//                    CustomProgressDialog.show();
//                    PersonModel personModel = new PersonModel("",username,"","","",password,"","","");
//                    new RegisterAPI().login(personModel,LoginActivity.this);
               }
            }
        });

    }
}