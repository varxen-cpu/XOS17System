
package com.xos17.system;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.view.Gravity;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends Activity {

    LinearLayout layout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(24, 35, 24, 24);
        layout.setBackgroundColor(Color.rgb(10, 10, 12));

        TextView title = new TextView(this);
        title.setText("XOS 17");
        title.setTextSize(32);
        title.setTextColor(Color.WHITE);
        title.setTypeface(null, Typeface.BOLD);
        layout.addView(title);

        TextView subtitle = new TextView(this);
        subtitle.setText("SYSTEM EXPERIENCE");
        subtitle.setTextSize(12);
        subtitle.setTextColor(Color.LTGRAY);
        layout.addView(subtitle);

        addFeature("Liquid Glass");
        addFeature("Dynamic Island");
        addFeature("Smart Panel");
        addFeature("Floating Window");
        addFeature("Game Mode");
        addFeature("Control Center");
        addFeature("Theme & Wallpaper");

        setContentView(layout);
    }

    private void addFeature(String name) {
        TextView item = new TextView(this);
        item.setText("✦   " + name + "     ›");
        item.setTextSize(17);
        item.setTextColor(Color.WHITE);
        item.setPadding(20, 22, 20, 22);
        item.setBackgroundColor(Color.rgb(35, 35, 40));

        LinearLayout.LayoutParams params =
            new LinearLayout.LayoutParams(
                -1, -2
            );
        params.setMargins(0, 18, 0, 0);

        layout.addView(item, params);

        item.setOnClickListener(v ->
            Toast.makeText(
                this,
                name + " - Coming Soon",
                Toast.LENGTH_SHORT
            ).show()
        );
    }
}
