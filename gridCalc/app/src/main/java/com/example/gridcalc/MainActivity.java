package com.example.gridcalc;

import android.os.Bundle;
import android.widget.EditText;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

import java.util.concurrent.atomic.AtomicInteger;


public class MainActivity extends AppCompatActivity {

    int num1,num2;
    int result=0;
    char c;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        EditText input = findViewById(R.id.editText);

        Button equals = findViewById(R.id.equalsButton);
        Button clear = findViewById(R.id.clearButton);
        Button nine = findViewById(R.id.nineButton);
        Button add = findViewById(R.id.plusButton);
        Button six = findViewById(R.id.sixButton);
        Button seven = findViewById(R.id.sevenButton);
        Button eight = findViewById(R.id.eightButton);
        Button sub = findViewById(R.id.minusButton);
        Button five = findViewById(R.id.fiveButton);
        Button four = findViewById(R.id.fourButton);
        Button three = findViewById(R.id.threeButton);
        Button mul = findViewById(R.id.multiplyButton);
        Button zero = findViewById(R.id.zeroButton);
        Button one = findViewById(R.id.oneButton);
        Button two = findViewById(R.id.twoButton);
        Button div = findViewById(R.id.divideButton);

        clear.setOnClickListener(v->{
            input.setText("");
        });
        nine.setOnClickListener(v->{
            input.append("9");
        });
        six.setOnClickListener(v->{
            input.append("6");
        });
        seven.setOnClickListener(v->{
            input.append("7");
        });
        eight.setOnClickListener(v->{
            input.append("8");
        });
        five.setOnClickListener(v->{
            input.append("5");
        });
        four.setOnClickListener(v->{
            input.append("4");
        });
        three.setOnClickListener(v->{
            input.append("3");
        });
        zero.setOnClickListener(v->{
            input.append("0");
        });
        one.setOnClickListener(v->{
            input.append("1");
        });
        two.setOnClickListener(v->{
            input.append("2");
        });
        add.setOnClickListener(v -> {
            num1 = Integer.parseInt(input.getText().toString());
            c = '+';
        });

        sub.setOnClickListener(v -> {
            num1 = Integer.parseInt(input.getText().toString());
            c = '-';
        });

        mul.setOnClickListener(v -> {
            num1 = Integer.parseInt(input.getText().toString());
            c = '*';
        });

        div.setOnClickListener(v -> {
            num1 = Integer.parseInt(input.getText().toString());
            c = '/';
        });
        
        equals.setOnClickListener(v -> {

            String value = input.getText().toString();

            if (value.isEmpty()) {
                input.setText("ERROR");
                return;
            }

            switch(c) {
                case '+':
                    input.setText(String.valueOf(num1 + num2));
                    break;

                case '-':
                    input.setText(String.valueOf(num1 - num2));
                    break;

                case '*':
                    input.setText(String.valueOf(num1 * num2));
                    break;

                case '/':
                    if (num2 == 0) {
                        input.setText("Cannot divide by zero");
                    } else {
                        input.setText(String.valueOf(num1 / num2));
                    }
                    break;

                default:
                    input.setText("ERROR");
            }
        });
    }
}