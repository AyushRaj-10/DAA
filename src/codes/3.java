
package com.example.calculator;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    Button b1, b2, b3, b4, b5, b6, b7, b8, b9, b0;
    Button bdot, bcl, bplus, bminus, bmulti, bdiv, beql;

    EditText ET_Result;

    Float v1, v2;

    Boolean add = false;
    Boolean sub = false;
    Boolean multi = false;
    Boolean div = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        b1 = findViewById(R.id.btn_one);
        b2 = findViewById(R.id.btn_two);
        b3 = findViewById(R.id.btn_three);
        b4 = findViewById(R.id.btn_four);
        b5 = findViewById(R.id.btn_five);
        b6 = findViewById(R.id.btn_six);
        b7 = findViewById(R.id.btn_seven);
        b8 = findViewById(R.id.btn_eight);
        b9 = findViewById(R.id.btn_nine);
        b0 = findViewById(R.id.btn_zero);

        bdot = findViewById(R.id.btn_dot);
        bcl = findViewById(R.id.btn_clear);

        bplus = findViewById(R.id.btn_plus);
        bminus = findViewById(R.id.btn_minus);
        bmulti = findViewById(R.id.btn_multi);
        bdiv = findViewById(R.id.btn_divide);
        beql = findViewById(R.id.btn_eql);

        ET_Result = findViewById(R.id.ET_Result);

        // Number buttons
        View.OnClickListener numberListener = new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Button button = (Button) view;
                ET_Result.append(button.getText().toString());
            }
        };

        b0.setOnClickListener(numberListener);
        b1.setOnClickListener(numberListener);
        b2.setOnClickListener(numberListener);
        b3.setOnClickListener(numberListener);
        b4.setOnClickListener(numberListener);
        b5.setOnClickListener(numberListener);
        b6.setOnClickListener(numberListener);
        b7.setOnClickListener(numberListener);
        b8.setOnClickListener(numberListener);
        b9.setOnClickListener(numberListener);

        // Decimal button
        bdot.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                String value = ET_Result.getText().toString();

                if (!value.contains(".")) {
                    if (value.isEmpty()) {
                        ET_Result.setText("0.");
                    } else {
                        ET_Result.append(".");
                    }
                }
            }
        });

        // Clear button
        bcl.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                ET_Result.setText("");

                v1 = null;
                v2 = null;

                add = false;
                sub = false;
                multi = false;
                div = false;
            }
        });

        // Addition
        bplus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                calculateFirstValue();
                add = true;
            }
        });

        // Subtraction
        bminus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                calculateFirstValue();
                sub = true;
            }
        });

        // Multiplication
        bmulti.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                calculateFirstValue();
                multi = true;
            }
        });

        // Division
        bdiv.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                calculateFirstValue();
                div = true;
            }
        });

        // Equal button
        beql.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                if (v1 == null ||
                        ET_Result.getText().toString().isEmpty()) {
                    return;
                }

                v2 = Float.parseFloat(
                        ET_Result.getText().toString()
                );

                float result = 0;

                if (add) {
                    result = v1 + v2;
                } else if (sub) {
                    result = v1 - v2;
                } else if (multi) {
                    result = v1 * v2;
                } else if (div) {

                    if (v2 == 0) {
                        Toast.makeText(MainActivity.this,
                                "Cannot divide by zero",
                                Toast.LENGTH_SHORT).show();
                        return;
                    }

                    result = v1 / v2;
                }

                ET_Result.setText(String.valueOf(result));

                add = false;
                sub = false;
                multi = false;
                div = false;

                v1 = null;
                v2 = null;
            }
        });
    }

    private void calculateFirstValue() {

        String value = ET_Result.getText().toString();

        if (value.isEmpty()) {
            return;
        }

        v1 = Float.parseFloat(value);

        ET_Result.setText("");
    }
}
