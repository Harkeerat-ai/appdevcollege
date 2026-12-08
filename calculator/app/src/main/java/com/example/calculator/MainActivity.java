package com.example.calculator;

import android.os.Bundle;
import android.widget.TextView;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        EditText input1 = findViewById(R.id.in1);
        EditText input2 = findViewById(R.id.in2);
        Button add = findViewById(R.id.add);
        Button sub = findViewById(R.id.sub);
        Button mul = findViewById(R.id.mul);
        Button div = findViewById(R.id.div);
        Button showhistory = findViewById(R.id.sh);
        Button clearhistory = findViewById(R.id.ch);
        TextView output = findViewById(R.id.output);
        TextView history = findViewById(R.id.history);
        ArrayList<String> History = new ArrayList<>();
        add.setOnClickListener(v -> {
            double num1 = Double.parseDouble(input1.getText().toString());
            double num2 = Double.parseDouble(input2.getText().toString());
            output.setText("Solution: " + (num1 + num2));
            History.add(num1+"+"+num2+"="+(num1+num2));
        });
        sub.setOnClickListener(v -> {
            double num1 = Double.parseDouble(input1.getText().toString());
            double num2 = Double.parseDouble(input2.getText().toString());
            output.setText("Solution: " + (num1 - num2));
            History.add(num1+"-"+num2+"="+(num1-num2));
        });
        mul.setOnClickListener(v -> {
            double num1 = Double.parseDouble(input1.getText().toString());
            double num2 = Double.parseDouble(input2.getText().toString());
            output.setText("Solution: " + (num1 * num2));
            History.add(num1+"*"+num2+"="+(num1*num2));
        });
        div.setOnClickListener(v -> {
            double num1 = Double.parseDouble(input1.getText().toString());
            double num2 = Double.parseDouble(input2.getText().toString());
            if(num2!=0){
                output.setText("Solution: " + (num1 / num2));
                History.add(num1+"/"+num2+"="+(num1/num2));
            }else{
                output.setText("Error: Cannot Divide by 0");
            }
        });
    }
}