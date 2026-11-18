package com.example.mobileprogramming;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class Area_Perimeter extends AppCompatActivity {

    EditText num1, num2;
    Button ar, pe;
    TextView res;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_area_perimeter);

        num1 = findViewById(R.id.a);
        num2 = findViewById(R.id.b);
        ar = findViewById(R.id.area);
        pe = findViewById(R.id.perimeter);
        res = findViewById(R.id.result);

        ar.setOnClickListener((e) -> {
            String length = num1.getText().toString(),
                    breadth = num2.getText().toString();

            if(length.isEmpty() || breadth.isEmpty()){
                Toast.makeText(Area_Perimeter.this, "Error: Please enter both numbers.", Toast.LENGTH_LONG).show();
                return;
            }

            double l = Double.parseDouble(length),
                    b = Double.parseDouble(breadth);

            double arres = l * b;
            res.setText("Area: "+arres);
        });

        pe.setOnClickListener((e) -> {
            String length = num1.getText().toString(),
                    breadth = num2.getText().toString();

            if(length.isEmpty() || breadth.isEmpty()){
                Toast.makeText(Area_Perimeter.this, "Error: Please enter both numbers.", Toast.LENGTH_LONG).show();
                return;
            }

            double l = Double.parseDouble(length),
                    b = Double.parseDouble(breadth);

            double peres = 2 * (l + b);
            res.setText("Area: "+peres);
        });
    }
}