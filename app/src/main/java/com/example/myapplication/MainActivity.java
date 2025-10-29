package com.example.myapplication;


import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.QuickContactBadge;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Random;

public class MainActivity extends AppCompatActivity {
    private TextView mark;
    private TextView falsee;
    private TextView correct;
    private TextView number1;
    private TextView number2;
    private Button random;
    private Button to20;
    private Button to100;
    private EditText answer;
    private Button check;
    private int x,y;
    private int markCount,correctcount,falseecount;
    private boolean Challenge=false,Random=false,To20=false;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        mark=findViewById(R.id.mark);
        falsee=findViewById(R.id.falsee);
        correct=findViewById(R.id.correct);


        number1=findViewById(R.id.number1);
        number2=findViewById(R.id.number2);
        random=findViewById(R.id.random);
        to20=findViewById(R.id.to20);
        to100=findViewById(R.id.challenge);
        answer=findViewById(R.id.answer);
        check=findViewById(R.id.check);
        random.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                x = (int)((Math.random()*9)+1);
                y = (int)((Math.random()*9)+1);
                number1.setText(x+"");
                number2.setText(y+"");
                Random=true;
            }
        });
        to20.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                x = (int)((Math.random()*9)+10);
                y = (int)((Math.random()*9)+1);
                number1.setText(x+"");
                number2.setText(y+"");
                To20=true;
            }
        });
        to100.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                x = (int)((Math.random()*99)+1);
                y = (int)((Math.random()*99)+1);
                number1.setText(x+"");
                number2.setText(y+"");
                Challenge=true;
            }
        });
        check.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                int rightAnswer = Integer.parseInt(answer.getText().toString().trim());
                if(Random==true){
                    if(rightAnswer==x*y){
                        markCount+=2;
                        mark.setText("mark="+markCount+"");
                        correctcount++;
                        correct.setText("correct="+correctcount+"");
                        Toast.makeText(MainActivity.this, "your answer is true ", Toast.LENGTH_SHORT).show();
                    }
                    else {
                        falseecount++;
                        falsee.setText("false="+falseecount+"");
                    }
                }
                if(To20==true){
                    if(rightAnswer==x*y){
                        markCount+=5;
                        mark.setText("mark="+markCount+"");
                        correctcount++;
                        correct.setText("correct="+correctcount+"");
                        Toast.makeText(MainActivity.this, "your answer is true", Toast.LENGTH_SHORT).show();
                    }
                    else {
                        falseecount++;
                        falsee.setText("false="+falseecount+"");
                    }
                }
                if(Challenge==true){
                    if(rightAnswer==x*y){
                        markCount+=10;
                        mark.setText("mark="+markCount+"");
                        correctcount++;
                        correct.setText("correct="+correctcount+"");
                        Toast.makeText(MainActivity.this, "your answer is true", Toast.LENGTH_SHORT).show();
                    }
                    else {
                        falseecount++;
                        falsee.setText("false="+falseecount+"");
                    }
                }
                Challenge=false;
                To20=false;
                Random=false;
            }
        });
    }
}