package com.example.swiftgoapp.Adapter;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.adapter.FragmentStateAdapter;

import com.example.swiftgoapp.Fragment.SubCategoryFragment;
import com.example.swiftgoapp.model.CategoryModel;

import java.util.List;

public class CategoryPagerAdapter extends FragmentStateAdapter {
    private List<CategoryModel> categoryList;

    public CategoryPagerAdapter(@NonNull Fragment fragment, List<CategoryModel> categories) {
        super(fragment);
        this.categoryList = categories;
    }

    @NonNull
    @Override
    public Fragment createFragment(int position) {
        return SubCategoryFragment.newInstance(categoryList.get(position).getCategory_name()); // ✅ Pass category name
    }



    @Override
    public int getItemCount() {
        return (categoryList != null) ? categoryList.size() : 0;
    }
}
