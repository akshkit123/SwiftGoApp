package com.example.swiftgoapp.Activity;

import android.content.Intent;
import android.os.Bundle;
import android.view.Window;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;

import com.example.swiftgoapp.Adapter.CouponAdapter;
import com.example.swiftgoapp.R;
import com.example.swiftgoapp.model.CouponModel;

import java.util.ArrayList;



public class CouponActivity extends AppCompatActivity {

    androidx.recyclerview.widget.RecyclerView rcylCoupon;
    ArrayList<CouponModel> coupons;

    ImageView imgCouponsOffer;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_coupon);

        Window window = getWindow();
        window.setStatusBarColor(ContextCompat.getColor(this, R.color.lightgreen));

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        try {
            Intent intent= getIntent();
            coupons = (ArrayList<CouponModel>) intent.getSerializableExtra("coupons");
        }catch (Exception e){
            coupons = new ArrayList<>();
        }


//        Intent intent = getIntent();
//        coupons = (ArrayList<CouponModel>) intent.getSerializableExtra("coupon");


        imgCouponsOffer = findViewById(R.id.imgCouponsOffer);
        imgCouponsOffer.setOnClickListener(v -> finish());
        rcylCoupon = findViewById(R.id.rcylCoupon);

        rcylCoupon.setLayoutManager(new LinearLayoutManager(this));
        rcylCoupon.setAdapter(new CouponAdapter( coupons));

        SwipeRefreshLayout swipeRefreshLayout = findViewById(R.id.swipeRefreshLayout);

        swipeRefreshLayout.setOnRefreshListener(() -> {
            reloadCoupons();
            swipeRefreshLayout.setRefreshing(false);
        });

    }
    private void reloadCoupons() {
        // You can later fetch from API here
        CouponAdapter adapter = new CouponAdapter(coupons);
        rcylCoupon.setAdapter(adapter);
    }
}