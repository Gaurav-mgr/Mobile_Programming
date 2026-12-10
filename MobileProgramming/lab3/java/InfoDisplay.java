package com.example.mp_lab3;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.*;

public class InfoDisplay extends Activity {
    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        setContentView(R.layout.activity_information);
        // Reuse the same layout: hide the form and show only the result
        LinearLayout root = findViewById(R.id.root);
        for (int i = 0; i < root.getChildCount(); i++)
            root.getChildAt(i).setVisibility(android.view.View.GONE);
        TextView out = findViewById(R.id.result);
        out.setVisibility(android.view.View.VISIBLE);
        out.setText(getIntent().getStringExtra("info"));
    }

}
