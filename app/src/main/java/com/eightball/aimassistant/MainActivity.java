package com.eightball.aimassistant;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.view.Gravity;
import android.widget.*;
import android.view.ViewGroup;

public class MainActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(25, 35, 25, 25);
        layout.setBackgroundColor(Color.rgb(15, 25, 35));

        TextView title = new TextView(this);
        title.setText("8 BALL AIM ASSISTANT");
        title.setTextColor(Color.GREEN);
        title.setTextSize(25);
        title.setGravity(Gravity.CENTER);

        layout.addView(title);

        TextView powerText = new TextView(this);
        powerText.setText("Shot Power");
        powerText.setTextColor(Color.WHITE);
        layout.addView(powerText);

        SeekBar power = new SeekBar(this);
        power.setMax(100);
        power.setProgress(50);
        layout.addView(power);

        TextView angleText = new TextView(this);
        angleText.setText("Aim Angle");
        angleText.setTextColor(Color.WHITE);
        layout.addView(angleText);

        SeekBar angle = new SeekBar(this);
        angle.setMax(360);
        angle.setProgress(180);
        layout.addView(angle);

        Button guide = new Button(this);
        guide.setText("SHOW AIM SETTINGS");
        layout.addView(guide);

        TextView result = new TextView(this);
        result.setTextColor(Color.GREEN);
        result.setTextSize(18);
        layout.addView(result);

        guide.setOnClickListener(v -> {
            result.setText(
                "Power: " + power.getProgress() +
                "%\nAngle: " + angle.getProgress() + "°"
            );
        });

        setContentView(layout);
    }
}
