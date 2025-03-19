package com.example.swiftgoapp.Adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.swiftgoapp.R;
import com.example.swiftgoapp.Utlis.ConstantData;
import com.example.swiftgoapp.model.OrderModel;

import java.util.List;

public class OrderAdapter extends RecyclerView.Adapter<OrderAdapter.OrderViewHolder> {

    private Context context;
    private List<OrderModel> orderList;
    public OnItemClickListener onItemClickListener;

    public OrderAdapter(List<OrderModel> orderList,OnItemClickListener onItemClickListener) {
        this.context = context;
        this.orderList = orderList;
        this.onItemClickListener =   onItemClickListener;
    }

    @NonNull
    @Override
    public OrderViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.raw_cart, parent, false);
        return new OrderViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull OrderViewHolder holder, int position) {
        OrderModel order = orderList.get(position);
        holder.tvProductName.setText(order.getPname());
        holder.tvProductPrice.setText("₹" + order.getTot_amount());
//        holder.tvStrikePrice.setText("₹" + order.getAmount());
//        holder.tvStrikePrice.setPaintFlags(holder.tvStrikePrice.getPaintFlags() | Paint.STRIKE_THRU_TEXT_FLAG);
        holder.tvQuantity.setText(String.valueOf(order.getQty()));
        // Load image using your preferred image loading library, e.g., Picasso or Glide
        Glide.with(holder.imgProduct.getContext())
                .load(ConstantData.SERVER_IMG_ADDRESS + order.getPic1())
                .into(holder.imgProduct);

        holder.btnIncrease.setOnClickListener(v -> {
            int qty = order.getQty();

            if (qty < 10) {
                qty++;
                order.setQty(qty);
                notifyItemChanged(position);
                onItemClickListener.add(order);
            }


        });

        holder.btnDecrease.setOnClickListener(v -> {
            int qty = order.getQty();
            if (qty > 1) {
                qty--;
                order.setQty(qty);
                notifyItemChanged(position);
                onItemClickListener.minus(
                        order);

            }
        });


        holder.delete_icon.setOnClickListener(v -> {
            // Delete item logic
            orderList.remove(position);
            notifyItemRemoved(position);
            notifyItemRangeChanged(position, orderList.size());

            onItemClickListener.remove(
                    order);
});


    }

    @Override
    public int getItemCount() {
        return orderList.size();
    }

    public static class OrderViewHolder extends RecyclerView.ViewHolder {
        ImageView imgProduct,delete_icon;
        TextView tvProductName, tvProductPrice, tvQuantity,tvStrikePrice;
        Button btnDecrease, btnIncrease;

        public OrderViewHolder(@NonNull View itemView) {
            super(itemView);
            imgProduct = itemView.findViewById(R.id.imgProduct);
            tvProductName = itemView.findViewById(R.id.tvProductName);
            tvProductPrice = itemView.findViewById(R.id.tvProductPrice);
//            tvStrikePrice=itemView.findViewById(R.id.tvStrikePrice);
            tvQuantity = itemView.findViewById(R.id.tvQuantity);
            btnDecrease = itemView.findViewById(R.id.btnDecrease);
            btnIncrease = itemView.findViewById(R.id.btnIncrease);
            delete_icon=itemView.findViewById(R.id.delete_icon);
        }
    }

    public interface OnItemClickListener {

        public void add(OrderModel order);

        public void minus(OrderModel order);

        public void remove(OrderModel order);
    }
}

