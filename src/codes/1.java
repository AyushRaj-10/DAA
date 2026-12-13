
package com.example.myapplication;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    ImageView companyLogo;
    TextView companyName, jobPosition;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        companyLogo = findViewById(R.id.companyLogo);
        companyName = findViewById(R.id.companyName);
        jobPosition = findViewById(R.id.jobPosition);

        companyName.setText("Google");
        jobPosition.setText("Software Engineer");

        companyLogo.setImageResource(R.drawable.company_logo);
    }
}
