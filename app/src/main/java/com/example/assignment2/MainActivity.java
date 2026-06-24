package com.example.assignment2;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;


public class MainActivity extends AppCompatActivity {

    TextView display;

    String current = "";
    String operator = "";
    double firstNumber = 0;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);


        display = findViewById(R.id.display);


        // Number buttons
        int[] numberButtons = {
                R.id.btn0,
                R.id.btn1,
                R.id.btn2,
                R.id.btn3,
                R.id.btn4,
                R.id.btn5,
                R.id.btn6,
                R.id.btn7,
                R.id.btn8,
                R.id.btn9,
                R.id.btnDot
        };


        View.OnClickListener numberListener = view -> {

            Button button = (Button) view;

            current += button.getText().toString();

            display.setText(current);
        };


        for (int id : numberButtons) {
            findViewById(id).setOnClickListener(numberListener);
        }



        // Operators

        findViewById(R.id.btnAdd)
                .setOnClickListener(v -> setOperator("+"));


        findViewById(R.id.btnSub)
                .setOnClickListener(v -> setOperator("-"));


        findViewById(R.id.btnMul)
                .setOnClickListener(v -> setOperator("*"));


        findViewById(R.id.btnDiv)
                .setOnClickListener(v -> setOperator("/"));



        // Equal button

        findViewById(R.id.btnEqual)
                .setOnClickListener(v -> calculate());



        // AC button

        findViewById(R.id.btnAC)
                .setOnClickListener(v -> {

                    current = "";
                    operator = "";
                    firstNumber = 0;

                    display.setText("0");

                });

    }



    private void setOperator(String op) {

        if (!current.isEmpty()) {

            firstNumber = Double.parseDouble(current);

            current = "";

            operator = op;
        }
    }



    private void calculate() {


        if (!current.isEmpty()) {


            double secondNumber =
                    Double.parseDouble(current);


            double result = 0;


            switch (operator) {


                case "+":
                    result = firstNumber + secondNumber;
                    break;


                case "-":
                    result = firstNumber - secondNumber;
                    break;


                case "*":
                    result = firstNumber * secondNumber;
                    break;


                case "/":

                    if (secondNumber != 0) {
                        result = firstNumber / secondNumber;
                    }

                    break;

            }


            display.setText(String.valueOf(result));


            current = String.valueOf(result);

            operator = "";

        }

    }

}