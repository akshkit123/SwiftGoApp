package com.example.swiftgoapp.Adapter;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.swiftgoapp.R;
import com.example.swiftgoapp.Utlis.ConstantData;
import com.example.swiftgoapp.model.CouponModel;

import java.util.List;

public class CouponAdapter extends RecyclerView.Adapter<CouponAdapter.ViewHolder> {
    private List<CouponModel> couponModels;


    public CouponAdapter(List<CouponModel> couponModels) {
        this.couponModels = couponModels;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        LayoutInflater inflater=LayoutInflater.from(parent.getContext());
        View listItem =inflater.inflate(R.layout.raw_coupon,parent,false);
        CouponAdapter.ViewHolder viewholder=new CouponAdapter.ViewHolder(listItem);
        return  viewholder;
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        CouponModel model=couponModels.get(position);
//        holder.tvDiscount.setText(String.valueOf(model.getC_discount()));
        holder.tvDesc.setText(String.valueOf(model.getC_desc()));
        holder.tvCode.setText(String.valueOf(model.getC_code()));
        holder.tvMax.setText(String.valueOf(model.getC_max_amt()));

        String imagePath = model.getC_pic(); // should be "images/coupon_1743697992.png"
        String fullImageUrl = ConstantData.SERVER_IMG_ADDRESS + "/" + "images/" + imagePath;

        Glide.with(holder.imgCoupon.getContext())
                .load(fullImageUrl)
                .placeholder(R.drawable.logologin)
                .error(R.drawable.imgprod) // Optional fallback
                .into(holder.imgCoupon);

        holder.tvCopyCode.setOnClickListener(v -> {
            ClipboardManager clipboard = (ClipboardManager) v.getContext().getSystemService(Context.CLIPBOARD_SERVICE);
            ClipData clip = ClipData.newPlainText("Coupon Code", holder.tvCode.getText().toString());
            clipboard.setPrimaryClip(clip);
            Toast.makeText(v.getContext(), "Code Copied", Toast.LENGTH_SHORT).show();
        });



    }

    @Override
    public int getItemCount() {
        return couponModels.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvCode,tvDesc,tvDiscount,tvMax,tvCopyCode;
        ImageView imgCoupon;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvCode=itemView.findViewById(R.id.tvCode);
            tvDesc=itemView.findViewById(R.id.tvDesc);
            tvDiscount=itemView.findViewById(R.id.tvDiscount);
            tvMax=itemView.findViewById(R.id.tvMax);
            imgCoupon=itemView.findViewById(R.id.imgCoupon);
            tvCopyCode = itemView.findViewById(R.id.tvCopyCode);

        }
    }
}
