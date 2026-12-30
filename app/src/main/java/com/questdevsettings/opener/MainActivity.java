package com.questdevsettings.opener;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Intent;
import android.os.Bundle;
import android.view.Gravity;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

public final class MainActivity extends Activity {
    private TextView status;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setGravity(Gravity.CENTER);
        layout.setPadding(32, 32, 32, 32);

        status = new TextView(this);
        status.setGravity(Gravity.CENTER);
        status.setText("Opening Developer Settings...");
        layout.addView(status);

        Button retry = new Button(this);
        retry.setText("Open Developer Settings");
        retry.setOnClickListener(view -> openDeveloperSettings());
        layout.addView(retry);

        setContentView(layout);
        openDeveloperSettings();
    }

    private void openDeveloperSettings() {
        Intent intent = new Intent();
        intent.setComponent(new ComponentName(
                "com.android.settings",
                "com.android.settings.DevelopmentSettings"));
        try {
            startActivity(intent);
            status.setText("Developer Settings opened.");
            finish();
        } catch (SecurityException | android.content.ActivityNotFoundException exception) {
            status.setText("This Quest software version does not allow this settings screen to be opened directly.");
        }
    }
}