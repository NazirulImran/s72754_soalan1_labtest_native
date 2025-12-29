package com.example.s72754_soalan1;

import android.os.Bundle;
import android.provider.MediaStore;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    //declaration of variables
    private EditText etBill;
    private RadioGroup tip;
    private RadioButton tp5;
    private RadioButton tp10;
    private RadioButton tp15;
    private Button btnCalculate;
    private double totalTip;
    private double totalBill;
    private TextView tvTip;
    private TextView tvTotal;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        //find and set the variables based on user input
        etBill = findViewById(R.id.etBill);
        tip = findViewById(R.id.tip);
        tp5 = findViewById(R.id.tp5);
        tp10 = findViewById(R.id.tp10);
        tp15 = findViewById(R.id.tp15);
        btnCalculate = findViewById(R.id.btnCalculate);

        //button submit listener
        btnCalculate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                handleCalculate();
            }
            //handle calculate method (run once calculate button pressed)
            private void handleCalculate() {
                //read Input Amount
                Double amount = Double.parseDouble(etBill.getText().toString());

                //if empty, popup message
                if (amount == null) { //amount null or empty
                    isEmpty();
                    return;
                } else if (amount <= 0) { // if amount less than 0
                    etBill.setError("Please Enter Valid Amount (More Than 0)");
                    etBill.requestFocus();
                    return;
                }

                //read radio group
                Double tipPercent = 0.0;
                int selectedId = tip.getCheckedRadioButtonId();
                if (selectedId == R.id.tp5) {
                    tipPercent = 0.05; // 5 / 100
                } else if (selectedId == R.id.tp10) {
                    tipPercent = 0.1; // 10 / 100
                } else if (selectedId == R.id.tp15) {
                    tipPercent = 0.15; //15 / 100
                } else
                    isEmpty(); //if no radio button selected


                //calculate tip
                totalTip = amount * tipPercent; //calculate amount of tip
                totalBill = amount + totalTip; //calculate amount of bill

                //display result
                displayResult();
            }

            //toast message to display output
            private void displayResult() {
                Toast.makeText(MainActivity.this, "Tip Amount: RM " + totalTip + "\nTotal Bill: RM " + totalBill, Toast.LENGTH_LONG).show();
            }

            //if no value input in the amount field
            private void isEmpty(){
                    etBill.setError("Please Enter Amount or Select Tip Percentage");
                    etBill.requestFocus();
            }

        }
        );
    }
}

