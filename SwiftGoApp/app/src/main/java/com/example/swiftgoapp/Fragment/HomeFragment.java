package com.example.swiftgoapp.Fragment;

import static android.content.Context.MODE_PRIVATE;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AutoCompleteTextView;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;

import com.denzcoskun.imageslider.ImageSlider;
import com.denzcoskun.imageslider.constants.AnimationTypes;
import com.denzcoskun.imageslider.constants.ScaleTypes;
import com.denzcoskun.imageslider.models.SlideModel;
import com.example.swiftgoapp.Activity.ProfileActivity;
import com.example.swiftgoapp.Adapter.CategoryAdapter;
import com.example.swiftgoapp.Adapter.ProductAdapter;
import com.example.swiftgoapp.Adapter.SearchAdapter;
import com.example.swiftgoapp.R;
import com.example.swiftgoapp.Utlis.ConstantData;
import com.example.swiftgoapp.model.BannerModel;
import com.example.swiftgoapp.model.CategoryModel;
import com.example.swiftgoapp.model.CouponModel;
import com.example.swiftgoapp.model.ProductModel;
import com.example.swiftgoapp.model.SubCategoryModel;

import java.util.ArrayList;

public class HomeFragment extends Fragment {

    private ImageView profileIcon;
    private ImageSlider image_slider;

    private SwipeRefreshLayout swipeRefreshLayout;

    private RecyclerView rcylCat, rcylProduct;
    private ArrayList<BannerModel> banner;
    private ArrayList<CategoryModel> category;
    private ArrayList<SubCategoryModel> subCategory;
    private ArrayList<ProductModel> product;
    private ArrayList<CouponModel> coupon;
    private ProductAdapter productAdapter;

    private Handler handler;

    AutoCompleteTextView searchBar;

    public HomeFragment(ArrayList<BannerModel> banner, ArrayList<ProductModel> product, ArrayList<CategoryModel> category, ArrayList<CouponModel> coupon, ArrayList<SubCategoryModel> subCategory) {
        this.banner = banner;
        this.category = category;
        this.subCategory = subCategory;
        this.product = product;
        this.coupon = coupon;
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_home, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        profileIcon = view.findViewById(R.id.tab_profile);
        rcylCat = view.findViewById(R.id.rcylCategory);
        rcylProduct = view.findViewById(R.id.rcylProduct);
        image_slider = view.findViewById(R.id.image_slider);
        searchBar = view.findViewById(R.id.searchBar);
        swipeRefreshLayout = view.findViewById(R.id.swipeRefreshLayout);

        searchBar.setThreshold(1);
        SearchAdapter adapter=new SearchAdapter(getContext(),product);
        searchBar.setAdapter(adapter);

        SharedPreferences sp = getActivity().getSharedPreferences(ConstantData.SP_NAME, MODE_PRIVATE);
        String username = sp.getString(ConstantData.SP_USERNAME, "");

//        searchBar.addTextChangedListener(new TextWatcher() {
//            @Override
//            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
//
//            }
//
//            @Override
//            public void onTextChanged(CharSequence s, int start, int before, int count) {
//                Log.d("SearchFilter", "User typed: " + s.toString());
//                if (s.length() > 0) {
//                    filterProducts(s.toString());
//                } else {
//                    productAdapter.updateList(product);
//                }
//            }
//
//            @Override
//            public void afterTextChanged(Editable s) {
//
//            }
//        });


        swipeRefreshLayout.setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() {
            @Override
            public void onRefresh() {
                refreshContent();
            }
        });

        // Load data initially when the fragment is first created
        loadData();
    }


    private void refreshContent() {
        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                if (isAdded()) {  // Ensure fragment is attached
                    swipeRefreshLayout.setRefreshing(false);
                    loadData();
                    Toast.makeText(requireActivity(), "Refreshed!", Toast.LENGTH_SHORT).show();
                }
            }
        }, 2000);
    }


    private void loadData() {

        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                if (isAdded()) {  // Check if fragment is attached
                    Toast.makeText(requireActivity(), "Data Loded!", Toast.LENGTH_SHORT).show();
                }
            }
        }, 1000);

        profileIcon.setOnClickListener(v -> {
            Intent intent = new Intent(v.getContext(), ProfileActivity.class);
            intent.putExtra("coupons", coupon);
            v.getContext().startActivity(intent);
        });

        setData();
    }

    private void setData() {
        if (banner != null && image_slider != null) {
            ArrayList<SlideModel> imageList = new ArrayList<>();
            image_slider.setElevation(8f);
            image_slider.setSlideAnimation(AnimationTypes.ZOOM_OUT);

            for (BannerModel item : banner) {
                imageList.add(new SlideModel(ConstantData.SERVER_IMG_ADDRESS + item.getBanner_pic(), ScaleTypes.FIT));
            }
            image_slider.setImageList(imageList);
        }

        if (category != null && rcylCat != null) {
            rcylCat.setLayoutManager(new GridLayoutManager(getActivity(), 3));
            rcylCat.setAdapter(new CategoryAdapter(category,getContext()));
        }


        if (product != null && rcylProduct != null) {
            rcylProduct.setLayoutManager(new StaggeredGridLayoutManager(2, StaggeredGridLayoutManager.VERTICAL));
            productAdapter = new ProductAdapter(requireContext(),product);
            rcylProduct.setAdapter(productAdapter);
        }
    }
}
