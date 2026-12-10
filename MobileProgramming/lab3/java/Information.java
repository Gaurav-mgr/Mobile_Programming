package com.example.mp_lab3;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.*;

public class Information extends Activity {
    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        setContentView(R.layout.activity_information);
        EditText name = findViewById(R.id.name), address = findViewById(R.id.address);
        RadioGroup gender = findViewById(R.id.gender);
        Spinner program = findViewById(R.id.program);
        program.setAdapter(new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item,
                new String[]{"BCA", "BIT", "BSc CSIT", "BE Computer", "BBA"}));
        findViewById(R.id.send).setOnClickListener(x -> {
            RadioButton g = findViewById(gender.getCheckedRadioButtonId());
            if (name.getText().toString().trim().isEmpty() || g == null) {
                Toast.makeText(this, "Enter name and select gender", Toast.LENGTH_SHORT).show();
                return;
            }
            StringBuilder hobbies = new StringBuilder();
            for (int id : new int[]{R.id.reading, R.id.sports, R.id.music}) {
                CheckBox c = findViewById(id);
                if (c.isChecked()) hobbies.append(c.getText()).append(" ");
            }
            String info = "Name: " + name.getText() + "\nAddress: " + address.getText()
                    + "\nGender: " + g.getText() + "\nHobbies: " + hobbies
                    + "\nProgram: " + program.getSelectedItem();
            startActivity(new Intent(this, ResultActivity.class).putExtra("info", info));
        });
    }

}