package com.example.myapplication;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle `savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        LinearLayout linearLayout = findViewById(R.id.linear);

        for (int i = 0; i < 20; i++) {
            Button btn = new Button(this);
            btn.setText("Przycisk " + (i + 1));
            linearLayout.addView(btn);
            String btnText = "Kliknięto "+i;

            btn.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Toast.makeText(MainActivity.this,btnText,Toast.LENGTH_LONG).show();
                }
            });
        }
    }
}