package com.example.mp_lab3;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.*;

public class InputSIandCI extends Activity {
    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        setContentView(R.layout.activity_siand_ci);
        EditText p = findViewById(R.id.principal), r = findViewById(R.id.rate), t = findViewById(R.id.time);
        findViewById(R.id.calc).setOnClickListener(x -> {
            try {
                Intent i = new Intent(this, SIandCI.class);
                i.putExtra("p", Double.parseDouble(p.getText().toString()));
                i.putExtra("r", Double.parseDouble(r.getText().toString()));
                i.putExtra("t", Double.parseDouble(t.getText().toString()));
                startActivity(i);
            } catch (NumberFormatException e) {
                Toast.makeText(this, "Fill all fields with numbers", Toast.LENGTH_SHORT).show();
            }
        });
    }

}