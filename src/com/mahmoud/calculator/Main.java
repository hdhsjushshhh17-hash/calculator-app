package com.mahmoud.calculator;

import android.app.Activity;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

public class Main extends Activity {

    private TextView display;
    private StringBuilder current = new StringBuilder();
    private Double operand1 = null;
    private String pendingOp = null;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(32, 32, 32, 32);

        display = new TextView(this);
        display.setText("0");
        display.setTextSize(40f);
        display.setGravity(Gravity.END | Gravity.CENTER_VERTICAL);
        display.setLayoutParams(new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
        ));
        root.addView(display);

        String[][] buttons = {
                {"مسح", "÷", "×", "−"},
                {"7", "8", "9", "÷"},
                {"4", "5", "6", "×"},
                {"1", "2", "3", "−"},
                {"0", ".", "=", "+"}
        };

        for (int r = 0; r < buttons.length; r++) {
            LinearLayout row = new LinearLayout(this);
            row.setOrientation(LinearLayout.HORIZONTAL);
            row.setLayoutParams(new LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT,
                    0,
                    1f
            ));

            for (int c = 0; c < buttons[r].length; c++) {
                final String label = buttons[r][c];
                Button btn = new Button(this);
                btn.setText(label);
                btn.setTextSize(22f);
                btn.setLayoutParams(new LinearLayout.LayoutParams(
                        0,
                        LinearLayout.LayoutParams.MATCH_PARENT,
                        1f
                ));
                btn.setPadding(8, 8, 8, 8);

                btn.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        onButton(label);
                    }
                });
                row.addView(btn);
            }
            root.addView(row);
        }

        setContentView(root);
    }

    private void onButton(String label) {
        switch (label) {
            case "مسح":
                current.setLength(0);
                operand1 = null;
                pendingOp = null;
                display.setText("0");
                break;
            case "=":
                calculateResult();
                break;
            case "+":
            case "−":
            case "×":
            case "÷":
                setOperator(label);
                break;
            default:
                if (label.equals(".") && current.toString().contains(".")) {
                    return;
                }
                current.append(label);
                display.setText(current.toString());
                break;
        }
    }

    private void setOperator(String op) {
        if (current.length() > 0) {
            if (operand1 != null && pendingOp != null) {
                calculateResult();
            }
            operand1 = Double.parseDouble(current.toString());
            pendingOp = op;
            current.setLength(0);
            display.setText("0");
        } else if (operand1 != null) {
            pendingOp = op;
        }
    }

    private void calculateResult() {
        if (operand1 == null || pendingOp == null || current.length() == 0) {
            return;
        }
        double op2 = Double.parseDouble(current.toString());
        double result;
        switch (pendingOp) {
            case "+": result = operand1 + op2; break;
            case "−": result = operand1 - op2; break;
            case "×": result = operand1 * op2; break;
            case "÷": result = (op2 == 0) ? 0 : operand1 / op2; break;
            default: return;
        }
        display.setText(formatResult(result));
        operand1 = result;
        pendingOp = null;
        current.setLength(0);
        current.append(formatResult(result));
    }

    private String formatResult(double val) {
        if (val == Math.floor(val) && !Double.isInfinite(val)) {
            return String.valueOf((long) val);
        }
        return String.valueOf(val);
    }
}