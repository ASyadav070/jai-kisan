package com.rcc.jai_kisan;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

public class HomePageActivity extends AppCompatActivity {

    CardView cardWeather;
    CardView cardMandi;
    CardView cardFarmingTools; // ✅ Farming Tools hub
    CardView cardHowToUse;
    CardView cardVoiceAssistant;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home_page);

        // Weather card
        cardWeather = findViewById(R.id.cardWeather);
        cardWeather.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(HomePageActivity.this, WeatherActivity.class));
            }
        });

        // Mandi Prices card
        cardMandi = findViewById(R.id.cardMandi);
        cardMandi.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(HomePageActivity.this, MandiPricesActivity.class));
            }
        });

        // Detect Disease card
        CardView cardDetectDisease = findViewById(R.id.cardDetectDisease);
        cardDetectDisease.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(HomePageActivity.this, DetectDiseaseActivity.class));
            }
        });

        // How to Use card
        cardHowToUse = findViewById(R.id.cardHowToUse);
        cardHowToUse.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(HomePageActivity.this, HowToUseActivity.class));
            }
        });

        // Voice Assistant card
        cardVoiceAssistant = findViewById(R.id.cardVoiceAssistant);
        cardVoiceAssistant.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(HomePageActivity.this, VoiceAssistantActivity.class));
            }
        });

        // ✅ Farming Tools card — launches FarmingToolsActivity hub
        cardFarmingTools = findViewById(R.id.cardFarmingTools);
        cardFarmingTools.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(HomePageActivity.this, FarmingToolsActivity.class));
            }
        });
    }
}