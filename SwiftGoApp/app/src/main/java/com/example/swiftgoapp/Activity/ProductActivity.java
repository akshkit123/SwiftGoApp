package com.example.swiftgoapp.Activity;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.util.Log;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.Volley;
import com.example.swiftgoapp.Adapter.ProductAdapter;
import com.example.swiftgoapp.R;
import com.example.swiftgoapp.Utlis.ConstantData;
import com.example.swiftgoapp.model.ProductModel;

import org.json.JSONArray;
import org.json.JSONObject;

import java.util.ArrayList;

public class ProductActivity extends AppCompatActivity {
    RecyclerView rcylProduct;

    ImageView backButtonprod;
    ArrayList<ProductModel> productList;
    ProductAdapter productAdapter;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_product);

        rcylProduct = findViewById(R.id.rcylProduct);
        backButtonprod = findViewById(R.id.backButton);
        backButtonprod.setOnClickListener(v -> finish());

        rcylProduct.setLayoutManager(new GridLayoutManager(this, 2));

        productList = new ArrayList<>();
        productAdapter = new ProductAdapter(this,productList);
        rcylProduct.setAdapter(productAdapter);

        // ✅ Get Subcategory Name from Intent
        String subcategoryName = getIntent().getStringExtra("subcategory_name");
        if (subcategoryName != null && !subcategoryName.isEmpty()) {
            fetchProducts(subcategoryName);
        } else {
            Toast.makeText(this, "Subcategory Name is missing!", Toast.LENGTH_SHORT).show();
        }
    }

    private void fetchProducts(String subcategoryName) {

        String url = ConstantData.GET_PRODUCTS_BY_SUBCATEGORY + subcategoryName; // ✅ Uses subcategory_name
        Log.d("ProductActivity", "Fetching products from: " + url);

        RequestQueue queue = Volley.newRequestQueue(this);
        JsonObjectRequest request = new JsonObjectRequest(Request.Method.GET, url, null,
                response -> {
                    try {
                        JSONArray productsArray = response.getJSONArray("products");
                        productList.clear();

                        for (int i = 0; i < productsArray.length(); i++) {
                            JSONObject productObject = productsArray.getJSONObject(i);

                            String id = productObject.getString("id");
                            String name = productObject.getString("product_name");
                            String category = productObject.getString("category_type");
                            String subcategory = productObject.getString("subcategory_type");
                            String sp = productObject.getString("product_sp");
                            String cp = productObject.getString("product_cp");
                            String qty = productObject.getString("product_qty");
                            String discount = productObject.getString("product_dis");
                            String desc = productObject.getString("product_desc");
                            String mainImage = productObject.getString("product_mpic");
                            String image = productObject.getString("product_pic");
                            String updatedAt = productObject.getString("updated_at"); // ✅ Add missing field
                            String createdAt = productObject.getString("created_at"); // ✅ Add missing field

                            ProductModel product = new ProductModel(
                                    id, name, category, subcategory, sp, cp, qty, discount, desc,
                                    mainImage, image, updatedAt, createdAt, true
                            );

                            productList.add(product);
                        }

                        productAdapter.notifyDataSetChanged();
                    } catch (Exception e) {
                        e.printStackTrace();
                        Toast.makeText(this, "Error parsing data", Toast.LENGTH_SHORT).show();
                    }


                },
                error -> {
                    Log.e("ProductActivity", "Volley Error: " + error.getMessage());
                    Toast.makeText(this, "Failed to fetch products!", Toast.LENGTH_SHORT).show();
                });

        queue.add(request);

    }
}
