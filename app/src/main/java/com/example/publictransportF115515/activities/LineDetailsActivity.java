package com.example.publictransportF115515.activities;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.publictransportF115515.R;

public class LineDetailsActivity extends AppCompatActivity {
    private TextView lineNumberTextView;
    private TextView lineTypeTextView;
    private TextView destinationTextView;
    private Button saveVisitedButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_line_details);

        lineNumberTextView = findViewById(R.id.lineNumberTextView);
        lineTypeTextView = findViewById(R.id.lineTypeTextView);
        destinationTextView = findViewById(R.id.destinationTextView);
        saveVisitedButton = findViewById(R.id.saveVisitedButton);

        String lineNumber = getIntent().getStringExtra("lineNumber");
        String lineType = getIntent().getStringExtra("lineType");
        String destination = getIntent().getStringExtra("destination");

        lineNumberTextView.setText("Line " + lineNumber);
        lineTypeTextView.setText("Type: " + lineType);
        destinationTextView.setText("Destination: " + destination);
    }
}
