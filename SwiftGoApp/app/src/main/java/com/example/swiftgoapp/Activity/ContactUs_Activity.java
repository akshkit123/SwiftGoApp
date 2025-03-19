package com.example.swiftgoapp.Activity;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.swiftgoapp.R;

public class ContactUs_Activity extends AppCompatActivity {

    ImageView imgContactUs;
    TextView tvCall, tvWhatsapp, tvEmail;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_contact_us);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Initialize Views
        imgContactUs = findViewById(R.id.imgContactUs);
        tvCall = findViewById(R.id.tvCall);
        tvWhatsapp = findViewById(R.id.tvWhatsapp);
        tvEmail = findViewById(R.id.tvEmail);

        // Back button
        imgContactUs.setOnClickListener(v -> {
            Intent intent = new Intent(ContactUs_Activity.this, ProfileActivity.class);
            startActivity(intent);
        });

        // 📞 Call Us
        tvCall.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_DIAL);
            intent.setData(Uri.parse("tel:+916355240520"));
            startActivity(intent);
        });

        // 💬 WhatsApp Support
        tvWhatsapp.setOnClickListener(v -> {
            String phone = "+916355240520";
            String url = "https://wa.me/" + phone.replace("+", "");
            Intent intent = new Intent(Intent.ACTION_VIEW);
            intent.setData(Uri.parse(url));
            try {
                startActivity(intent);
            } catch (Exception e) {
                Toast.makeText(this, "WhatsApp not installed", Toast.LENGTH_SHORT).show();
            }
        });

        // ✉️ Email Support
        tvEmail.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_SENDTO);
            intent.setData(Uri.parse("mailto:swiftgo@gmail.com"));
            intent.putExtra(Intent.EXTRA_SUBJECT, "SwiftGo Support Request");
            try {
                startActivity(intent);
            } catch (Exception e) {
                Toast.makeText(this, "No email app found", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
