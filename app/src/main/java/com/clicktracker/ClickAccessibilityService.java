package com.clicktracker;

import android.accessibilityservice.AccessibilityService;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.WindowManager;
import android.view.Gravity;
import android.view.View;
import android.widget.TextView;
import android.graphics.PixelFormat;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.content.Context;

public class ClickAccessibilityService extends AccessibilityService {

    private int count = 0;
    private TextView counter;
    private WindowManager windowManager;
    private boolean paused = false;

    @Override
    public void onServiceConnected() {
        super.onServiceConnected();
        windowManager = (WindowManager)
            getSystemService(Context.WINDOW_SERVICE);
        showCounter();
    }

    private void showCounter() {
        if (!android.provider.Settings.canDrawOverlays(this)) return;

        counter = new TextView(this);
        counter.setText("CLICK TRACKER\n0 / 49");
        counter.setTextColor(Color.WHITE);
        counter.setTextSize(16);
        counter.setTypeface(null, Typeface.BOLD);
        counter.setPadding(25, 18, 25, 18);

        GradientDrawable bg = new GradientDrawable();
        bg.setColor(Color.rgb(25, 110, 220));
        bg.setCornerRadius(25);
        counter.setBackground(bg);

        WindowManager.LayoutParams params =
            new WindowManager.LayoutParams(
                WindowManager.LayoutParams.WRAP_CONTENT,
                WindowManager.LayoutParams.WRAP_CONTENT,
                WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY,
                WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE,
                PixelFormat.TRANSLUCENT
            );

        params.gravity = Gravity.TOP | Gravity.RIGHT;
        params.x = 20;
        params.y = 150;

        try {
            windowManager.addView(counter, params);
        } catch (Exception e) {
            counter = null;
        }
    }

    @Override
    public void onAccessibilityEvent(AccessibilityEvent event) {
        if (paused || count >= 49) return;

        if (event.getEventType() !=
            AccessibilityEvent.TYPE_VIEW_CLICKED) return;

        if (event.getPackageName() == null ||
            !event.getPackageName().toString()
            .equals("com.android.chrome")) return;

        AccessibilityNodeInfo node = event.getSource();
        if (node == null) return;

        String text = "";
        if (node.getText() != null)
            text += node.getText().toString();

        if (node.getContentDescription() != null)
            text += node.getContentDescription().toString();

        if (text.toLowerCase().contains(
            "vérifier mon abonnement")) {

            count++;
            if (counter != null)
                counter.setText("CLICK TRACKER\n" + count + " / 49");

            if (count == 49) {
                paused = true;
            }
        }

        node.recycle();
    }

    @Override
    public void onInterrupt() {
    }

    @Override
    public void onDestroy() {
        if (counter != null && windowManager != null) {
            windowManager.removeView(counter);
        }
        super.onDestroy();
    }
}
