package com.example.deirhublink;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;

public class BookingConfirmationActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_booking_confirmation);

        // ربط الأزرار من التصميم
        Button btnHome = findViewById(R.id.btnHome);
        Button btnMyBookings = findViewById(R.id.btnMyBookings);
        ImageView btnBack = findViewById(R.id.btnBack);

        // برمجة زر "العودة للرئيسية"
        btnHome.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // الانتقال للشاشة الأولى (MainActivity)
                Intent intent = new Intent(BookingConfirmationActivity.this, MainActivity.class);
                // هذا السطر يقوم بمسح الشاشات السابقة لكي لا يتراكم الكود في الخلفية
                intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
                startActivity(intent);
                finish(); // إغلاق الشاشة الحالية
            }
        });

        // برمجة زر "عرض حجوزاتي" للانتقال للشاشة السابعة
        btnMyBookings.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(BookingConfirmationActivity.this, MyBookingsActivity.class);
                startActivity(intent);
            }
        });

        // برمجة السهم للرجوع
        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
    }
}