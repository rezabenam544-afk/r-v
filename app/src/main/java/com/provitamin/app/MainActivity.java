package com.provitamin.app;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.view.Gravity;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.ScrollView;

public class MainActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        ScrollView scroll = new ScrollView(this);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(32, 32, 32, 32);
        layout.setBackgroundColor(Color.WHITE);

        TextView title = new TextView(this);
        title.setText("ProVitamin");
        title.setTextSize(30);
        title.setTextColor(Color.rgb(30, 120, 80));
        title.setGravity(Gravity.CENTER);
        layout.addView(title);

        addText(layout, "Learn about Vitamins", 22);
        addText(layout, "Vitamin A - Supports vision and immune health.", 18);
        addText(layout, "Vitamin B - Helps the body produce energy.", 18);
        addText(layout, "Vitamin C - Supports normal immune function.", 18);
        addText(layout, "Vitamin D - Helps maintain healthy bones.", 18);
        addText(layout, "Vitamin E - Helps protect cells from oxidative stress.", 18);
        addText(layout, "Vitamin K - Helps with normal blood clotting.", 18);

        scroll.addView(layout);
        setContentView(scroll);
    }

    private void addText(LinearLayout layout, String text, int size) {
        TextView item = new TextView(this);
        item.setText(text);
        item.setTextSize(size);
        item.setTextColor(Color.DKGRAY);
        item.setPadding(8, 24, 8, 24);
        layout.addView(item);
    }
}
