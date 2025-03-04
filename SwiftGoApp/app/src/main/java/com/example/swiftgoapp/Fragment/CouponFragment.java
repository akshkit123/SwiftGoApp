package com.example.swiftgoapp.Fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;

import com.example.swiftgoapp.R;
import com.example.swiftgoapp.model.CouponModel;

import java.util.ArrayList;


public class CouponFragment extends Fragment {

    View view;
    ArrayList<CouponModel> couponModels;

    public CouponFragment(ArrayList<CouponModel> couponModels) {
        this.couponModels = couponModels;
    }
    RecyclerView rcylCoup;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        view= inflater.inflate(R.layout.fragment_coupon, container, false);
        return view;
    }
    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        rcylCoup=view.findViewById(R.id.rcylCoup);
//        rcylCoup.setLayoutManager(new LinearLayoutManager());
//        CouponAdapter couponAdapter=new CouponAdapter(couponModels);
//        rcylCoup.setAdapter(CouponAdapter);
//        rcylCoup.setLayoutManager(new LinearLayoutManager());
//        CouponAdapter couponAdapter=new CouponAdapter(couponModels);
//        rcylCoup.setAdapter(CouponAdapter);
    }
}