package com.example.swiftgoapp.Activity;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.Window;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;

import com.example.swiftgoapp.R;
import com.example.swiftgoapp.Utlis.ConstantData;
import com.example.swiftgoapp.model.CouponModel;

import java.util.ArrayList;

public class ProfileActivity extends AppCompatActivity {

    ImageView imgProfile;
    TextView userName, userEmail, userPhoneno;
    ArrayList<CouponModel> coupons;

    SwipeRefreshLayout swipeRefreshLayout;
    LinearLayout logOut, editProfile, forgotPassword, yourOrders, orderHistory, yourCoupons,yourAddresses,PaymentModes,faqs,privacyPolicy,aboutUs,contactUs;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_profile);

        Window window = getWindow();
        window.setStatusBarColor(ContextCompat.getColor(this, R.color.lightgreen));

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        swipeRefreshLayout = findViewById(R.id.swipeRefreshLayout);
        userName = findViewById(R.id.userName);
        userEmail = findViewById(R.id.userEmail);
        userPhoneno = findViewById(R.id.userPhoneno);
        imgProfile = findViewById(R.id.imgProfile);
        logOut = findViewById(R.id.logOut);
        editProfile = findViewById(R.id.editProfile);
        forgotPassword = findViewById(R.id.forgotPassword);
        yourOrders=findViewById(R.id.yourOrders);
        orderHistory=findViewById(R.id.orderHistory);
        yourCoupons=findViewById(R.id.yourCoupons);
        contactUs=findViewById(R.id.contactUs);
        aboutUs=findViewById(R.id.aboutUs);
        privacyPolicy=findViewById(R.id.privacyPolicy);

        imgProfile.setOnClickListener(v -> {
            Intent i1 = new Intent(ProfileActivity.this,HomeActivity.class);
            i1.putExtra("NEXT_ACTIVITY", "HomeActivity"); // Targeting PaymentActivity
            startActivity(i1);
//            finish();
        });

        try{
            Intent intent = getIntent();
            coupons = (ArrayList<CouponModel>) intent.getSerializableExtra("coupons");

//            Toast.makeText(this, couponModels.size()+"size is this", Toast.LENGTH_SHORT).show();

        }catch (Exception e){

        }
        swipeRefreshLayout.setOnRefreshListener(() -> {
            loadData(); // Custom function to reload user data
            swipeRefreshLayout.setRefreshing(false); // Stop the refresh animation
        });

        loadData();

    }

    private void loadData(){
            SharedPreferences sp = getSharedPreferences(ConstantData.SP_NAME, Context.MODE_PRIVATE);
            String name = sp.getString(ConstantData.SP_USERNAME, "Guest");
            String email = sp.getString(ConstantData.SP_EMAIL, "guest@gmail.com");
            String mob = sp.getString(ConstantData.SP_MOBNO, "xxxxx xxxxx");

            userName.setText(name);
            userEmail.setText(email);
            userPhoneno.setText(mob);

            logOut.setOnClickListener(v -> {
                // Clear SharedPreferences
                SharedPreferences preferences = getSharedPreferences(ConstantData.SP_NAME, Context.MODE_PRIVATE);
                SharedPreferences.Editor editor = preferences.edit();
                editor.clear();
                editor.apply();

                // Navigate to Login Activity and clear the back stack
                Intent intent = new Intent(ProfileActivity.this, LoginActivity.class);
                intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK); // Clears activity stack
                startActivity(intent);

                String uid = sp.getString(ConstantData.SP_USERID,"");
            });

            editProfile.setOnClickListener(v -> {
                Intent i2 = new Intent(ProfileActivity.this,Edit_ProfileActivity.class);
                //i2.putExtra("NEXT_ACTIVITY", "com.example.app.activities.Edit_ProfileActivity"); // Targeting PaymentActivity
                startActivity(i2);
            });

            forgotPassword.setOnClickListener(v -> {
                Intent i2 = new Intent(ProfileActivity.this, Forget_Password.class);
                startActivity(i2);
            });

            yourOrders.setOnClickListener(v -> {
                Intent i3 = new Intent(ProfileActivity.this,Orders_Activity.class);
                startActivity(i3);
            });

            orderHistory.setOnClickListener(v -> {
                Intent i4 = new Intent(ProfileActivity.this, Order_History.class);
                startActivity(i4);
            });
//
            yourCoupons.setOnClickListener(v -> {
                Intent intent = new Intent(ProfileActivity.this, CouponActivity.class);
                intent.putExtra("coupons", coupons);
                startActivity(intent);
            });

            aboutUs.setOnClickListener(v -> {
                Intent i9 = new Intent(ProfileActivity.this, AboutUs_Activity.class);
                startActivity(i9);
            });
            contactUs.setOnClickListener(v -> {
                Intent i10 = new Intent(ProfileActivity.this, ContactUs_Activity.class);
                startActivity(i10);
            });

            privacyPolicy.setOnClickListener(v -> {
                Intent i12 = new Intent(ProfileActivity.this,Privacy_Policy.class);
                startActivity(i12);
            });
        }

}