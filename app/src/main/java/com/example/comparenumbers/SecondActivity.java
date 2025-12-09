package com.example.comparenumbers;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;



public class SecondActivity extends AppCompatActivity {
    TextView txt;
    ImageView img;
    Button buttonBack;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_second);
        txt = findViewById(R.id.Mytext);
        img = findViewById(R.id.image);
        buttonBack = findViewById(R.id.bttnBack);
        Comparison receivedComparison = (Comparison) getIntent().getSerializableExtra("comparison");
        Log.d("DEBUG" , "Feteched data: " + receivedComparison.getImage1());

        txt.setText(receivedComparison.getFullExpression());
        if(receivedComparison.checkExpression() == true){
            img.setImageResource(receivedComparison.getImage1());
        }
        else{
            img.setImageResource(receivedComparison.getImage2());
        }
        buttonBack.setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                Intent intent = new Intent(SecondActivity.this, MainActivity.class);
                startActivity(intent);
            }
        });
    }


}