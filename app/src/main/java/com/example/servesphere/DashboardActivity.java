package com.example.servesphere;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class DashboardActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        TextView dashboardText = findViewById(R.id.dashboard_text);
        dashboardText.setText("Welcome to ServeSphere Dashboard!");
    }
}
