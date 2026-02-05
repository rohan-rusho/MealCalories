package com.lg.bad.guys.at.high.school.gangsters;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.appcompat.widget.AppCompatButton;

import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import android.content.Intent;
import android.content.ClipboardManager;
import android.content.ClipData;
import android.content.Context;

public class MainActivity extends AppCompatActivity {

    private EditText editTextCalories, editTextMeals;
    private AppCompatButton btnCalculate, btnCopy, btnShare, btnReset;
    private CardView resultCard;
    private TextView textMealCaloriesResult;
    private String resultText = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editTextCalories = findViewById(R.id.editTextCalories);
        editTextMeals = findViewById(R.id.editTextMeals);
        btnCalculate = findViewById(R.id.btnCalculateMealCalories);
        btnCopy = findViewById(R.id.btnCopyMealCalories);
        btnShare = findViewById(R.id.btnShareMealCalories);
        btnReset = findViewById(R.id.btnResetMealCalories);
        resultCard = findViewById(R.id.resultCardMealCalories);
        textMealCaloriesResult = findViewById(R.id.textMealCaloriesResult);

        resultCard.setVisibility(View.VISIBLE);
        textMealCaloriesResult.setText("Calories per meal will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);

        btnCalculate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculateMealCalories();
            }
        });

        btnCopy.setOnClickListener(v -> copyResult());
        btnShare.setOnClickListener(v -> shareResult());
        btnReset.setOnClickListener(v -> resetFields());
    }

    private void calculateMealCalories() {
        String calStr = editTextCalories.getText().toString().trim();
        String mealsStr = editTextMeals.getText().toString().trim();

        if (calStr.isEmpty() || mealsStr.isEmpty()) {
            Toast.makeText(this, "Enter calories and meals.", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            double calories = Double.parseDouble(calStr);
            int meals = Integer.parseInt(mealsStr);

            if (calories <= 0 || meals <= 0) {
                resultText = "Both values must be greater than zero.";
            } else {
                double perMeal = calories / meals;
                resultText = "Calories per Meal: " + String.format("%.2f", perMeal);
            }
            textMealCaloriesResult.setText(resultText);
            btnCopy.setVisibility(View.VISIBLE);
            btnShare.setVisibility(View.VISIBLE);
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Invalid input! Use numbers only.", Toast.LENGTH_SHORT).show();
            textMealCaloriesResult.setText("Calories per meal will appear here.");
            btnCopy.setVisibility(View.GONE);
            btnShare.setVisibility(View.GONE);
        }
    }

    private void copyResult() {
        if (resultText.isEmpty()) return;
        ClipboardManager clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
        ClipData clip = ClipData.newPlainText("MealCalories Result", resultText);
        clipboard.setPrimaryClip(clip);
        Toast.makeText(this, "Copied!", Toast.LENGTH_SHORT).show();
    }

    private void shareResult() {
        if (resultText.isEmpty()) return;
        Intent shareIntent = new Intent(Intent.ACTION_SEND);
        shareIntent.setType("text/plain");
        shareIntent.putExtra(Intent.EXTRA_TEXT, resultText);
        startActivity(Intent.createChooser(shareIntent, "Share Result"));
    }

    private void resetFields() {
        editTextCalories.setText("");
        editTextMeals.setText("");
        resultText = "";
        textMealCaloriesResult.setText("Calories per meal will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);
    }
}