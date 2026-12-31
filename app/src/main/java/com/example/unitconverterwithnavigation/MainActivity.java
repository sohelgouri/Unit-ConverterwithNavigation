package com.example.unitconverterwithnavigation;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button btnLength = findViewById(R.id.btnLength);
        Button btnWeight = findViewById(R.id.btnWeight);
        Button btnTemperature = findViewById(R.id.btnTemperature);

        btnLength.setOnClickListener(v -> openConverter("Length"));
        btnWeight.setOnClickListener(v -> openConverter("Weight"));
        btnTemperature.setOnClickListener(v -> openConverter("Temperature"));
    }

    private void openConverter(String type) {
        Intent intent = new Intent(MainActivity.this, ConverterActivity.class);
        intent.putExtra("CONVERTER_TYPE", type);
        startActivity(intent);
    }
}