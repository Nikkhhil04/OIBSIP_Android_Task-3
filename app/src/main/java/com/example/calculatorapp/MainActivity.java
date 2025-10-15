package com.example.calculatorapp;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private TextView inputTextView;
    private StringBuilder currentInput = new StringBuilder();
    private String lastOperator = "";
    private double operand1 = Double.NaN;
    private boolean isNewInput = true;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        inputTextView = findViewById(R.id.textView_input);
    }

    public void onDigitClick(View view) {
        String value = ((TextView) view).getText().toString();
        if (isNewInput) {
            currentInput.setLength(0);
            isNewInput = false;
        }
        currentInput.append(value);
        inputTextView.setText(currentInput.toString());
    }

    public void onOperatorClick(View view) {
        String operator = ((TextView) view).getText().toString();
        if (!Double.isNaN(operand1)) {
            compute();
        } else {
            operand1 = Double.parseDouble(currentInput.toString());
        }
        lastOperator = operator;
        isNewInput = true;
    }

    public void onEqualClick(View view) {
        compute();
        inputTextView.setText(String.valueOf(operand1));
        operand1 = Double.NaN;
        lastOperator = "";
        isNewInput = true;
    }

    private void compute() {
        if (lastOperator.isEmpty() || currentInput.length() == 0) return;

        double operand2 = Double.parseDouble(currentInput.toString());

        switch (lastOperator) {
            case "+":
                operand1 += operand2;
                break;
            case "−":
                operand1 -= operand2;
                break;
            case "×":
                operand1 *= operand2;
                break;
            case "÷":
                if (operand2 != 0) {
                    operand1 /= operand2;
                } else {
                    inputTextView.setText("Error");
                    operand1 = Double.NaN;
                    return;
                }
                break;
            case "%":
                operand1 %= operand2;
                break;
        }
        currentInput.setLength(0);
        currentInput.append(operand1);
    }

    public void onClearClick(View view) {
        currentInput.setLength(0);
        inputTextView.setText("0");
        operand1 = Double.NaN;
        lastOperator = "";
        isNewInput = true;
    }

    public void onBackspaceClick(View view) {
        if (currentInput.length() > 0) {
            currentInput.deleteCharAt(currentInput.length() - 1);
            inputTextView.setText(currentInput.length() == 0 ? "0" : currentInput.toString());
        }
    }
}
