package com.example.swiftgoapp.Activity;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.recyclerview.widget.RecyclerView;

import com.example.swiftgoapp.Fragment.CategoryFragment;
import com.example.swiftgoapp.Fragment.HomeFragment;
import com.example.swiftgoapp.R;
import com.example.swiftgoapp.api.DataApi;
import com.example.swiftgoapp.model.BannerModel;
import com.example.swiftgoapp.model.CategoryModel;
import com.example.swiftgoapp.model.CouponModel;
import com.example.swiftgoapp.model.DataOutputModel;
import com.example.swiftgoapp.model.PinCodeModel;
import com.example.swiftgoapp.model.ProductModel;
import com.example.swiftgoapp.model.SubCategoryModel;
import com.google.android.material.bottomnavigation.BottomNavigationView;

import java.util.ArrayList;

public class HomeActivity extends AppCompatActivity {

    BottomNavigationView bnvHome;
    ArrayList<BannerModel> banner;
    ArrayList<CouponModel> coupon;
    ArrayList<CategoryModel> category;
    ArrayList<SubCategoryModel> subCategory;
    ArrayList<ProductModel> product;
    ArrayList<PinCodeModel> pincode;

    RecyclerView rcylCategory;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        bnvHome = findViewById(R.id.bnvHome);
        rcylCategory = findViewById(R.id.rcylCategory);
        bnvHome.setBackgroundColor(getResources().getColor(R.color.lightgreen));

        // Initially load HomeFragment with empty data
        addFragment(new HomeFragment(new ArrayList<>(), new ArrayList<>(), new ArrayList<>(), new ArrayList<>(), new ArrayList<>()));

        // Fetch data asynchronously
        new DataApi().getData(this);

        bnvHome.setOnItemSelectedListener(item -> {
            int itemId = item.getItemId();

            if (itemId == R.id.menu_home) {
                addFragment(new HomeFragment(banner, product, category, coupon, subCategory));
            } else if (itemId == R.id.menu_category) {
                addFragment(new CategoryFragment(category));
            } else if (itemId == R.id.menu_coupon) {
                Intent couponIntent = new Intent(HomeActivity.this, CouponActivity.class);
                couponIntent.putExtra("coupons", coupon);
                startActivity(couponIntent);
            } else if (itemId == R.id.menu_cart) {
                Intent cartIntent = new Intent(HomeActivity.this, CartActivity.class);
                cartIntent.putExtra("coupons", coupon);
                startActivity(cartIntent);
            }

            return true;
        });
    }

    public void addFragment(Fragment fragment) {
        FragmentManager fm = getSupportFragmentManager();
        FragmentTransaction ft = fm.beginTransaction();
        ft.replace(R.id.frame, fragment, null);
        ft.commit();
    }

//    public void getData(DataOutputModel dataOutputModel) {
//        if (dataOutputModel != null) {
//            banner = dataOutputModel.getBanner();
//            category = dataOutputModel.getCategory();
//            subCategory = dataOutputModel.getSubCategory();
//            product = dataOutputModel.getProduct();
//            coupon = dataOutputModel.getCoupon();
//            pincode = dataOutputModel.getPincode();
//
//            // Ensure UI update runs on the main thread
//            runOnUiThread(() -> addFragment(new HomeFragment(banner, product, category, coupon, subCategory)));
//        }
//    }
public void getData(DataOutputModel dataOutputModel) {
    if (dataOutputModel != null) {
        Log.d("API_DEBUG", "API Response: " + dataOutputModel.toString());

        banner = dataOutputModel.getBanner();
        category = dataOutputModel.getCategory();
        subCategory = dataOutputModel.getSubCategory();
        product = dataOutputModel.getProduct();
        coupon = dataOutputModel.getCoupon();
        pincode = dataOutputModel.getPincode();

        if (subCategory == null || subCategory.isEmpty()) {
            Log.e("SubCategoryDebug", "No subcategories found in API response!");
        } else {
            Log.d("SubCategoryDebug", "Fetched " + subCategory.size() + " subcategories.");
        }

        runOnUiThread(() -> addFragment(new HomeFragment(banner, product, category, coupon, subCategory)));
    }
}


    public ArrayList<CouponModel> getCoupon() {
        return coupon;
    }
}
