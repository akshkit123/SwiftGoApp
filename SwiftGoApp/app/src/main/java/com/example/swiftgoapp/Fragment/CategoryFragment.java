package com.example.swiftgoapp.Fragment;

import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.widget.ViewPager2;

import com.bumptech.glide.Glide;
import com.example.swiftgoapp.Adapter.CategoryPagerAdapter;
import com.example.swiftgoapp.R;
import com.example.swiftgoapp.Utlis.ConstantData;
import com.example.swiftgoapp.model.CategoryModel;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;

import java.util.ArrayList;

public class CategoryFragment extends Fragment {

    private TabLayout tabLayout;
    private ViewPager2 viewPager;

    ImageView BackButtoncat;
    private ArrayList<CategoryModel> categoryModels;

    public CategoryFragment(ArrayList<CategoryModel> categoryModels) {
        this.categoryModels = categoryModels;
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_category, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        tabLayout = view.findViewById(R.id.tabLayout);
        viewPager = view.findViewById(R.id.viewPager);
        BackButtoncat = view.findViewById(R.id.backButton);
        BackButtoncat.setOnClickListener(v -> getActivity().finish());

        // ✅ Set ViewPager Adapter
        CategoryPagerAdapter adapter = new CategoryPagerAdapter(this, categoryModels);
        viewPager.setAdapter(adapter);

        // ✅ Link TabLayout with ViewPager2 using custom tab layout
        new TabLayoutMediator(tabLayout, viewPager, (tab, position) -> {
            View tabView = LayoutInflater.from(getContext()).inflate(R.layout.tab_custom_layout, null);
            ImageView tabIcon = tabView.findViewById(R.id.tabIcon);
            TextView tabText = tabView.findViewById(R.id.tabText);

            // ✅ Fix Image URL (Ensure Full Path)
            String imageUrl = categoryModels.get(position).getCategory_pic();
            if (imageUrl != null && !imageUrl.startsWith("http")) {
                imageUrl = ConstantData.SERVER_IMG_ADDRESS + imageUrl;  // Append Base URL
            }

            // ✅ Debugging: Log Image URL
            Log.d("CategoryImage", "Final Image URL: " + imageUrl);

            // ✅ Set Category Name
            tabText.setText(categoryModels.get(position).getCategory_name());

            // ✅ Load Image with Placeholder & Error Handling
            Glide.with(getContext())
                    .load(imageUrl)
                    .placeholder(R.drawable.product)   // Default image while loading
                    .error(R.drawable.product)     // Fallback image on error
                    .into(tabIcon);

            tab.setCustomView(tabView);
        }).attach();
    }
}