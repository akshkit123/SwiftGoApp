package com.example.swiftgoapp.api;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.widget.Toast;

import androidx.annotation.Nullable;

import com.android.volley.AuthFailureError;
import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import com.example.swiftgoapp.Activity.HomeActivity;
import com.example.swiftgoapp.Activity.LoginActivity;
import com.example.swiftgoapp.Utlis.ConstantData;
import com.example.swiftgoapp.Utlis.CustomProgressDialog;
import com.example.swiftgoapp.model.PersonOutputModel;
import com.google.gson.Gson;

import java.util.HashMap;
import java.util.Map;

public class Login_Register_Api {

    public void register_user(Context context, String username,String password,String email, String mobileno) {

        String URL = ConstantData.SERVER_ADDRESS + ConstantData.REGISTER_METHOD;
        RequestQueue requestQueue = Volley.newRequestQueue(context);

        StringRequest stringRequest = new StringRequest(Request.Method.POST, URL,
                new Response.Listener<String>() {
                    @Override
                    public void onResponse(String response) {
                        PersonOutputModel p = new Gson().fromJson(response, PersonOutputModel.class);
                        if (p.isStatus()) {
                            Toast.makeText(context, p.getMessage(), Toast.LENGTH_SHORT).show();
                            Intent intent = new Intent(context, LoginActivity.class);
                            context.startActivity(intent);
                        } else {
                            Toast.makeText(context, p.getMessage(), Toast.LENGTH_SHORT).show();
                        }
                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError volleyError) {
                        Toast.makeText(context, "Error: " + volleyError.getLocalizedMessage(), Toast.LENGTH_SHORT).show();
                    }
                }) {
            @Nullable
            @Override
            protected Map<String, String> getParams() throws AuthFailureError {
                HashMap<String, String> map = new HashMap<>();
                map.put("username", username);
                map.put("email", email);
                map.put("password", password);
                map.put("mobileno", mobileno);
                return map;
            }
        };

        requestQueue.add(stringRequest); // Add request to queue
    }

    public void edit_user(Context context,String username,String pic,String email,String mobileno){

        CustomProgressDialog customProgressDialog=new CustomProgressDialog(context);
        customProgressDialog.show();


        String URL= ConstantData.EDIT_PROFILE;
        RequestQueue requestQueue= Volley.newRequestQueue(context);
        StringRequest stringRequest=new StringRequest(Request.Method.POST, URL, new Response.Listener<String>() {
            @Override
            public void onResponse(String response) {
                customProgressDialog.dismiss();
                PersonOutputModel p= new Gson().fromJson(response,PersonOutputModel.class);
                if(p.isStatus()){
                    Toast.makeText(context, p.getMessage(), Toast.LENGTH_SHORT).show();
                    SharedPreferences sp=context.getSharedPreferences(ConstantData.SP_NAME,Context.MODE_PRIVATE);
                    SharedPreferences.Editor editor=sp.edit();
                    editor.putBoolean(ConstantData.SP_IS_LOGIN,true);
                    editor.putString(ConstantData.SP_EMAIL,p.getPerson().getEmail());
//                    editor.putString(ConstantData.SP_IMAGE,p.getPerson().getPic());
                    editor.putString(ConstantData.SP_MOBNO,p.getPerson().getMobileno());
//                    editor.putString(ConstantData.SP,p.getPerson().getPassword());
                    editor.putString(ConstantData.SP_USERNAME,p.getPerson().getUsername());
                    editor.putString(ConstantData.SP_USERID,p.getPerson().getId());
                    editor.commit();
                    Intent intent=new Intent(context, HomeActivity.class);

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
                SharedPreferences sp=context.getSharedPreferences(ConstantData.SP_NAME,Context.MODE_PRIVATE);
                String uid=sp.getString(ConstantData.SP_USERID,"0");
                map.put("username",username);
                map.put("email",email);
                map.put("mobileno",mobileno);
                map.put("uid",uid);
                return map;
            }
        };
        requestQueue.add(stringRequest);
    }

    public void login_user(Context context,String email, String password) {

        String URL = ConstantData.LOGIN_METHOD;
        RequestQueue requestQueue = Volley.newRequestQueue(context);

        StringRequest stringRequest = new StringRequest(Request.Method.POST, URL,
                new Response.Listener<String>() {
                    @Override
                    public void onResponse(String response) {
                        PersonOutputModel p = new Gson().fromJson(response, PersonOutputModel.class);
                        if (p.isStatus()) {
                            SharedPreferences sp = context.getSharedPreferences(ConstantData.SP_NAME,Context.MODE_PRIVATE);
                            SharedPreferences.Editor ed = sp.edit();
                            ed.putString(ConstantData.SP_USERID,p.getPerson().id);
                            ed.putString(ConstantData.SP_EMAIL,p.getPerson().email);
                            ed.putString(ConstantData.SP_MOBNO,p.getPerson().mobileno);
                            ed.putString(ConstantData.SP_USERNAME,p.getPerson().username);
                            ed.putBoolean(ConstantData.SP_IS_LOGIN,true);
                            ed.commit();
                            Toast.makeText(context, p.getMessage(), Toast.LENGTH_SHORT).show();
                            Intent intent = new Intent(context, HomeActivity.class);
                            context.startActivity(intent);
                        } else {
                            Toast.makeText(context, p.getMessage(), Toast.LENGTH_SHORT).show();
                        }
                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError volleyError) {
                        Toast.makeText(context, "Error: " + volleyError.getLocalizedMessage(), Toast.LENGTH_SHORT).show();
                    }
                }) {
            @Nullable
            @Override
            protected Map<String, String> getParams() throws AuthFailureError {
                HashMap<String, String> map = new HashMap<>();
                map.put("email", email);
                map.put("password", password);
                return map;
            }
        };

        requestQueue.add(stringRequest); // Add request to queue
    }
}
