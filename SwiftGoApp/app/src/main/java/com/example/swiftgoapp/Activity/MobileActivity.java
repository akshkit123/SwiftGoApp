package com.example.swiftgoapp.Activity;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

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


public class MobileActivity extends AppCompatActivity {

    Button btnGenerateOTP;
    EditText editTextPhoneNumber;
    String username, password, email;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_mobile);

        username = getIntent().getStringExtra("username");
        password = getIntent().getStringExtra("password");
        email = getIntent().getStringExtra("email");

        btnGenerateOTP = findViewById(R.id.btnGenerateOTP);
        editTextPhoneNumber = findViewById(R.id.editTextPhoneNumber);

        btnGenerateOTP.setOnClickListener(v -> {
            String mobileno = editTextPhoneNumber.getText().toString();
            if (TextUtils.isEmpty(mobileno)) {
                Toast.makeText(this, "Enter Mobile No", Toast.LENGTH_SHORT).show();
            } else {
                generateOTP(mobileno);
                new Login_Register_Api().register_user(this,username,password,email,mobileno);

            }
        });
    }

    public void generateOTP(String mobileno) {
        ExecutorService executor = Executors.newSingleThreadExecutor();
        executor.execute(() -> {
            OkHttpClient client = new OkHttpClient.Builder().build();
            MediaType mediaType = MediaType.parse("text/plain");
            RequestBody body = RequestBody.create(mediaType, "");

            Request request = new Request.Builder()
                    .url("https://cpaas.messagecentral.com/verification/v3/send?countryCode=91&customerId=" + ConstantData.CUSTOMER_ID + "&flowType=SMS&mobileNumber=" + mobileno)
                    .method("POST", body)
                    .addHeader("authToken", ConstantData.AUTH_TOKEN)
                    .build();

            try (Response response = client.newCall(request).execute()) {
                if (response.isSuccessful() && response.body() != null) {
                    String responseBody = response.body().string();
                    JSONObject jsonResponse = new JSONObject(responseBody);

                    JSONObject data = jsonResponse.optJSONObject("data"); // Use opt to prevent crashes
                    if (data != null) {
                        String verificationId = data.optString("verificationId", "");

                        // Run on UI thread
                        new Handler(Looper.getMainLooper()).post(() -> {
                            Intent intent = new Intent(MobileActivity.this, OtpActivity.class);
                            intent.putExtra("mobileno", mobileno);
                            intent.putExtra("username", username);
                            intent.putExtra("email", email);
                            intent.putExtra("password", password);
                            intent.putExtra("verificationId", verificationId);
                            startActivity(intent);
                        });
                    } else {
                        showToast("Invalid response from server");
                    }
                } else {
                    showToast("OTP request failed");
                }
            } catch (IOException | JSONException e) {
                Log.e("ERROR", "Error in generateOTP", e);
                showToast("Network error! Try again.");
            } finally {
                executor.shutdown();
            }
        });
    }

    // Helper method for secure token retrieval
    private String getAuthToken() {
        return "your_auth_token"; // Fetch from secure storage
    }

    // Helper method to show toast safely
    private void showToast(String message) {
        new Handler(Looper.getMainLooper()).post(() ->
                Toast.makeText(MobileActivity.this, message, Toast.LENGTH_SHORT).show());
    }
}

