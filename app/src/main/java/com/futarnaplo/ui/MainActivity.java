package com.futarnaplo.ui;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;

import com.futarnaplo.R;
import com.google.android.material.bottomnavigation.BottomNavigationView;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        navigacioKezeles();
        if (savedInstanceState == null) {
            getSupportFragmentManager().beginTransaction()
                    .replace(R.id.fragment_container, new MuszakFragment())
                    .commit();
        }
    }

    private void navigacioKezeles() {
        BottomNavigationView bottomNav = findViewById(R.id.bottom_navigation);
        bottomNav.setOnItemSelectedListener(item -> {
            Fragment cel = new MuszakFragment();
            // TODO: menupontok alapjan KiadasFragment / StatisztikaFragment betoltese
            getSupportFragmentManager()
                    .beginTransaction()
                    .replace(R.id.fragment_container, cel)
                    .commit();
            return true;
        });
    }

}
