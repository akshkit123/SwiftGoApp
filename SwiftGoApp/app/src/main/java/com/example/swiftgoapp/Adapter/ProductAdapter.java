package com.example.swiftgoapp.Adapter;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.swiftgoapp.Activity.LoginActivity;
import com.example.swiftgoapp.Activity.ProductDetailsActivity;
import com.example.swiftgoapp.R;
import com.example.swiftgoapp.Utlis.ConstantData;
import com.example.swiftgoapp.api.OrderApi;
import com.example.swiftgoapp.model.OrderModel;
import com.example.swiftgoapp.model.ProductModel;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Locale;

public class ProductAdapter extends RecyclerView.Adapter<ProductAdapter.ProductViewHolder> {

    private Context context;
    private ArrayList<ProductModel> productList;

    public ProductAdapter(Context context, ArrayList<ProductModel> productList) {
        this.context = context;
        this.productList = productList;
    }

    @NonNull
    @Override
    public ProductViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(parent.getContext());
        View listItem = inflater.inflate(R.layout.raw_product, parent, false);
        return new ProductViewHolder(listItem);
    }

    @Override
    public void onBindViewHolder(@NonNull ProductViewHolder holder, int position) {
        ProductModel model = productList.get(position);

        holder.tvPname.setText(model.getProduct_name());
        holder.tvPrice.setText("₹" + model.getProduct_sp());
        holder.tvMRP.setText("₹" + model.getProduct_cp());
        holder.tvDiscount.setText(model.getProduct_dis() + "% OFF");

        Glide.with(holder.img.getContext())
                .load(ConstantData.SERVER_IMG_ADDRESS + model.getProduct_pic())
                .into(holder.img);

        Glide.with(holder.img.getContext())
                .load(ConstantData.SERVER_IMG_ADDRESS + model.getProduct_mpic())
                .into(holder.img);

        holder.img.setOnClickListener(v -> {
            Intent intent = new Intent(context, ProductDetailsActivity.class);
            intent.putExtra("product", model);
            context.startActivity(intent);
        });

        // Get SharedPreferences
        SharedPreferences sp = context.getSharedPreferences(ConstantData.SP_NAME, Context.MODE_PRIVATE);
        String uid = sp.getString(ConstantData.SP_USERID, "0");

        String currentDate = new SimpleDateFormat("dd-MM-yyyy", Locale.getDefault()).format(new Date());
        String currentTime = new SimpleDateFormat("HH:mm a", Locale.getDefault()).format(new Date());

        holder.btnAddToCart.setOnClickListener(v -> {
            if (uid.equals("0")) {
                Toast.makeText(context, "Please Login First", Toast.LENGTH_SHORT).show();
                context.startActivity(new Intent(context, LoginActivity.class));
            } else {
                new OrderApi().addOrder(
                        context,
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

    @Override
    public int getItemCount() {
        return productList.size();
    }

    public static class ProductViewHolder extends RecyclerView.ViewHolder {

        ImageView img;
        TextView tvPname, tvPrice, tvDiscount, tvMRP;
        CardView card;
        Button btnAddToCart;

        public ProductViewHolder(View itemView) {
            super(itemView);
            img = itemView.findViewById(R.id.ivProductImage);
            tvPname = itemView.findViewById(R.id.tvProductName);
            tvPrice = itemView.findViewById(R.id.tvFinalPrice);
            tvMRP = itemView.findViewById(R.id.tvMRP);
            tvDiscount = itemView.findViewById(R.id.tvDiscount);
            btnAddToCart = itemView.findViewById(R.id.btnAddToCart);
            card = itemView.findViewById(R.id.card);
        }
    }
}
