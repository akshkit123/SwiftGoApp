package com.example.swiftgoapp.api;

import android.content.Context;
import android.content.Intent;
import android.util.Log;
import android.widget.Toast;

import androidx.annotation.Nullable;

import com.android.volley.AuthFailureError;
import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import com.example.swiftgoapp.Activity.CartActivity;
import com.example.swiftgoapp.Activity.Order_History;
import com.example.swiftgoapp.Activity.ThankActivity;
import com.example.swiftgoapp.Utlis.ConstantData;
import com.example.swiftgoapp.Utlis.CustomProgressDialog;
import com.example.swiftgoapp.model.OrderModel;
import com.example.swiftgoapp.model.OrderOutputModel;
import com.google.gson.Gson;

import java.util.HashMap;
import java.util.Map;

public class OrderApi {

    public void addOrder(Context context, OrderModel model){
        RequestQueue queue = Volley.newRequestQueue(context);
        StringRequest request = new StringRequest(
                Request.Method.POST,
                ConstantData.ADD_ORDER_METHOD,
                response -> {
                    OrderOutputModel o = new Gson().fromJson(response,OrderOutputModel.class);
                    if (o.isStatus()) {
                        Toast.makeText(context, "Added To Cart!!", Toast.LENGTH_SHORT).show();
                    }
                },
                error -> {
                    Log.e("SERVER ERROR",error.toString());
                    Toast.makeText(context, "SERVER ERROR" + error, Toast.LENGTH_SHORT).show();
                }
        ){
            @Nullable
            @Override
            protected Map<String, String> getParams() throws AuthFailureError {
                Map<String,String> map = new HashMap<>();
                map.put("uid",model.getUid());
                map.put("pid",model.getPid());
                map.put("date",model.getDate());
                map.put("time",model.getTime());
                map.put("c_o",model.getC_o());
                map.put("c_code",model.getC_code());
                map.put("address",model.getAddress());
                map.put("qty", String.valueOf(model.getQty()));
                return map;
            }
        };
        queue.add(request);
    }

    public void getOrder(Context context, String uid){
        RequestQueue queue = Volley.newRequestQueue(context);
        StringRequest request = new StringRequest(
                Request.Method.POST,
                ConstantData.GET_ORDER_METHOD,
                response -> {
                    OrderOutputModel outputModel = new Gson().fromJson(response,OrderOutputModel.class);
                    if (outputModel.isStatus()) {
                        if(outputModel.order.isEmpty()){
                            Toast.makeText(context, "No Order", Toast.LENGTH_SHORT).show();
                        }
                        else{
                        Toast.makeText(context, "Order Getting", Toast.LENGTH_SHORT).show();
                        ((CartActivity)context).getOrders(outputModel);
                        }
                    }
                },
                error -> {
                    Log.e("SERVER ERROR",error.toString());
                    Toast.makeText(context, "SERVER ERROR" + error, Toast.LENGTH_SHORT).show();
                }
        ){
            @Nullable
            @Override
            protected Map<String, String> getParams() throws AuthFailureError {
                Map<String,String> map = new HashMap<>();
                map.put("uid",uid);
                return  map;
            }
        };
        queue.add(request);
    }

    public void confirm_order(Context context, String uid,String address,String c_code,String c_o,String c_discount){

        CustomProgressDialog customProgressDialog=new CustomProgressDialog(context);
        customProgressDialog.show();


        RequestQueue requestQueue= Volley.newRequestQueue(context);
        StringRequest stringRequest=new StringRequest(Request.Method.POST, ConstantData.CONFIRM_ORDER_METHOD, new Response.Listener<String>() {
            @Override
            public void onResponse(String response) {
                customProgressDialog.dismiss();
                OrderOutputModel p= new Gson().fromJson(response,OrderOutputModel.class);
                if(p.isStatus()){
                    Intent intent = new Intent(context, ThankActivity.class);  // <-- go to ThankActivity instead
                    intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK); // optional: clear back stack
                    context.startActivity(intent);

                }else{
                    Toast.makeText(context, p.getMessage(), Toast.LENGTH_SHORT).show();
                }

            }
        }, new Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError volleyError) {
                customProgressDialog.dismiss();
                Toast.makeText(context, "error:"+volleyError.getLocalizedMessage(), Toast.LENGTH_SHORT).show();
            }
        }){
            @Nullable
            @Override
            protected Map<String, String> getParams() throws AuthFailureError {
                HashMap<String,String> map=new HashMap<>();
                map.put("uid",uid);
                map.put("address",address);
                map.put("c_o",c_o);
                map.put("c_code",c_code);
                map.put("c_discount",c_discount);
                return map;
            }
        };
        requestQueue.add(stringRequest);
    }

    public void removeOrder(Context context, String id,String uid) {
        CustomProgressDialog progressDialog = new CustomProgressDialog(context);
        progressDialog.show();
        RequestQueue queue = Volley.newRequestQueue(context);
        StringRequest request = new StringRequest(
                Request.Method.POST,
                ConstantData.REMOVE_ORDER_METHOD,
                response -> {
                    progressDialog.dismiss();
                    OrderOutputModel o = new Gson().fromJson(response, OrderOutputModel.class);
                    if (o.isStatus()) {
                        Toast.makeText(context, "Order remove....", Toast.LENGTH_SHORT).show();
                        ((CartActivity)context).getOrders(o);
                    }
                },
                error -> {
                    Log.e("SERVER ERROR", error.toString());
                    Toast.makeText(context, "SERVER ERROR: " + error, Toast.LENGTH_SHORT).show();
                }
        ){
            @Nullable
            @Override
            protected Map<String, String> getParams() throws AuthFailureError {
                Map<String,String> map = new HashMap<>();
                map.put("id",id);
                map.put("uid",uid);
                return map;
            }
        };
        queue.add(request);
    }
    public void order_history(Context context, String uid,String status){

        CustomProgressDialog customProgressDialog=new CustomProgressDialog(context);
        customProgressDialog.show();


        RequestQueue requestQueue= Volley.newRequestQueue(context);
        StringRequest stringRequest=new StringRequest(Request.Method.POST, ConstantData.GET_ORDER_HIS_METHOD, new Response.Listener<String>() {
            @Override
            public void onResponse(String response) {
                customProgressDialog.dismiss();
                OrderOutputModel p= new Gson().fromJson(response,OrderOutputModel.class);
                if(p.isStatus() && !p.order.isEmpty()){
                    if(context instanceof Order_History){
                        Toast.makeText(context, "Getting Order History..", Toast.LENGTH_SHORT).show();
                        ((Order_History)context).set(p);

                    }

                }else{
                    Toast.makeText(context, "No order Yet..", Toast.LENGTH_SHORT).show();
                }

//                OrderOutputModel outputModel = new Gson().fromJson(response,OrderOutputModel.class);
//                if (outputModel.isStatus()) {
//                    if(outputModel.order.isEmpty()){
//                        Toast.makeText(context, "No Order", Toast.LENGTH_SHORT).show();
//                    }
//                    else{
//                        Toast.makeText(context, "Order Getting", Toast.LENGTH_SHORT).show();
//                        ((CartActivity)context).getOrders(outputModel);
//                    }

            }
        }, new Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError volleyError) {
                customProgressDialog.dismiss();
                Toast.makeText(context, "error:"+volleyError.getLocalizedMessage(), Toast.LENGTH_SHORT).show();
            }
        }){
            @Nullable
            @Override
            protected Map<String, String> getParams() throws AuthFailureError {
                HashMap<String,String> map=new HashMap<>();
                map.put("uid",uid);
                map.put("status",status);
                return map;
            }
        };
        requestQueue.add(stringRequest);
    }

    public void update_order(Context context, String uid,String qty,String id) {
        CustomProgressDialog progressDialog = new CustomProgressDialog(context);
        progressDialog.show();
        RequestQueue queue = Volley.newRequestQueue(context);
        StringRequest request = new StringRequest(
                Request.Method.POST,
                ConstantData.UPDATE_ORDER_METHOD,
                response -> {
                    progressDialog.dismiss();
                    OrderOutputModel o = new Gson().fromJson(response, OrderOutputModel.class);
                    if (o.isStatus()) {
                        Toast.makeText(context, "Updated Order Getting....", Toast.LENGTH_SHORT).show();
                        ((CartActivity)context).getOrders(o);
                    }
                },
                error -> {
                    Log.e("SERVER ERROR", error.toString());
                    Toast.makeText(context, "SERVER ERROR: " + error, Toast.LENGTH_SHORT).show();
                }
        ){
            @Nullable
            @Override
            protected Map<String, String> getParams() throws AuthFailureError {
                Map<String,String> map = new HashMap<>();
                map.put("uid",uid);
                                map.put("id",id);
                map.put("qty",qty);
                return map;
            }
        };
        queue.add(request);
    }

}
