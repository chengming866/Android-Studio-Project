package com.example.androidfourth;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Toast;

public class IntentToolboxActivity extends BaseActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_intent_toolbox);
        applySystemBarInsets(R.id.root_screen);

        findViewById(R.id.action_web).setOnClickListener(view -> openWebPage());
        findViewById(R.id.action_dial).setOnClickListener(view -> openDialer());
        findViewById(R.id.action_sms).setOnClickListener(view -> editSms());
        findViewById(R.id.action_map).setOnClickListener(view -> openMap());
        findViewById(R.id.action_email).setOnClickListener(view -> editEmail());
        findViewById(R.id.action_share).setOnClickListener(view -> shareText());
        findViewById(R.id.action_settings).setOnClickListener(view -> openSettings());
    }

    private void openWebPage() {
        launchIntent(new Intent(
                Intent.ACTION_VIEW,
                Uri.parse(getString(R.string.demo_web_uri))
        ));
    }

    private void openDialer() {
        launchIntent(new Intent(
                Intent.ACTION_DIAL,
                Uri.parse(getString(R.string.demo_phone_uri))
        ));
    }

    private void editSms() {
        Intent intent = new Intent(
                Intent.ACTION_SENDTO,
                Uri.parse(getString(R.string.demo_sms_uri))
        );
        intent.putExtra("sms_body", getString(R.string.demo_sms_body));
        launchIntent(intent);
    }

    private void openMap() {
        launchIntent(new Intent(
                Intent.ACTION_VIEW,
                Uri.parse(getString(R.string.demo_map_uri))
        ));
    }

    private void editEmail() {
        Intent intent = new Intent(
                Intent.ACTION_SENDTO,
                Uri.parse(getString(R.string.demo_email_uri))
        );
        intent.putExtra(Intent.EXTRA_SUBJECT, getString(R.string.demo_email_subject));
        intent.putExtra(Intent.EXTRA_TEXT, getString(R.string.demo_email_body));
        launchIntent(intent);
    }

    private void shareText() {
        Intent shareIntent = new Intent(Intent.ACTION_SEND);
        shareIntent.setType("text/plain");
        shareIntent.putExtra(Intent.EXTRA_TEXT, getString(R.string.demo_share_text));
        launchIntent(Intent.createChooser(
                shareIntent,
                getString(R.string.share_chooser_title)
        ));
    }

    private void openSettings() {
        launchIntent(new Intent(android.provider.Settings.ACTION_SETTINGS));
    }

    private void launchIntent(Intent intent) {
        try {
            startActivity(intent);
        } catch (ActivityNotFoundException | SecurityException exception) {
            Toast.makeText(this, R.string.no_handler_message, Toast.LENGTH_SHORT).show();
        }
    }
}
