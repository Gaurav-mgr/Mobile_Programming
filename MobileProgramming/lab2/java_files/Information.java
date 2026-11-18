package com.example.mobileprogramming;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.Spinner;
import android.widget.Button;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Information extends AppCompatActivity {

    EditText name, address;
    RadioButton male, female;
    CheckBox c1, c2, c3;
    Spinner sp;
    Button submit;

    String[] items = {"Nepal", "USA", "Japan", "South Korea", "Philipine"};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_information);

        name = findViewById(R.id.name);
        address = findViewById(R.id.address);

        male = findViewById(R.id.male);
        female = findViewById(R.id.female);

        c1 = findViewById(R.id.cb1);
        c2 = findViewById(R.id.cb2);
        c3 = findViewById(R.id.cb3);

        sp = findViewById(R.id.spinner);

        submit = findViewById(R.id.submit);

        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, items);
        sp.setAdapter(adapter);


        submit.setOnClickListener((e)->{

            String n = name.getText().toString(),
                    addr = address.getText().toString(),
                    country = sp.getSelectedItem().toString(),
                    gender = "";

            if(male.isChecked()) {
                gender = "male";
            }
            else if(female.isChecked()) {
                gender = "female";
            }


            if(n.isEmpty() || addr.isEmpty() || gender.isEmpty() || country.isEmpty()){
                Toast.makeText(Information.this, "Error: Please enter all informations before submitting.", Toast.LENGTH_LONG).show();
                return;
            }

            StringBuilder hob = new StringBuilder();
            if(c1.isChecked()){
                hob.append(c1.getText().toString()).append(" ");
            }
            if(c2.isChecked()){
                hob.append(c2.getText().toString()).append(" ");
            }
            if(c3.isChecked()){
                hob.append(c3.getText().toString()).append(" ");
            }

            String hobbiesStr = hob.length() > 0 ? hob.toString() : "None";

            Toast.makeText(Information.this, "Name: "+n+"\nAddress: "+addr+"\nGender: "+gender+"\nHobbies: "+hobbiesStr+"\nCountry: "+country, Toast.LENGTH_SHORT).show();

        });

    }
}