package com.rcc.jai_kisan;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.button.MaterialButton;

/**
 * ComingSoonActivity
 *
 * Placeholder screen reused for unimplemented tools:
 * - Irrigation Planner
 * - Cost Calculator
 *
 * Design rules enforced:
 * - Toolbar: #E07854 (terracotta), NOT colorPrimary
 * - "Go Back" button: wrap_content wide, centered — NOT full-width
 * - "Go Back" button color: #4A7C59 (Sage Green)
 * - Both toolbar back arrow and "Go Back" button call finish()
 */
public class ComingSoonActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_coming_soon);

        // Toolbar — back arrow calls finish(), returns to hub
        MaterialToolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        toolbar.setNavigationOnClickListener(v -> finish());

        // "Go Back" pill button — wrap_content, centered, NOT full-width
        MaterialButton btnGoBack = findViewById(R.id.btn_go_back);
        btnGoBack.setOnClickListener(v -> finish());
    }
}
