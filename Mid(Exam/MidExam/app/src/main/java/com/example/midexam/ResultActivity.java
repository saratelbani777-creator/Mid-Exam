package com.example.midexam;

import android.os.Bundle;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class ResultActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_result);

         ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });


        TextView tvDetails = findViewById(R.id.tv_details);

         String num1 = getIntent().getStringExtra("NUM1");
        String num2 = getIntent().getStringExtra("NUM2");
        String operation = getIntent().getStringExtra("OPERATION");
        String result = getIntent().getStringExtra("RESULT");

         if (num1 == null) num1 = "Not Available";
        if (num2 == null) num2 = "Not Available";
        if (operation == null) operation = "Not Available";
        if (result == null) result = "Not Available";

        // 4. دمج النصوص لعرضها
        String displayText = "Number 1: " + num1 + "\n" +
                "Number 2: " + num2 + "\n" +
                "Operation: " + operation + "\n" +
                "Result: " + result;

         tvDetails.setText(displayText);
    }
}