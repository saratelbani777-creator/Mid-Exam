package com.example.midexam;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.midexam.databinding.ActivityMainBinding;

public class MainActivity extends AppCompatActivity {

    public static ActivityMainBinding mainBinding;

     private String currentResult = "";
    private int currentColor = Color.BLACK;
    private String lastNum1 = "";
    private String lastNum2 = "";
    private String lastOperation = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        mainBinding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(mainBinding.getRoot());

         ViewCompat.setOnApplyWindowInsetsListener(mainBinding.getRoot(), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

         if (savedInstanceState != null) {
            currentResult = savedInstanceState.getString("RESULT_TEXT", "");
            currentColor = savedInstanceState.getInt("RESULT_COLOR", Color.BLACK);
            lastNum1 = savedInstanceState.getString("NUM1", "");
            lastNum2 = savedInstanceState.getString("NUM2", "");
            lastOperation = savedInstanceState.getString("OPERATION", "");

            if (!currentResult.isEmpty()) {
                mainBinding.tvResult.setText(currentResult);
                mainBinding.tvResult.setTextColor(currentColor);
            }
        }

         mainBinding.btnADD.setOnClickListener(v -> calculate("ADD", Color.parseColor("#FF0000")));
        mainBinding.btnSUB.setOnClickListener(v -> calculate("SUB", Color.parseColor("#0000FF")));

         mainBinding.tvResult.setOnClickListener(v -> {
            if (!currentResult.isEmpty()) {
                Intent intent = new Intent(MainActivity.this, ResultActivity.class);
                intent.putExtra("NUM1", lastNum1);
                intent.putExtra("NUM2", lastNum2);
                intent.putExtra("OPERATION", lastOperation);
                intent.putExtra("RESULT", currentResult);
                startActivity(intent);
            } else {
                Toast.makeText(MainActivity.this, "الرجاء حساب النتيجة أولاً", Toast.LENGTH_SHORT).show();
            }
        });
    }

     private void calculate(String operation, int color) {
         String num1Str = mainBinding.EnterNum1.getText().toString();
        String num2Str = mainBinding.EnterNum2.getText().toString();

        if (num1Str.isEmpty() || num2Str.isEmpty()) {
            Toast.makeText(this, "الرجاء إدخال الرقمين", Toast.LENGTH_SHORT).show();
            return;
        }

        double num1 = Double.parseDouble(num1Str);
        double num2 = Double.parseDouble(num2Str);
        double result = 0.0;

        switch (operation) {
            case "ADD":
                result = num1 + num2;
                break;
            case "SUB":
                result = num1 - num2;
                break;
            case "MUL":
                result = num1 * num2;
                break;
            case "DIV":
                if (num2 == 0.0) {
                    Toast.makeText(this, "لا يمكن القسمة على صفر", Toast.LENGTH_SHORT).show();
                    return;
                }
                result = num1 / num2;
                break;
        }

         lastNum1 = num1Str;
        lastNum2 = num2Str;
        lastOperation = operation;
        currentResult = String.valueOf(result);
        currentColor = color;

         mainBinding.tvResult.setText(currentResult);
        mainBinding.tvResult.setTextColor(color);
    }

     @Override
    protected void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("RESULT_TEXT", currentResult);
        outState.putInt("RESULT_COLOR", currentColor);
        outState.putString("NUM1", lastNum1);
        outState.putString("NUM2", lastNum2);
        outState.putString("OPERATION", lastOperation);
    }
}