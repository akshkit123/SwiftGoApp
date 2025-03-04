package com.example.swiftgoapp.Fragment;

import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.Volley;
import com.example.swiftgoapp.Adapter.SubCategoryAdapter;
import com.example.swiftgoapp.R;
import com.example.swiftgoapp.Utlis.ConstantData;
import com.example.swiftgoapp.model.SubCategoryModel;

import org.json.JSONArray;
import org.json.JSONObject;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;

public class SubCategoryFragment extends Fragment {
    private View view;
    private RecyclerView ryclSubCat;
    private ArrayList<SubCategoryModel> subCategoryModels;

    public static SubCategoryFragment newInstance(String categoryName) {
        SubCategoryFragment fragment = new SubCategoryFragment();
        Bundle args = new Bundle();
        args.putString("category_name", categoryName.trim()); // ✅ Store category name (trimmed)
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        view = inflater.inflate(R.layout.fragment_sub_category, container, false);
        return view;
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        ryclSubCat = view.findViewById(R.id.ryclSubCat);
        ryclSubCat.setLayoutManager(new StaggeredGridLayoutManager(2, StaggeredGridLayoutManager.VERTICAL));

        if (getArguments() != null) {
            String categoryName = getArguments().getString("category_name");
            if (categoryName != null) {
                fetchSubcategories(categoryName); // 🔹 Fetch from API dynamically
            }
        }
    }

    private void fetchSubcategories(String categoryName) {
        try {
            String encodedCategoryName = URLEncoder.encode(categoryName, StandardCharsets.UTF_8.toString()); // ✅ Encode spaces
            String url = ConstantData.SERVER_ADDRESS + "api/getSubcategories?category_name=" + encodedCategoryName;
            Log.d("SubCategoryFragment", "Fetching from URL: " + url);

            RequestQueue queue = Volley.newRequestQueue(requireContext());

            JsonObjectRequest request = new JsonObjectRequest(Request.Method.GET, url, null,
                    response -> {
                        try {
                            JSONArray subcategoriesArray = response.getJSONArray("subcategories");
                            subCategoryModels = new ArrayList<>();

                            for (int i = 0; i < subcategoriesArray.length(); i++) {
                                JSONObject subcategoryObject = subcategoriesArray.getJSONObject(i);
                                String categoryType = subcategoryObject.getString("category_type");
                                String subcategoryName = subcategoryObject.getString("subcategory_name");
                                String subcategoryPic = subcategoryObject.getString("subcategory_pic");
                                String updatedAt = subcategoryObject.getString("updated_at");
                                String createdAt = subcategoryObject.getString("created_at");
                                String id = subcategoryObject.getString("id");

                                subCategoryModels.add(new SubCategoryModel(categoryType, subcategoryName, subcategoryPic, updatedAt, createdAt, id));
                            }

                            if (!subCategoryModels.isEmpty() && getActivity() != null) {
                                ryclSubCat.setAdapter(new SubCategoryAdapter(subCategoryModels, getActivity()));
                            } else {
                                Log.e("SubCategoryFragment", "⚠ No subcategories found for category: " + categoryName);
                            }

                        } catch (Exception e) {
                            Log.e("SubCategoryFragment", "❌ Error parsing JSON response: " + e.getMessage());
                        }
                    },
                    error -> Log.e("SubCategoryFragment", "❌ Volley Error: " + error.getMessage()));

            queue.add(request);

        } catch (Exception e) {
            Log.e("SubCategoryFragment", "❌ Encoding Error: " + e.getMessage());
        }
    }
}
