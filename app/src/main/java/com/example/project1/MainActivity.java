package com.example.project1;

import android.content.Intent; // Tambahkan ini
import android.os.Bundle;
import android.view.View;      // Tambahkan ini
import android.widget.Button;   // Tambahkan ini

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            // Menghapus padding agar background bisa memenuhi layar (edge-to-edge)
            return insets;
        });

        // 1. Deklarasikan tombolnya
        Button myButton = findViewById(R.id.button2);

        // 2. Set aksi ketika diklik
        myButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // 3. Pindah ke AboutUs (bukan SecondActivity)
                Intent intent = new Intent(MainActivity.this, AboutUs.class);
                startActivity(intent);
            } // Tutup onClick
        }); // Tutup setOnClickListener
    } // Tutup onCreate
} // Tutup MainActivity