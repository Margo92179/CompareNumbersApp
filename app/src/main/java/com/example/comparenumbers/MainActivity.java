package com.example.comparenumbers;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Spinner;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    Spinner spinner;
    Button buttonNext;
    ComparisonList compList;
    ArrayAdapter<String> adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        spinner = findViewById(R.id.details);
        buttonNext = findViewById(R.id.bttnNext);
        compList = new ComparisonList();
        ArrayList<Comparison> comparisonsList = compList.compList;
        ArrayList<String> expressions = new ArrayList<>();
        for (Comparison comp : comparisonsList) {
            expressions.add(comp.getExpression());
        }
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this, android.R.layout.simple_spinner_item, expressions);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinner.setAdapter(adapter);

    }



    public void onClick(View v) {
        Intent intent = new Intent(MainActivity.this, SecondActivity.class);


        int selectedIndex = spinner.getSelectedItemPosition();
        Comparison selectedMulti = compList.getList().get(selectedIndex);
        intent.putExtra("comparison",selectedMulti);

        startActivity(intent);
    }
}
