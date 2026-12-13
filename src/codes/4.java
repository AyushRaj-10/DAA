package com.example.wallpaper;

import android.app.WallpaperManager;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import java.io.IOException;

public class MainActivity extends AppCompatActivity {

    Button changewallpaper;
    WallpaperManager wpm;

    Handler handler = new Handler(Looper.getMainLooper());

    int id = 0;

    int[] wallpapers = {
            R.drawable.one,
            R.drawable.two,
            R.drawable.three,
            R.drawable.four,
            R.drawable.five
    };

    Runnable wallpaperRunnable = new Runnable() {
        @Override
        public void run() {
            changeWallpaper();
            handler.postDelayed(this, 30000);
        }
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        wpm = WallpaperManager.getInstance(this);

        changewallpaper = findViewById(R.id.btn_click);

        changewallpaper.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                handler.removeCallbacks(wallpaperRunnable);

                changeWallpaper();

                handler.postDelayed(wallpaperRunnable, 30000);
            }
        });
    }

    private void changeWallpaper() {

        try {
            wpm.setResource(wallpapers[id]);

            Toast.makeText(this,
                    "Wallpaper Changed Successfully!",
                    Toast.LENGTH_SHORT).show();

            id = (id + 1) % wallpapers.length;

        } catch (IOException e) {
            e.printStackTrace();

            Toast.makeText(this,
                    "Unable to change wallpaper",
                    Toast.LENGTH_SHORT).show();
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        handler.removeCallbacks(wallpaperRunnable);
    }
}


// <uses-permission android:name="android.permission.SET_WALLPAPER"/> -> AndroidManifest.xml