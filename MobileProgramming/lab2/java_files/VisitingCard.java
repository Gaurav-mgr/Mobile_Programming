package com.example.mobileprogramming;

import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;

public class VisitingCard extends AppCompatActivity {

    private LinearLayout frontLayout, backLayout;
    private ImageView logo;
    private TextView tvMoreDetails;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_visiting_card);

        // Bind views
        ConstraintLayout mainLayout = findViewById(R.id.main);
        frontLayout = findViewById(R.id.frontlayout);
        backLayout = findViewById(R.id.backlayout);
        logo = findViewById(R.id.logo);
        tvMoreDetails = findViewById(R.id.moredetails);

        // Toggle logic when clicking anywhere on the main screen / card container
        View.OnClickListener toggleCardListener = v -> {
            if (frontLayout.getVisibility() == View.VISIBLE) {
                // Switch to Back Layout
                frontLayout.setVisibility(View.GONE);
                mainLayout.setBackgroundColor(ContextCompat.getColor(this, R.color.visiting_background));
                logo.setVisibility(View.VISIBLE);
                logo.setImageDrawable(ContextCompat.getDrawable(this, R.drawable.whitelogo)); // Optional: hide top-right logo if back card has its own layout
                backLayout.setVisibility(View.VISIBLE);
                tvMoreDetails.setText("(Click anywhere to go back)");
            } else {
                // Switch to Front Layout
                backLayout.setVisibility(View.GONE);
                frontLayout.setVisibility(View.VISIBLE);
                mainLayout.setBackgroundColor(ContextCompat.getColor(this, R.color.white));
                logo.setVisibility(View.VISIBLE);
                logo.setImageDrawable(ContextCompat.getDrawable(this, R.drawable.logo));
                tvMoreDetails.setText("(Click anywhere for more details)");
            }
        };

        // Attach listener to the layouts so clicking anywhere toggles them
        frontLayout.setOnClickListener(toggleCardListener);
        backLayout.setOnClickListener(toggleCardListener);
        tvMoreDetails.setOnClickListener(toggleCardListener);
        mainLayout.setOnClickListener(toggleCardListener);
    }
}