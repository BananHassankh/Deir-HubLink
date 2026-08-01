package com.example.deirhublink;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.appcompat.app.AppCompatActivity;

public class MyBookingsActivity extends AppCompatActivity {

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_my_bookings);

        // ربط السهم للرجوع
        ImageView btnBack = findViewById(R.id.btnBack);

        // ربط زر "الرئيسية" من شريط التنقل السفلي
        LinearLayout navHome = findViewById(R.id.navHome);

        navHome.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // الانتقال إلى الشاشة الرئيسية
                Intent intent = new Intent(MyBookingsActivity.this, MainActivity.class);
                // هذا السطر يمنع فتح الشاشة الرئيسية كشاشة جديدة إذا كانت مفتوحة مسبقاً في الخلفية
                intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
                startActivity(intent);
                finish(); // إغلاق شاشة الحجوزات الحالية
            }
        });

        // إنهاء الشاشة والعودة للشاشة التي قبلها
        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
    }
}