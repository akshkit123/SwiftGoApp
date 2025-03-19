package com.example.swiftgoapp.api;

import android.content.Context;
import android.support.annotation.Nullable;
import android.widget.Toast;

import com.android.volley.AuthFailureError;
import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import com.example.swiftgoapp.Activity.CartActivity;
import com.example.swiftgoapp.Utlis.ConstantData;
import com.example.swiftgoapp.Utlis.CustomProgressDialog;
import com.example.swiftgoapp.model.CouponOutputModel;
import com.google.gson.Gson;

import java.util.HashMap;
import java.util.Map;

public class CouponApi {
    public void apply_coupon(Context context, String code){
        CustomProgressDialog customProgressDialog=new CustomProgressDialog(context);
        customProgressDialog.show();
        String url= ConstantData.APPLY_COUPON_METHOD;
        RequestQueue requestQueue= Volley.newRequestQueue(context);
        StringRequest stringRequest=new StringRequest(Request.Method.POST, url, new Response.Listener<String>() {
            @Override
            public void onResponse(String response) {
                customProgressDialog.dismiss();
                CouponOutputModel p= new Gson().fromJson(response,CouponOutputModel.class);
                if(p.status){
                    Toast.makeText(context, p.getMessage(), Toast.LENGTH_SHORT).show();

                    ((CartActivity)context).setcoupon(p);

                }else{
                    Toast.makeText(context, p.getMessage(), Toast.LENGTH_SHORT).show();
                }

            }
        }, new Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError volleyError) {
                customProgressDialog.dismiss();
                Toast.makeText(context, "error:"+volleyError.toString(), Toast.LENGTH_SHORT).show();
            }
        }){
            @Nullable
            @Override
            protected Map<String, String> getParams() throws AuthFailureError {
                HashMap<String,String> map=new HashMap<>();
                map.put("code",code);
                return map;
            }
        };
        requestQueue.add(stringRequest);

    }
}

