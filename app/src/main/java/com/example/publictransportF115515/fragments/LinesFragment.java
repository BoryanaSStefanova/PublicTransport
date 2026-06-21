package com.example.publictransportF115515.fragments;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;

import androidx.fragment.app.Fragment;

import com.example.publictransportF115515.activities.LineDetailsActivity;
import com.example.publictransportF115515.R;

public class LinesFragment extends Fragment {
    private Button bus94Button;
    private Button bus280Button;
    private Button tram10Button;

    public LinesFragment() {
    }

    @Override
    public View onCreateView(
            LayoutInflater inflater,
            ViewGroup container,
            Bundle savedInstanceState
    ) {
        View view = inflater.inflate(R.layout.fragment_lines, container, false);

        bus94Button = view.findViewById(R.id.bus94Button);
        bus280Button = view.findViewById(R.id.bus280Button);
        tram10Button = view.findViewById(R.id.tram10Button);

        bus94Button.setOnClickListener(v -> openLineDetails("94", "Bus", "Studentski grad"));
        bus280Button.setOnClickListener(v -> openLineDetails("280", "Bus", "Sofia University"));
        tram10Button.setOnClickListener(v -> openLineDetails("10", "Tram", "City Center"));

        return view;
    }

    private void openLineDetails(String lineNumber, String lineType, String destination) {
        Intent intent = new Intent(getActivity(), LineDetailsActivity.class);
        intent.putExtra("lineNumber", lineNumber);
        intent.putExtra("lineType", lineType);
        intent.putExtra("destination", destination);
        startActivity(intent);
    }
}

