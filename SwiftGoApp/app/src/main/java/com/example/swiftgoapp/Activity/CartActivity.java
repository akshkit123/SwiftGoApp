package com.example.swiftgoapp.Activity;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.Window;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.swiftgoapp.Adapter.OrderAdapter;
import com.example.swiftgoapp.R;
import com.example.swiftgoapp.Utlis.ConstantData;
import com.example.swiftgoapp.api.CouponApi;
import com.example.swiftgoapp.api.OrderApi;
import com.example.swiftgoapp.model.CouponModel;
import com.example.swiftgoapp.model.CouponOutputModel;
import com.example.swiftgoapp.model.OrderModel;
import com.example.swiftgoapp.model.OrderOutputModel;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.razorpay.Checkout;
import com.razorpay.PaymentResultListener;

import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;

public class CartActivity extends AppCompatActivity  implements PaymentResultListener {

    ArrayList<OrderModel> orders;
    ArrayList<CouponModel> coupon;
    RecyclerView recyclerCart;

    ImageView ivBack, tvChangeAddress;

    String c_code = "none";
    double c_discount = 0;
    String c_o = "cash";
    double amt = 0, tot = 0;
    String address = "";

    String uid = "0";
    String mob = "";

    boolean isApply = false;

//    RadioButton rbtnCOD,rbtnOnline;

    FrameLayout codContainer,onlineContainer;
    Button btnSaveAddress, btnCheckout, btnApplyCoupon;
    LinearLayout nonem,non;

    TextView tvAmount, etCouponCode, tvgst, tvcoupon, tvViewCoupons,deli,

            tvTotalAmount, t1, t2, t3, t4, t5, t6, tvaddress, phoneNumber,tvAddItem;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_cart);

        Window window = getWindow();
        window.setStatusBarColor(ContextCompat.getColor(this, R.color.lightgreen));

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;

        });
        try {
            Intent intent= getIntent();
            coupon = (ArrayList<CouponModel>) intent.getSerializableExtra("coupons");
        }catch (Exception e){
        }

        btnCheckout = findViewById(R.id.btnCheckout);
        tvViewCoupons = findViewById(R.id.tvViewCoupons);
        btnApplyCoupon = findViewById(R.id.btnApplyCoupon);
        etCouponCode = findViewById(R.id.etCouponCode);
        tvAddItem=findViewById(R.id.tvAddItem);
        non=findViewById(R.id.non);
        nonem=findViewById(R.id.nonem);


        SharedPreferences sp = getSharedPreferences(ConstantData.SP_NAME, MODE_PRIVATE);
        uid = sp.getString(ConstantData.SP_USERID, "");
        mob = sp.getString(ConstantData.SP_MOBNO, "");


        final BottomSheetDialog bottomSheetTeacherDialog = new BottomSheetDialog(CartActivity.this);

        View layout = LayoutInflater.from(CartActivity.this).inflate(R.layout.address, null);

        bottomSheetTeacherDialog.setContentView(layout);
        t1 = layout.findViewById(R.id.t1);
        t2 = layout.findViewById(R.id.t2);
        t3 = layout.findViewById(R.id.t3);
        t4 = layout.findViewById(R.id.t4);
        t5 = layout.findViewById(R.id.t5);
        t6 = layout.findViewById(R.id.t6);
        btnSaveAddress = layout.findViewById(R.id.btnSaveAddress);
        recyclerCart = findViewById(R.id.recyclerCart);
        tvAmount = findViewById(R.id.tvAmount);
        tvgst = findViewById(R.id.tvgst);
        non=findViewById(R.id.non);

        tvcoupon = findViewById(R.id.tvcoupon);
        tvaddress = findViewById(R.id.tvaddress);
        ivBack = findViewById(R.id.ivBack);
        tvTotalAmount = findViewById(R.id.tvTotalAmount);
        tvChangeAddress = findViewById(R.id.tvChangeAddress);
        phoneNumber = findViewById(R.id.phoneNumber);
        onlineContainer = findViewById(R.id.onlineContainer);
        codContainer = findViewById(R.id.codContainer);
        deli = findViewById(R.id.deli);

        ivBack.setOnClickListener(v -> {
            finish();
        });



        phoneNumber.setText(mob);

        // Default Selection (COD)
        codContainer.setSelected(true);
        codContainer.setBackgroundResource(R.drawable.payment_selector);
        onlineContainer.setBackgroundResource(R.drawable.payment_selector);

        View.OnClickListener listener = v -> {
            // Reset selection for both
            onlineContainer.setSelected(false);
            codContainer.setSelected(false);

            // Apply selection to clicked item
            v.setSelected(true);

            // Change Background Color
            onlineContainer.setBackgroundResource(R.drawable.payment_selector);
            codContainer.setBackgroundResource(R.drawable.payment_selector);

            // Update payment method
            c_o = (v == onlineContainer) ? "ONLINE" : "CASH";
        };

// Apply click listeners
        onlineContainer.setOnClickListener(listener);
        codContainer.setOnClickListener(listener);

        bottomSheetTeacherDialog.setCancelable(false);

        bottomSheetTeacherDialog.setCanceledOnTouchOutside(true);

        btnSaveAddress.setOnClickListener(v -> {

            String houseNo = t1.getText().toString().trim();
            String addressLine1 = t2.getText().toString().trim();
            String addressLine2 = t3.getText().toString().trim();
            String city = t4.getText().toString().trim();
            String state = t5.getText().toString().trim();
            String postalCode = t6.getText().toString().trim();

            if (houseNo.isEmpty()) {
                t1.setError("Enter House No");
                t1.requestFocus();
                return;
            }
            if (addressLine1.isEmpty()) {
                t2.setError("Enter Address Line 1");
                t2.requestFocus();
                return;
            }
            if (city.isEmpty()) {
                t4.setError("Enter City");
                t4.requestFocus();
                return;
            }
            if (state.isEmpty()) {
                t5.setError("Enter State");
                t5.requestFocus();
                return;
            }
            if (postalCode.isEmpty()) {
                t6.setError("Enter Postal Code");
                t6.requestFocus();
                return;
            }
            if (postalCode.length() != 6) {
                t6.setError("Enter a valid 6-digit Postal Code");
                t6.requestFocus();
                return;
            }

            // If validation passes, set address
            address = houseNo + ", " + addressLine1 + ", " + city + ", " + state + ", " + postalCode;
            tvaddress.setText(address);
            bottomSheetTeacherDialog.dismiss();
        });
//            address = t1.getText().toString() + "," + t2.getText().toString() + "," + t4.getText().toString() + "," + t5.getText().toString() + "," + t6.getText().toString();
//            tvaddress.setText(address);
//            bottomSheetTeacherDialog.dismiss();
//        });


        tvChangeAddress.setOnClickListener(v -> {
            bottomSheetTeacherDialog.show();
        });


        etCouponCode.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                removeCoupon();
            }

            @Override
            public void afterTextChanged(Editable s) {

            }
        });

        btnApplyCoupon.setOnClickListener(v -> {
            String code = etCouponCode.getText().toString().trim();
            if (code.isEmpty() && code == null) {
                Toast.makeText(this, "Please Enter Coupon ", Toast.LENGTH_SHORT).show();
            } else {
                if (isApply) {
                    Toast.makeText(this, "Coupon Already Applied", Toast.LENGTH_SHORT).show();
                } else {
                    new CouponApi().apply_coupon(this, code);
                }

            }
        });


        btnCheckout.setOnClickListener(v -> {
            if(address == null || address == "") {
                Toast.makeText(this, "Please Enter Address", Toast.LENGTH_SHORT).show();
            } else  {
                if (c_o.equals("CASH")){
                    new OrderApi().confirm_order(
                            this,
                            uid,
                            address,
                            c_code,
                            "CASH",
                            String.valueOf(c_discount)
                    );
                    // After confirming order, go to ThankYou screen
                    onOrderSuccess();

                } else if (c_o.equals("ONLINE")) {
                    openRazorPay();
                }
                else {
                    Toast.makeText(this, "Please select payment method....", Toast.LENGTH_SHORT).show();
                }
            }
        });

        tvAddItem.setOnClickListener(v -> {
            Intent intent = new Intent(this, HomeActivity.class);
            startActivity(intent);
        });

        tvViewCoupons.setOnClickListener(v -> {
            Intent i1 = new Intent(CartActivity.this, CouponActivity.class);
            i1.putExtra("coupons", coupon);
            startActivity(i1);
        });

        if (uid.equals("0")) {
            Intent intent = new Intent(this, LoginActivity.class);
            startActivity(intent);
        } else {
            new OrderApi().getOrder(this, uid);

        }
    }

    public void onOrderSuccess() {
        Intent intent = new Intent(CartActivity.this, ThankActivity.class);
        startActivity(intent);
        finish(); // optional, to remove CartActivity from the stack
    }

    public void getOrders(OrderOutputModel data) {

        if(data.getOrder().size()==0){
            non.setVisibility(View.GONE);
            nonem.setVisibility(View.VISIBLE);
        }else{
            non.setVisibility(View.VISIBLE);
            nonem.setVisibility(View.GONE);
        }

        amt = 0;
        tot = 0;

        for (int i = 0; i < data.getOrder().size(); i++) {
            amt += data.getOrder().get(i).getTot_amount();
        }

        double g = amt * 0.12;
        tot = amt + g+40;
        tvAmount.setText(String.format("₹%.2f", amt));
        tvgst.setText(String.format("+ ₹%.2f", g));
        deli.setText(String.valueOf(40));


        tvTotalAmount.setText(String.format("₹%.2f", tot));

        orders = data.getOrder();
        recyclerCart.setLayoutManager(new LinearLayoutManager(this));
        recyclerCart.setAdapter(new OrderAdapter(orders,new OrderAdapter.OnItemClickListener() {
            @Override
            public void add(OrderModel order) {
                new OrderApi().update_order(CartActivity.this, uid, String.valueOf(order.getQty()), order.getId());

            }

            @Override
            public void minus(OrderModel order) {
                new OrderApi().update_order(CartActivity.this, uid, String.valueOf(order.getQty()), order.getId());

            }

            public void remove(OrderModel order) {
                new OrderApi().removeOrder(CartActivity.this,  order.getId(),uid);
            }

        }));
    }

    public void openRazorPay(){
        Checkout checkout = new Checkout();

        // set your id as below
        checkout.setKeyID("YOUR_RAZORPAY_KEY_ID");

        // set image
        checkout.setImage(R.mipmap.ic_launcher);

        // initialize json object
        JSONObject object = new JSONObject();
        try {
            // to put name
            object.put("name", "SwiftGo");

            // put description
            object.put("description", "Test payment");

            // to set theme color
            object.put("theme.color", "#3D8D7A");

            // put the currency
            object.put("currency", "INR");

            // put amount
            object.put("amount", (int) (tot * 100));

            // put mobile number
            object.put("prefill.contact", "6355240520");

            // put email
            object.put("prefill.email", "akshaydarji575@gmail.com");

            // open razorpay to checkout activity
            checkout.open(CartActivity.this, object);
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    public void recalculateTotal() {
        double amt = 0;
        double tot = 0;
        double disc = 0;
        double qty = 0;

        for (OrderModel order : orders) {
            amt += order.getTot_amount() * order.getQty();
            disc = (amt * order.getC_discount()) / 100;
            qty = order.getQty();
        }
        double g = amt * 0.12;
        tot = amt + g;
        tvcoupon.setText("₹" + disc * qty);
        tvAmount.setText("₹" + amt);
        tvgst.setText("₹%.2f" + g);
        deli.setText(String.valueOf(40));
        tvTotalAmount.setText("₹" + tot);
    }

    public void setcoupon(CouponOutputModel model) {

        c_code = model.getCoupon_data().getC_code();

        double discountPercent = Double.parseDouble(model.getCoupon_data().getC_discount());
        c_discount = (amt * discountPercent) / 100;
        tot = (amt - c_discount) + (amt * 0.12);
        double discvalue = amt - c_discount;
        double g = discvalue * 0.12;
        tot = discvalue + g;
        tvgst.setText(String.format("+ ₹%.2f", g));
        tvTotalAmount.setText(String.format("₹%.2f", tot));
//        tvTotalAmount.setText(tot + "");
        tvcoupon.setText(String.format("- ₹%.2f", c_discount));
        isApply = true;
    }



    public void removeCoupon() {
        if (isApply) {
            tot = tot + c_discount;
            tvTotalAmount.setText(Math.round(tot) + "");
            tvcoupon.setText("0");
            isApply = false;
        }
    }

    @Override
    public void onPaymentSuccess(String s) {
        new OrderApi().confirm_order(
                this,
                uid,
                address,
                c_code,
                "CASH",
                String.valueOf(c_discount)
        );
        onOrderSuccess();
    }

    @Override
    public void onPaymentError(int i, String s) {
        Toast.makeText(this, "Payment Failed! Retry Payment", Toast.LENGTH_SHORT).show();
    }
}