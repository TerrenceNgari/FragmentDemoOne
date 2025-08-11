package com.example.fragmentdemoone;

import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.Toast;


public class Fragment_One extends Fragment {
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View view = inflater.inflate(R.layout.fragment__one, container, false);

        // Find the button with ID "button1" in the inflated layout
      // Button clickMe = view.findViewById(R.id.button1);
        Button clickMe=view.findViewById(R.id.button1);
        // Set an OnClickListener to handle button clicks
        clickMe.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                // Display a toast message when the button is clicked
                Toast.makeText(view.getContext(), "Fragment Button clicked", Toast.LENGTH_SHORT).show();
            }
        });

        // Return the view to display the fragment's layout with the button
        return view;
    }
}
