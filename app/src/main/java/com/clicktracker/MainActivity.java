package com.clicktracker;

import android.app.Activity;
import android.os.Bundle;
import android.content.Intent;
import android.provider.Settings;
import android.net.Uri;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

public class MainActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(30, 40, 30, 30);

        TextView title = new TextView(this);
        title.setText("CLICK TRACKER");
        title.setTextSize(28);
        title.setPadding(0, 20, 0, 40);
        layout.addView(title);

        Button overlay = new Button(this);
        overlay.setText("ACTIVER LE BOUTON FLOTTANT");
        overlay.setOnClickListener(v -> {
            Intent intent = new Intent(
                Settings.ACTION_MANAGE_OVERLAY_PERMISSION,
                Uri.parse("package:" + getPackageName())
            );
            startActivity(intent);
        });
        layout.addView(overlay);

        Button accessibility = new Button(this);
        accessibility.setText("ACTIVER L'ACCESSIBILITÉ");
        accessibility.setOnClickListener(v ->
            startActivity(new Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS))
        );
        layout.addView(accessibility);

        setContentView(layout);
    }
}
