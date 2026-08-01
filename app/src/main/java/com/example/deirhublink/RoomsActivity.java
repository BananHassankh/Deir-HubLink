package com.example.deirhublink;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

public class RoomsActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_rooms);

        // ربط البطاقة الأولى للغرفة (مكتب خاص صغير)
        CardView cardRoom1 = findViewById(R.id.cardRoom1);

        // برمجة النقر على البطاقة للانتقال للشاشة الرابعة (تفاصيل الغرفة)
        cardRoom1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // الانتقال باستخدام Intent
                Intent intent = new Intent(RoomsActivity.this, RoomDetailsActivity.class);
                startActivity(intent);
            }
        });
    }
}