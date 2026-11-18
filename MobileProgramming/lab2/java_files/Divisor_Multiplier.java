package com.example.mobileprogramming;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Divisor_Multiplier extends AppCompatActivity {

    EditText num1, num2;
    Button div, mul;
    TextView res;
    @SuppressLint("SetTextI18n")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_divisor_multiplier);

        num1 = findViewById(R.id.a);
        num2 = findViewById(R.id.b);
        div = findViewById(R.id.divide);
        mul = findViewById(R.id.multiply);
        res = findViewById(R.id.result);

        div.setOnClickListener((e) -> {
            String a = num1.getText().toString(),
                    b = num2.getText().toString();

            if(a.isEmpty() || b.isEmpty()){
                Toast.makeText(Divisor_Multiplier.this, "Error: Please enter both numbers.", Toast.LENGTH_LONG).show();
                return;
            }

            double n1 = Double.parseDouble(a),
                    n2 = Double.parseDouble(b);

            if(n2 != 0){
                double divres = n1/n2;
                res.setText("Divide: "+divres);
            }else{
                res.setText("Error: Cannot Divide by zero");
            }
        });

        mul.setOnClickListener((e) -> {
            String a = num1.getText().toString(),
                    b = num2.getText().toString();

            if(a.isEmpty() || b.isEmpty()){
                Toast.makeText(Divisor_Multiplier.this, "Error: Please enter both numbers.", Toast.LENGTH_LONG).show();
                return;
            }

            double n1 = Double.parseDouble(a),
                    n2 = Double.parseDouble(b);

            double mulres = n1*n2;
            res.setText("Multiply: "+mulres);

        });
    }
}