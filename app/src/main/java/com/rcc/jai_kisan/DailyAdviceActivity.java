package com.rcc.jai_kisan;

import android.animation.ObjectAnimator;
import android.os.Bundle;
import android.os.Handler;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.appbar.MaterialToolbar;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Locale;

import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.MediaType;
import okhttp3.Response;

public class DailyAdviceActivity extends AppCompatActivity {

    // ✅ Updated IDs (matching XML)
    private TextView tvIrrigationEnglish, tvPestEnglish, tvSeasonEnglish;

    private final Handler handler = new Handler();
    private final ArrayList<String> irrigationTips = new ArrayList<>();
    private final ArrayList<String> pestTips = new ArrayList<>();
    private final ArrayList<String> seasonalTips = new ArrayList<>();

    private int currentIndex = 0;

    private static final long ROTATION_DELAY = 45000; // 45 seconds

    private static final String PREF_NAME = "advice_cache";
    private static final String PREF_DATE = "advice_date";
    private static final String PREF_DATA = "advice_data";

    private static final String GEMINI_API_KEY = BuildConfig.GEMINI_API_KEY;

    private static final String GEMINI_URL = "https://generativelanguage.googleapis.com/v1beta/models/gemini-2.5-flash:generateContent?key="
            + GEMINI_API_KEY;

    private final OkHttpClient client = new OkHttpClient();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_daily_advice);

        MaterialToolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        getSupportActionBar().setDisplayShowHomeEnabled(true);
        toolbar.setNavigationOnClickListener(v -> finish());

        // ✅ Updated findViewById IDs
        tvIrrigationEnglish = findViewById(R.id.tvIrrigationEnglish);
        tvPestEnglish = findViewById(R.id.tvPestEnglish);
        tvSeasonEnglish = findViewById(R.id.tvSeasonEnglish);

        loadAdvice();
    }

    // ===============================
    // MAIN LOGIC
    // ===============================

    private void loadAdvice() {
        String today = new SimpleDateFormat("yyyyMMdd", Locale.getDefault()).format(new Date());

        String savedDate = getSharedPreferences(PREF_NAME, MODE_PRIVATE)
                .getString(PREF_DATE, "");

        if (today.equals(savedDate)) {
            loadFromCache();
        } else {
            fetchFromGemini();
        }
    }

    // ===============================
    // GEMINI CALL
    // ===============================

    private void fetchFromGemini() {

        try {

            JSONObject json = new JSONObject();
            JSONArray contents = new JSONArray();
            JSONObject item = new JSONObject();
            JSONArray parts = new JSONArray();

            JSONObject textPart = new JSONObject();
            textPart.put("text",
                    "Generate exactly 9 short farming tips.\n" +
                            "First 3 irrigation, next 3 pest control, last 3 seasonal.\n" +
                            "Each under 12 words.\n" +
                            "No numbering.\n" +
                            "No headings.\n" +
                            "No symbols.\n" +
                            "Only plain sentences.");

            parts.put(textPart);
            item.put("parts", parts);
            contents.put(item);
            json.put("contents", contents);

            String payload = json.toString();
            android.util.Log.d("GEMINI_API", "URL: " + GEMINI_URL);
            android.util.Log.d("GEMINI_API", "Payload: " + payload);

            RequestBody body = RequestBody.create(
                    payload,
                    MediaType.parse("application/json"));

            Request request = new Request.Builder()
                    .url(GEMINI_URL)
                    .post(body)
                    .build();

            client.newCall(request).enqueue(new Callback() {
                @Override
                public void onFailure(Call call, IOException e) {
                    e.printStackTrace();
                }

                @Override
                public void onResponse(Call call, Response response) throws IOException {
                    if (!response.isSuccessful()) {
                        String errorBody = response.body() != null ? response.body().string() : "";
                        android.util.Log.e("GEMINI_API", "Error Code: " + response.code() + ", Body: " + errorBody);
                        return;
                    }
                    if (response.body() == null)
                        return;
                    String res = response.body().string();

                    try {
                        JSONObject jsonResponse = new JSONObject(res);
                        JSONArray candidates = jsonResponse.getJSONArray("candidates");
                        JSONObject content = candidates.getJSONObject(0)
                                .getJSONObject("content");

                        JSONArray parts = content.getJSONArray("parts");
                        String text = parts.getJSONObject(0).getString("text");

                        parseAdvice(text);
                        saveToCache(text);

                        runOnUiThread(() -> {
                            displayCurrentAdvice();
                            startRotation();
                        });

                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            });

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ===============================
    // PARSE RESPONSE
    // ===============================

    private void parseAdvice(String text) {
        irrigationTips.clear();
        pestTips.clear();
        seasonalTips.clear();

        String[] lines = text.split("\n");

        int count = 0;
        for (String line : lines) {
            line = line.trim();
            if (line.isEmpty())
                continue;

            // ✅ REMOVE markdown stars, numbering, extra symbols
            line = line.replace("*", "")
                    .replace("-", "")
                    .replaceAll("^\\d+\\.\\s*", "")
                    .trim();

            if (count < 3)
                irrigationTips.add(line);
            else if (count < 6)
                pestTips.add(line);
            else
                seasonalTips.add(line);

            count++;
        }
    }

    // ===============================
    // CACHE SYSTEM
    // ===============================

    private void saveToCache(String text) {
        String today = new SimpleDateFormat("yyyyMMdd", Locale.getDefault()).format(new Date());

        getSharedPreferences(PREF_NAME, MODE_PRIVATE)
                .edit()
                .putString(PREF_DATE, today)
                .putString(PREF_DATA, text)
                .apply();
    }

    private void loadFromCache() {
        String text = getSharedPreferences(PREF_NAME, MODE_PRIVATE)
                .getString(PREF_DATA, "");

        if (!text.isEmpty()) {
            parseAdvice(text);
            displayCurrentAdvice();
            startRotation();
        }
    }

    // ===============================
    // DISPLAY + ROTATION
    // ===============================

    private void displayCurrentAdvice() {

        if (irrigationTips.isEmpty())
            return;

        fadeText(tvIrrigationEnglish, irrigationTips.get(currentIndex % irrigationTips.size()));
        fadeText(tvPestEnglish, pestTips.get(currentIndex % pestTips.size()));
        fadeText(tvSeasonEnglish, seasonalTips.get(currentIndex % seasonalTips.size()));
    }

    private void startRotation() {
        handler.postDelayed(new Runnable() {
            @Override
            public void run() {
                currentIndex++;
                displayCurrentAdvice();
                handler.postDelayed(this, ROTATION_DELAY);
            }
        }, ROTATION_DELAY);
    }

    // ===============================
    // FADE ANIMATION
    // ===============================

    private void fadeText(TextView textView, String newText) {

        ObjectAnimator fadeOut = ObjectAnimator.ofFloat(textView, "alpha", 1f, 0f);
        fadeOut.setDuration(400);
        fadeOut.start();

        fadeOut.addListener(new android.animation.AnimatorListenerAdapter() {
            @Override
            public void onAnimationEnd(android.animation.Animator animation) {
                textView.setText(newText);

                ObjectAnimator fadeIn = ObjectAnimator.ofFloat(textView, "alpha", 0f, 1f);
                fadeIn.setDuration(400);
                fadeIn.setInterpolator(new AccelerateDecelerateInterpolator());
                fadeIn.start();
            }
        });
    }
}
