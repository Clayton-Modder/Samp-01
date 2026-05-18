package com.example.samp01;

import android.os.Bundle;
import android.os.Handler;
import androidx.appcompat.app.AppCompatActivity;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.TimeZone;

public class TimeZoneClockActivity extends AppCompatActivity {

    private Handler handler = new Handler();
    private Runnable updateClockRunnable;
    private LinearLayout timeZoneContainer;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_timezone_clock);

        timeZoneContainer = findViewById(R.id.timezone_container);

        // Define diferentes fusos horários
        String[] timeZones = {
            "America/New_York",      // EDT
            "Europe/London",         // BST
            "Europe/Paris",          // CEST
            "Asia/Tokyo",            // JST
            "Australia/Sydney",      // AEDT
            "America/Los_Angeles",   // PDT
            "Asia/Singapore",        // SGT
            "America/Sao_Paulo"      // BRT
        };

        // Cria views para cada fuso horário
        for (String timeZone : timeZones) {
            createTimeZoneView(timeZone);
        }

        startClockUpdate();
    }

    private void createTimeZoneView(String timeZoneId) {
        LinearLayout containerLayout = new LinearLayout(this);
        containerLayout.setOrientation(LinearLayout.HORIZONTAL);
        containerLayout.setPadding(16, 16, 16, 16);
        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT,
            LinearLayout.LayoutParams.WRAP_CONTENT
        );
        params.setMargins(0, 8, 0, 8);
        containerLayout.setLayoutParams(params);
        containerLayout.setBackgroundColor(0xFF1E1E2E);

        // TextView para o nome do fuso horário
        TextView tzNameView = new TextView(this);
        tzNameView.setText(getTimeZoneName(timeZoneId));
        tzNameView.setTextSize(16);
        tzNameView.setTextColor(0xFF00FF00);
        tzNameView.setLayoutParams(new LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, 0.4f));

        // TextView para a hora
        TextView clockView = new TextView(this);
        clockView.setTag(timeZoneId);
        clockView.setTextSize(18);
        clockView.setTextColor(0xFFFFFFFF);
        clockView.setLayoutParams(new LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, 0.6f));

        containerLayout.addView(tzNameView);
        containerLayout.addView(clockView);

        timeZoneContainer.addView(containerLayout);
    }

    private String getTimeZoneName(String timeZoneId) {
        TimeZone tz = TimeZone.getTimeZone(timeZoneId);
        return tz.getDisplayName(false, TimeZone.SHORT);
    }

    private void startClockUpdate() {
        updateClockRunnable = new Runnable() {
            @Override
            public void run() {
                updateAllClocks();
                handler.postDelayed(this, 1000); // Atualiza a cada 1 segundo
            }
        };
        handler.post(updateClockRunnable);
    }

    private void updateAllClocks() {
        SimpleDateFormat sdf = new SimpleDateFormat("HH:mm:ss");
        Date now = new Date();

        for (int i = 0; i < timeZoneContainer.getChildCount(); i++) {
            LinearLayout container = (LinearLayout) timeZoneContainer.getChildAt(i);
            TextView clockView = (TextView) container.getChildAt(1);

            String timeZoneId = (String) clockView.getTag();
            sdf.setTimeZone(TimeZone.getTimeZone(timeZoneId));
            clockView.setText(sdf.format(now));
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (handler != null && updateClockRunnable != null) {
            handler.removeCallbacks(updateClockRunnable);
        }
    }
}
