package com.example.swiftgoapp.Adapter;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.swiftgoapp.Activity.ProductActivity;
import com.example.swiftgoapp.R;
import com.example.swiftgoapp.model.SubCategoryModel;

import java.util.List;

public class SubCategoryAdapter extends RecyclerView.Adapter<SubCategoryAdapter.ViewHolder> {
    private List<SubCategoryModel> subCategoryModels;
    private Context context;

    public SubCategoryAdapter(List<SubCategoryModel> subCategoryModels, Context context) {
        this.subCategoryModels = subCategoryModels;
        this.context = context;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.raw_subcategory, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        SubCategoryModel model = subCategoryModels.get(position);
        holder.subCategoryName.setText(model.getSubcategory_name());

        // ✅ Load Image with Glide
        Glide.with(context)
                .load(model.getSubcategory_pic())
                .placeholder(R.drawable.product)
                .error(R.drawable.product)
                .into(holder.subCategoryImage);

        // ✅ Click event to open ProductActivity with `subcategory_name`
        holder.itemView.setOnClickListener(v -> {
            Intent intent = new Intent(context, ProductActivity.class);
            intent.putExtra("subcategory_name", model.getSubcategory_name()); // ✅ Pass name, not ID
            context.startActivity(intent);
        });

    }

    @Override
    public int getItemCount() {
        return (subCategoryModels != null) ? subCategoryModels.size() : 0;
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        ImageView subCategoryImage;
        TextView subCategoryName;

        public ViewHolder(View itemView) {
            super(itemView);
            subCategoryImage = itemView.findViewById(R.id.imgSubCategory);
            subCategoryName = itemView.findViewById(R.id.nameSubCategory);
        }
    }
}
