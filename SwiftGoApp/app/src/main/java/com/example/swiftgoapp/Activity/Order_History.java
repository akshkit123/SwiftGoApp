package com.example.swiftgoapp.Activity;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.content.SharedPreferences;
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
import androidx.recyclerview.widget.RecyclerView;

import com.example.swiftgoapp.Adapter.MyOrderAdapter;
import com.example.swiftgoapp.R;
import com.example.swiftgoapp.Utlis.ConstantData;
import com.example.swiftgoapp.api.OrderApi;
import com.example.swiftgoapp.model.OrderOutputModel;

public class Order_History extends AppCompatActivity {

    ImageView imgOrderHistory;
    RecyclerView rcylHistory;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_order_history);

        Window window = getWindow();
        window.setStatusBarColor(ContextCompat.getColor(this, R.color.lightgreen));

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        rcylHistory=findViewById(R.id.rcylHistory);
        imgOrderHistory=findViewById(R.id.imgOrderHistory);
        imgOrderHistory.setOnClickListener(v -> {

            Intent i1 = new Intent(Order_History.this, ProfileActivity.class);
            startActivity(i1);
        });

        SharedPreferences sp=getSharedPreferences(ConstantData.SP_NAME,MODE_PRIVATE);
        String uid=sp.getString(ConstantData.SP_USERID,"0");
        if (uid.equals("0")){
            Intent intent = new Intent(Order_History.this, LoginActivity.class);
            startActivity(intent);
        }else{
            new OrderApi().order_history(this,uid,"1");
        }

    }

    public void set(OrderOutputModel p){
       rcylHistory.setLayoutManager(new LinearLayoutManager(this));
        MyOrderAdapter adapter=new MyOrderAdapter(p.getOrder(),this);
        rcylHistory.setAdapter(adapter);

    }
}