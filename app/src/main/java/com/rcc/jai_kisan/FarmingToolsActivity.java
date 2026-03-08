package com.rcc.jai_kisan;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.card.MaterialCardView;

/**
 * FarmingToolsActivity — Hub screen for the Farming Tools feature.
 *
 * Displays a 2-column grid of tool cards:
 * 1. Fertilizer Calculator → FertilizerCalculatorActivity
 * 2. Yield Estimator → YieldEstimatorActivity
 * 3. Irrigation Planner → ComingSoonActivity
 * 4. Cost Calculator → ComingSoonActivity
 *
 * Back arrow calls finish() — no deep back stack maintained.
 */
public class FarmingToolsActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_farming_tools);

        // Toolbar — back arrow navigates up via finish()
        MaterialToolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        toolbar.setNavigationOnClickListener(v -> finish());

        // Wire card click listeners — navigation map as per design.md Section 4
        MaterialCardView cardFertilizer = findViewById(R.id.card_fertilizer);
        MaterialCardView cardYield = findViewById(R.id.card_yield);
        MaterialCardView cardIrrigation = findViewById(R.id.card_irrigation);
        MaterialCardView cardCost = findViewById(R.id.card_cost);

        cardFertilizer.setOnClickListener(v -> startActivity(new Intent(this, FertilizerCalculatorActivity.class)));

        cardYield.setOnClickListener(v -> startActivity(new Intent(this, YieldEstimatorActivity.class)));

        // Both Irrigation and Cost route to ComingSoonActivity (reused)
        cardIrrigation.setOnClickListener(v -> startActivity(new Intent(this, ComingSoonActivity.class)));

        cardCost.setOnClickListener(v -> startActivity(new Intent(this, ComingSoonActivity.class)));
    }
}
