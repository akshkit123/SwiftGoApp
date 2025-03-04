package com.example.swiftgoapp.Adapter;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.swiftgoapp.Fragment.SubCategoryFragment;
import com.example.swiftgoapp.R;
import com.example.swiftgoapp.Utlis.ConstantData;
import com.example.swiftgoapp.model.CategoryModel;

import java.util.ArrayList;

public class CategoryAdapter extends RecyclerView.Adapter<CategoryAdapter.CViewHolder> {
    private ArrayList<CategoryModel> categoryModels;
    private Context context;

    public CategoryAdapter(ArrayList<CategoryModel> categoryModels, Context context) {
        this.categoryModels = categoryModels;
        this.context = context;
    }

    @NonNull
    @Override
    public CViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.raw_category, parent, false);
        return new CViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull CViewHolder holder, int position) {
        CategoryModel model = categoryModels.get(position);
        holder.tvCname.setText(model.getCategory_name());

        // ✅ Ensure Full Image URL
        String imageUrl = model.getCategory_pic();
        if (imageUrl != null && !imageUrl.startsWith("http")) {
            imageUrl = ConstantData.SERVER_IMG_ADDRESS + imageUrl;  // Append Base URL
        }

        // ✅ Debugging: Log Image URL
        Log.d("CategoryImage", "Loading Image URL: " + imageUrl);

        // ✅ Load Image with Placeholder & Error Handling
        Glide.with(context)
                .load(imageUrl)
                .placeholder(R.drawable.categ)   // Default image while loading
                .error(R.drawable.categ)     // Fallback image on error
                .into(holder.img_category);

//        holder.img_category.setOnClickListener(v -> {
//            ((HomeActivity)context).addFragment(new CategoryFragment(categoryModels));
//        });
        holder.img_category.setOnClickListener(v -> {
            // Store Selected Category ID
            SharedPreferences sp = context.getSharedPreferences("MyAppPrefs", Context.MODE_PRIVATE);
            SharedPreferences.Editor editor = sp.edit();
            editor.putString("selected_category_id", model.getId());
            editor.apply();

            // ✅ Open SubCategoryFragment
            Fragment fragment = SubCategoryFragment.newInstance(model.getCategory_name());
            FragmentManager fragmentManager = ((AppCompatActivity) context).getSupportFragmentManager();
            FragmentTransaction transaction = fragmentManager.beginTransaction();
            transaction.replace(R.id.frame, fragment);  // Ensure 'frame' is your container ID
            transaction.addToBackStack(null); // Allows going back
            transaction.commit();
        });
    }

    @Override
    public int getItemCount() {
        return categoryModels.size();
    }

    public static class CViewHolder extends RecyclerView.ViewHolder {
        ImageView img_category;
        TextView tvCname;

        public CViewHolder(View itemView) {
            super(itemView);
            img_category = itemView.findViewById(R.id.imgCat);
            tvCname = itemView.findViewById(R.id.nameCat);
        }
    }
}