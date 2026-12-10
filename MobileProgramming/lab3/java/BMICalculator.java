package com.example.mp_lab3;

import android.app.Activity;
import android.os.Bundle;
import android.widget.*;

public class BMICalculator extends Activity {
    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        setContentView(R.layout.activity_bmicalculator);
        EditText w = findViewById(R.id.weight), h = findViewById(R.id.height);
        TextView out = findViewById(R.id.result);
        findViewById(R.id.calc).setOnClickListener(x -> {

                double kg = Double.parseDouble(w.getText().toString());
                double m = Double.parseDouble(h.getText().toString());
                double bmi = kg / (m * m);
                String s = bmi < 18.5 ? "Underweight" : bmi < 25 ? "Healthy Weight"
                        : bmi < 30 ? "Overweight" : "Obesity";
                out.setText(String.format("BMI: %.1f\nStatus: %s", bmi, s));
        });
    }

}
