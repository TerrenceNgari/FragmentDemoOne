package com.example.fragmentdemoone;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {
    FrameLayout frameLayout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        frameLayout = findViewById(R.id.framelayout1);
        // Instantiate the Fragment

       Fragment_One myFragment = new Fragment_One();
        // Obtain an instance of FragmentManager using getSupportFragmentManager()

        FragmentManager fm = getSupportFragmentManager();
        // Begin the transaction
        FragmentTransaction fragmentTransaction = fm.beginTransaction();
        // Add the Fragment to the layout
        fragmentTransaction.add(R.id.framelayout1,myFragment );
        //Manage fragments when back button is pressed
       //fragmentTransaction.addToBackStack("backStack");
        // Commit the transaction
        fragmentTransaction.commit();
    }
}
