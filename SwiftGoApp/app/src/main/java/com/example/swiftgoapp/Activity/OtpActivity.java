package com.example.swiftgoapp.Activity;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.swiftgoapp.R;
import com.example.swiftgoapp.Utlis.ConstantData;
import com.example.swiftgoapp.api.Login_Register_Api;

import org.json.JSONException;
import org.json.JSONObject;

import java.io.IOException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;

public class OtpActivity extends AppCompatActivity {

     private EditText editTextDigit1, editTextDigit2, editTextDigit3, editTextDigit4;
    private Button btnVerify;
     private String username, password, email, mobileno, verificationId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_otp);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        username = getIntent().getStringExtra("username");
        password = getIntent().getStringExtra("password");
        email = getIntent().getStringExtra("email");
        mobileno = getIntent().getStringExtra("mobileno");
        verificationId = getIntent().getStringExtra("verificationId");  // Ensure this is received

        ui_ids();

        editTextDigit1.requestFocus();
        setupOtpFieldListeners();

        btnVerify.setOnClickListener(view -> {
            if (isOtpValid()) {
                String code = getOtp();
                verifyOTP(code);
            } else {
                Toast.makeText(OtpActivity.this, "Please Enter Complete OTP", Toast.LENGTH_SHORT).show();
            }
        });
    }

    public void ui_ids() {
        editTextDigit1 = findViewById(R.id.editTextDigit1);
        editTextDigit2 = findViewById(R.id.editTextDigit2);
        editTextDigit3 = findViewById(R.id.editTextDigit3);
        editTextDigit4 = findViewById(R.id.editTextDigit4);
        btnVerify = findViewById(R.id.btnVerify);
    }


    private void setupOtpFieldListeners() {
        editTextDigit1.addTextChangedListener(new OtpTextWatcher(editTextDigit2));
        editTextDigit2.addTextChangedListener(new OtpTextWatcher(editTextDigit3));
        editTextDigit3.addTextChangedListener(new OtpTextWatcher(editTextDigit4));

    }

    private class OtpTextWatcher implements TextWatcher {
        private final EditText nextField;

        OtpTextWatcher(EditText nextField) {
            this.nextField = nextField;
        }

        @Override
        public void beforeTextChanged(CharSequence s, int start, int count, int after) { }

        @Override
        public void onTextChanged(CharSequence s, int start, int before, int count) { }

        @Override
        public void afterTextChanged(Editable s) {
            if (s != null && s.length() == 1 && nextField != null) {
                nextField.requestFocus();
            }
        }
    }

    public void onVerifyClick(View view) {
        // Validation to check if all fields are filled

        if(isOtpValid()){
            String code = getOtp();
            verifyOTP(code);
        }else {
            Toast.makeText(OtpActivity.this, "Please Enter Comlete Code", Toast.LENGTH_SHORT).show();
        }
        // If validation passes, proceed to the next activity
//        startActivity(new Intent(this, LoginTwoActivity.class));
//        overridePendingTransition(R.anim.slide_in_left, android.R.anim.slide_out_right);
    }

    private boolean isOtpValid() {
        return !(editTextDigit1.getText().toString().trim().isEmpty() ||
                editTextDigit2.getText().toString().trim().isEmpty() ||
                editTextDigit3.getText().toString().trim().isEmpty() ||
                editTextDigit4.getText().toString().trim().isEmpty());
    }

    private String getOtp() {
        return editTextDigit1.getText().toString() +
                editTextDigit2.getText().toString() +
                editTextDigit3.getText().toString() +
                editTextDigit4.getText().toString();
    }
    public void verifyOTP(String code) {
        if (verificationId == null || verificationId.isEmpty()) {
            Toast.makeText(this, "Verification ID missing!", Toast.LENGTH_SHORT).show();
            return;
        }

        ExecutorService executor = Executors.newSingleThreadExecutor();
        executor.execute(() -> {
            OkHttpClient client = new OkHttpClient.Builder().build();
            MediaType mediaType = MediaType.parse("text/plain");
            RequestBody body = RequestBody.create(mediaType, "");

            Request request = new Request.Builder()
                    .url("https://cpaas.messagecentral.com/verification/v3/validateOtp?countryCode=91&mobileNumber=" +
                            mobileno + "&verificationId=" + verificationId + "&customerId=" + ConstantData.CUSTOMER_ID + "&code=" + code)
                    .get()
                    .addHeader("authToken", ConstantData.AUTH_TOKEN)
                    .build();

            try {
                Response response = client.newCall(request).execute();
                if (response.isSuccessful()) {
                    runOnUiThread(() -> {
                        Toast.makeText(OtpActivity.this, "Verification successful", Toast.LENGTH_SHORT).show();
//                        Intent intent = new Intent(OtpActivity.this, HomeActivity.class);
//                        startActivity(intent);
//                        finish();

                        new Login_Register_Api().register_user(this,username,password,email,mobileno);
                    });
                } else {
                    runOnUiThread(() -> Toast.makeText(OtpActivity.this, "Invalid OTP. Try again!", Toast.LENGTH_SHORT).show());
                }
            } catch (IOException e) {
                Log.e("ERROR", e.getLocalizedMessage());
                runOnUiThread(() -> Toast.makeText(OtpActivity.this, "Network error! Try again.", Toast.LENGTH_SHORT).show());
            }
        });
    }

}
