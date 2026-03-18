package com.example.myapplication;

import android.os.Bundle;
import android.widget.TextView;
import android.widget.LinearLayout;
import androidx.appcompat.app.AppCompatActivity;

class SimpleMessage {
    String text;
    SimpleMessage(String text) {
        this.text = text;
    }
}

class Multip {
    int num1;
    int num2;

    Multip(int num1, int num2) {
        this.num1 = num1;
        this.num2 = num2;
    }

    int multiply() {
        return num1 * num2;
    }
}

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        SimpleMessage myMessage = new SimpleMessage("Привет, мир!");

        Multip multiplier = new Multip(8, 7);

        TextView textView = new TextView(this);
        textView.setText(myMessage.text);
        textView.setTextSize(50);

        TextView resultView = new TextView(this);
        resultView.setText("Произведение: " + multiplier.multiply());
        resultView.setTextSize(20);
        resultView.setPadding(0, 20, 0, 0);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(50, 100, 50, 0);

        layout.addView(textView);
        layout.addView(resultView);

        setContentView(layout);
    }
}