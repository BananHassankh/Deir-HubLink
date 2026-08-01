package com.example.deirhublink;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;

public class BranchDetailsActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_branch_details);

        // ربط زر "عرض الغرف والمساحات"
        Button btnViewRooms = findViewById(R.id.btnViewRooms);

        // ربط زر "الرجوع" (السهم في الأعلى)
        ImageView btnBack = findViewById(R.id.btnBack);

        // برمجة زر عرض الغرف للانتقال للشاشة الثالثة
        btnViewRooms.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(BranchDetailsActivity.this, RoomsActivity.class);
                startActivity(intent);
            }
        });

        // برمجة زر الرجوع لإنهاء الشاشة الحالية والعودة للأولى
        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish(); // تقوم بإغلاق الـ Activity الحالية
            }
        });
    }
}