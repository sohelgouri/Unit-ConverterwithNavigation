package com.example.unitconverterwithnavigation;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.Locale;

public class ConverterActivity extends AppCompatActivity {

    private String converterType;
    private EditText etValue;
    private Spinner spinnerFrom, spinnerTo;
    private TextView tvResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_converter);

        converterType = getIntent().getStringExtra("CONVERTER_TYPE");
        if (converterType == null) converterType = "Length";

        TextView tvTitle = findViewById(R.id.tvTitle);
        etValue = findViewById(R.id.etValue);
        spinnerFrom = findViewById(R.id.spinnerFrom);
        spinnerTo = findViewById(R.id.spinnerTo);
        Button btnConvert = findViewById(R.id.btnConvert);
        tvResult = findViewById(R.id.tvResult);
        Button btnBack = findViewById(R.id.btnBack);

        tvTitle.setText(converterType + " Converter");
        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle(converterType + " Converter");
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        // Populate Spinners (Dropdown menus)
        String[] units = UnitConverter.getUnits(converterType);
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this, android.R.layout.simple_spinner_item, units);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerFrom.setAdapter(adapter);
        spinnerTo.setAdapter(adapter);
        if (units.length > 1) {
            spinnerTo.setSelection(1);
        }

        btnConvert.setOnClickListener(v -> performConversion());
        btnBack.setOnClickListener(v -> finish()); // Pops back to MainActivity
    }

    private void performConversion() {
        String input = etValue.getText().toString().trim();
        if (input.isEmpty()) {
            tvResult.setText("Please enter a valid number");
            return;
        }
        try {
            double value = Double.parseDouble(input);
            String from = spinnerFrom.getSelectedItem().toString();
            String to = spinnerTo.getSelectedItem().toString();

            double result = UnitConverter.convert(converterType, value, from, to);
            tvResult.setText(String.format(Locale.US, "%.4f %s", result, to));
        } catch (NumberFormatException e) {
            tvResult.setText("Invalid number format");
        }
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}