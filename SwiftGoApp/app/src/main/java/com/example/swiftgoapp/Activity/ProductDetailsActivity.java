package com.example.swiftgoapp.Activity;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.denzcoskun.imageslider.ImageSlider;
import com.denzcoskun.imageslider.constants.ScaleTypes;
import com.denzcoskun.imageslider.models.SlideModel;
import com.example.swiftgoapp.R;
import com.example.swiftgoapp.Utlis.ConstantData;
import com.example.swiftgoapp.api.OrderApi;
import com.example.swiftgoapp.model.OrderModel;
import com.example.swiftgoapp.model.ProductModel;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class ProductDetailsActivity extends AppCompatActivity {

    Button btnAddToCart;
    ImageView backButton;

    TextView tvPname, tvDiscount,tvDiscountedPrice,tvMRP,tvDescription;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_product_details);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        ImageSlider imageSlider = findViewById(R.id.imageSlider);
        tvPname = findViewById(R.id.tvPname);
        tvDescription = findViewById(R.id.tvDescription);
        tvDiscount = findViewById(R.id.tvDiscount);
        tvDiscountedPrice = findViewById(R.id.tvDiscountedPrice);
        tvMRP = findViewById(R.id.tvMRP);
        btnAddToCart = findViewById(R.id.btnAddToCart);

        backButton = findViewById(R.id.backButton);
        backButton.setOnClickListener(v -> finish());


        Intent intent = getIntent();
        ProductModel model= (ProductModel) intent.getSerializableExtra("product");

        tvPname.setText(model.getProduct_name());
        tvDiscount.setText(model.getProduct_dis()+ "% OFF");
        tvDiscountedPrice.setText("₹" + model.getProduct_sp());
        tvMRP.setText("₹" + model.getProduct_cp());
        tvDescription.setText(model.getProduct_desc());

        // Adding images to slider
        List<SlideModel> slideModels = new ArrayList<>();
        slideModels.add(new SlideModel(
                ConstantData.SERVER_IMG_ADDRESS + model.getProduct_mpic(), ScaleTypes.FIT
        ));
        slideModels.add(new SlideModel(
                ConstantData.SERVER_IMG_ADDRESS + model.getProduct_pic(), ScaleTypes.FIT));


        imageSlider.setImageList(slideModels, ScaleTypes.FIT);

        SharedPreferences sp = getSharedPreferences(ConstantData.SP_NAME,MODE_PRIVATE);
        String uid = sp.getString(ConstantData.SP_USERID,"0");
        String currentDate = new SimpleDateFormat("dd-MM-yyyy", Locale.getDefault()).format(new Date());
        String currentTime = new SimpleDateFormat("HH:mm a", Locale.getDefault()).format(new Date());

        btnAddToCart.setOnClickListener(v -> {

            if(uid.equals("0")){
                Toast.makeText(this, "Please Login First", Toast.LENGTH_SHORT).show();
                startActivity(new Intent(this, LoginActivity.class));
            }else {
                new OrderApi().addOrder(
                        this,
                        new OrderModel(
                                model.getId(),
                                uid,
                                "",
                                "",
                                1,
                                0,
                                0,
                                0,
                                currentDate,
                                currentTime,
                                0,
                                "CASH",
                                "NO",
                                "Surat",
                                " "
                        )

                );
            }

        });


    }

}