package com.example.mp_lab3;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.*;

public class ParentActivity extends Activity {
    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        setContentView(R.layout.activity_parent_child);
        findViewById(R.id.open).setOnClickListener(x ->
                startActivityForResult(new Intent(this, ChildActivity.class), 1));
    }

    @Override
    protected void onActivityResult(int request, int result, Intent data) {
        super.onActivityResult(request, result, data);
        if (request == 1 && result == RESULT_OK && data != null) {
            TextView out = findViewById(R.id.result);
            out.setText("From child: " + data.getStringExtra("msg"));
        }
    }
}