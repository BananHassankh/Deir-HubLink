package com.example.deirhublink;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class RoomDetailsActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_room_details);

        // 1. ربط العناصر الأساسية
        Button btnBookNow = findViewById(R.id.btnBookNow);
        ImageView btnBack = findViewById(R.id.btnBack);

        // 2. ربط عناصر شريط التنقل السفلي
        LinearLayout navHome = findViewById(R.id.navHome);
        LinearLayout navBookings = findViewById(R.id.navBookings);
        LinearLayout navFavorites = findViewById(R.id.navFavorites);
        LinearLayout navProfile = findViewById(R.id.navProfile);

        // --- برمجة الأزرار الأساسية ---

        btnBookNow.setOnClickListener(v -> {
            Intent intent = new Intent(RoomDetailsActivity.this, BookingFormActivity.class);
            startActivity(intent);
        });

        btnBack.setOnClickListener(v -> finish());

        // --- برمجة شريط التنقل السفلي ---

        navHome.setOnClickListener(v -> {
            // العودة للشاشة الرئيسية (MainActivity)
            Intent intent = new Intent(RoomDetailsActivity.this, MainActivity.class);
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
            startActivity(intent);
        });

        navBookings.setOnClickListener(v -> {
            // يمكن إضافة شاشة الحجوزات لاحقاً
            Toast.makeText(this, "شاشة الحجوزات قيد التطوير", Toast.LENGTH_SHORT).show();
        });

        navFavorites.setOnClickListener(v -> {
            Toast.makeText(this, "شاشة المفضلة قيد التطوير", Toast.LENGTH_SHORT).show();
        });

        navProfile.setOnClickListener(v -> {
            Toast.makeText(this, "شاشة الملف الشخصي قيد التطوير", Toast.LENGTH_SHORT).show();
        });
    }
}
