package com.example.belajar.Widget;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

import com.example.belajar.R;

public class WidgetActivity extends AppCompatActivity{
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.widget);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("Baba");
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

    }

}
