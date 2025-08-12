package com.hanouti.mobile;
import android.os.Bundle;
import android.widget.*;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private Spinner spinnerParts, spinnerCars;
    private Button btnSearch;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        spinnerParts = findViewById(R.id.spinner_parts);
        spinnerCars  = findViewById(R.id.spinner_cars);
        btnSearch    = findViewById(R.id.btn_search);

        // Populate the spinners
        ArrayAdapter<CharSequence> partsAdapter = ArrayAdapter.createFromResource(
                this,
                R.array.parts_array,
                android.R.layout.simple_spinner_item);
        partsAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerParts.setAdapter(partsAdapter);

        ArrayAdapter<CharSequence> carsAdapter = ArrayAdapter.createFromResource(
                this,
                R.array.cars_array,
                android.R.layout.simple_spinner_item);
        carsAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerCars.setAdapter(carsAdapter);

        // Search button action
        btnSearch.setOnClickListener(v -> {
            String selectedPart = spinnerParts.getSelectedItem().toString();
            String selectedCar  = spinnerCars.getSelectedItem().toString();
            Toast.makeText(MainActivity.this,
                    "Searching: " + selectedPart + " + " + selectedCar,
                    Toast.LENGTH_SHORT).show();
        });
    }
}