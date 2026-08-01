package com.example.deirhublink;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // ربط البطاقة الأولى (الفرع الرئيسي) من ملف التصميم
        CardView cardBranch1 = findViewById(R.id.cardBranch1);

        // ربط زر "الحجوزات" من شريط التنقل السفلي
        LinearLayout navBookings = findViewById(R.id.navBookings);

        navBookings.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // الانتقال إلى شاشة حجوزاتي
                Intent intent = new Intent(MainActivity.this, MyBookingsActivity.class);
                startActivity(intent);
            }
        });

        // إضافة حدث النقر على البطاقة للانتقال للشاشة الثانية
        cardBranch1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // استخدام Explicit Intent لفتح شاشة تفاصيل الفرع
                Intent intent = new Intent(MainActivity.this, BranchDetailsActivity.class);
                startActivity(intent);
            }
        });
    }

}