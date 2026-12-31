package com.abhee.os;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.view.Gravity;
import android.widget.LinearLayout;
import android.widget.TextView;

public class MainActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setGravity(Gravity.CENTER);
        layout.setBackgroundColor(Color.rgb(5, 7, 11));

        TextView logo = new TextView(this);
        logo.setText("CS");
        logo.setTextColor(Color.rgb(190, 245, 255));
        logo.setTextSize(42);
        logo.setTypeface(null, Typeface.BOLD);
        logo.setGravity(Gravity.CENTER);

        TextView title = new TextView(this);
        title.setText("ABHEE OS");
        title.setTextColor(Color.WHITE);
        title.setTextSize(27);
        title.setTypeface(null, Typeface.BOLD);
        title.setGravity(Gravity.CENTER);
        title.setPadding(0, 30, 0, 15);

        TextView tagline = new TextView(this);
        tagline.setText("YOUR LIFE. YOUR RULES.\nYOUR PROGRESS.");
        tagline.setTextColor(Color.LTGRAY);
        tagline.setTextSize(13);
        tagline.setGravity(Gravity.CENTER);

        layout.addView(logo);
        layout.addView(title);
        layout.addView(tagline);

        setContentView(layout);
    }
}
