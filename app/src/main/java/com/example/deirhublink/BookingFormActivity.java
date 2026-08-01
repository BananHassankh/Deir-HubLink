package com.example.deirhublink;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;

public class BookingFormActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_booking_form);

        // ربط الأزرار بالـ XML
        Button btnReviewBooking = findViewById(R.id.btnReviewBooking);
        ImageView btnBack = findViewById(R.id.btnBack);

        // تفعيل الانتقال للشاشة السادسة (تأكيد الحجز) باستخدام Intent
        btnReviewBooking.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(BookingFormActivity.this, BookingConfirmationActivity.class);
                startActivity(intent);
            }
        });

        // تفعيل زر الرجوع
        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
    }
}