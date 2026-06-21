package com.example.publictransportF115515;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;

import com.example.publictransportF115515.fragments.LinesFragment;
import com.example.publictransportF115515.fragments.VisitedFragment;
import com.example.publictransportF115515.services.TransportUpdateService;

public class MainActivity extends AppCompatActivity {

    private Button showLinesButton;
    private Button showVisitedButton;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        showLinesButton = findViewById(R.id.showLinesButton);
        showVisitedButton = findViewById(R.id.showVisitedButton);

        startService(new Intent(this, TransportUpdateService.class));
        loadFragment(new LinesFragment());

        showLinesButton.setOnClickListener(
                view->loadFragment(new LinesFragment()));

        showVisitedButton.setOnClickListener(view -> loadFragment(new VisitedFragment()));
    }

    private void loadFragment(Fragment selectedFragment) {
        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.fragmentContainer, selectedFragment)
                .commit();
    }
}