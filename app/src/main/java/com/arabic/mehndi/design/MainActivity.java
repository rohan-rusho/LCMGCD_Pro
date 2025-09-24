package com.arabic.mehndi.design;

import android.os.Bundle;
import android.view.View;
import android.widget.Toast;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;

import androidx.appcompat.app.AppCompatActivity;

import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {

    private EditText inputNumber1, inputNumber2;
    private TextView textResultPlaceholder, textLcmGcdResult;
    private Button btnCheck, btnShare, btnCopy;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        inputNumber1 = findViewById(R.id.inputNumber1);
        inputNumber2 = findViewById(R.id.inputNumber2);
        textResultPlaceholder = findViewById(R.id.textResultPlaceholder);
        textLcmGcdResult = findViewById(R.id.textLcmGcdResult);
        btnCheck = findViewById(R.id.btnCheck);
        btnShare = findViewById(R.id.btnShare);
        btnCopy = findViewById(R.id.btnCopy);

        btnCheck.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculateLcmGcd();
            }
        });

        btnShare.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                shareResult();
            }
        });

        btnCopy.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                copyResult();
            }
        });
    }

    private void calculateLcmGcd() {
        String num1Str = inputNumber1.getText().toString().trim();
        String num2Str = inputNumber2.getText().toString().trim();

        if (num1Str.isEmpty() || num2Str.isEmpty()) {
            Toast.makeText(this, "Please enter both numbers", Toast.LENGTH_SHORT).show();
            return;
        }

        int a = Integer.parseInt(num1Str);
        int b = Integer.parseInt(num2Str);

        if (a <= 0 || b <= 0) {
            Toast.makeText(this, "Enter positive integers only", Toast.LENGTH_SHORT).show();
            return;
        }

        int gcd = findGCD(a, b);
        int lcm = (a * b) / gcd;

        String result = "GCD of " + a + " & " + b + " = " + gcd + "\n"
                + "LCM of " + a + " & " + b + " = " + lcm;
        textLcmGcdResult.setText(result);
        textResultPlaceholder.setVisibility(View.GONE);
        textLcmGcdResult.setVisibility(View.VISIBLE);

        btnShare.setVisibility(View.VISIBLE);
        btnCopy.setVisibility(View.VISIBLE);
    }

    private int findGCD(int a, int b) {
        if (b == 0)
            return a;
        return findGCD(b, a % b);
    }

    private void shareResult() {
        String result = textLcmGcdResult.getText().toString();
        if (!result.isEmpty()) {
            Intent shareIntent = new Intent();
            shareIntent.setAction(Intent.ACTION_SEND);
            shareIntent.putExtra(Intent.EXTRA_TEXT, result);
            shareIntent.setType("text/plain");
            startActivity(Intent.createChooser(shareIntent, "Share via"));
        }
    }

    private void copyResult() {
        String result = textLcmGcdResult.getText().toString();
        if (!result.isEmpty()) {
            ClipboardManager clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
            ClipData clip = ClipData.newPlainText("LCM GCD Result", result);
            clipboard.setPrimaryClip(clip);
            Toast.makeText(this, "Result copied to clipboard", Toast.LENGTH_SHORT).show();
        }
    }
}