package com.example.mp_lab3;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.*;

public class ChildActivity extends Activity {
    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        setContentView(R.layout.activity_parent_child);
        // Reuse the same layout: show only the child controls
        findViewById(R.id.open).setVisibility(android.view.View.GONE);
        findViewById(R.id.result).setVisibility(android.view.View.GONE);
        findViewById(R.id.back).setVisibility(android.view.View.VISIBLE);
        EditText msg = findViewById(R.id.msg);
        msg.setVisibility(android.view.View.VISIBLE);
        findViewById(R.id.back).setOnClickListener(x -> {
            setResult(RESULT_OK, new Intent().putExtra("msg", msg.getText().toString()));
            finish();
        });
    }

}