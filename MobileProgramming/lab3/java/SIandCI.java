package com.example.mp_lab3;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.*;

public class SIandCI extends Activity {
    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        setContentView(R.layout.activity_siand_ci);
        // Reuse the same layout: hide the inputs and show the result
        for (int id : new int[]{R.id.principal, R.id.rate, R.id.time, R.id.calc})
            findViewById(id).setVisibility(android.view.View.GONE);
        findViewById(R.id.result).setVisibility(android.view.View.VISIBLE);
        Intent i = getIntent();
        double p = i.getDoubleExtra("p", 0), r = i.getDoubleExtra("r", 0), t = i.getDoubleExtra("t", 0);
        double si = p * r * t / 100;
        double ci = p * Math.pow(1 + r / 100, t) - p;   // compounded yearly
        TextView out = findViewById(R.id.result);
        out.setText(String.format("Simple Interest: %.2f\nCompound Interest: %.2f", si, ci));
    }

}

