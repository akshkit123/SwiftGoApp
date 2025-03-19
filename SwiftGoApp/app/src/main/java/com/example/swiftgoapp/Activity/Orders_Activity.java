package com.example.swiftgoapp.Activity;

import android.annotation.SuppressLint;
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

import com.example.swiftgoapp.R;

public class Orders_Activity extends AppCompatActivity {

    ImageView imgYourOrders;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_orders);

        Window window = getWindow();
        window.setStatusBarColor(ContextCompat.getColor(this, R.color.lightgreen));

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        imgYourOrders = findViewById(R.id.imgYourOrders);
        imgYourOrders.setOnClickListener(v -> {
            Intent intent = new Intent(Orders_Activity.this, ProfileActivity.class);
            startActivity(intent);
        });

    }
}