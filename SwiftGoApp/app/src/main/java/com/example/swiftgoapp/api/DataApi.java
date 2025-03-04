package com.example.swiftgoapp.api;

import android.content.Context;
import android.widget.Toast;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import com.example.swiftgoapp.Activity.HomeActivity;
import com.example.swiftgoapp.Utlis.ConstantData;
import com.example.swiftgoapp.Utlis.CustomProgressDialog;
import com.example.swiftgoapp.model.DataOutputModel;
import com.google.gson.Gson;

public class DataApi {


    public void getData(Context context) {
        CustomProgressDialog customProgressDialog=new CustomProgressDialog(context);
        customProgressDialog.show();

        RequestQueue requestQueue = Volley.newRequestQueue(context);
        StringRequest stringRequest = new StringRequest(Request.Method.GET, ConstantData.DATA_METHOD, new Response.Listener<String>() {
            @Override
            public void onResponse(String response) {
                customProgressDialog.dismiss();

                DataOutputModel dataOutputModel = new Gson().fromJson(response, DataOutputModel.class);
                Toast.makeText(context, dataOutputModel.getMessage(), Toast.LENGTH_SHORT).show();
                if (dataOutputModel.isStatus()) {
                    ((HomeActivity) context).getData(dataOutputModel);

                }
            }
        }, new Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError error) {
                customProgressDialog.dismiss();
                Toast.makeText(context, "SEVER ERROR:" + error.getLocalizedMessage(), Toast.LENGTH_SHORT).show();
            }
        });

        requestQueue.add(stringRequest);

    }
}