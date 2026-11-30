package com.example.androidfourth;

import android.content.Intent;
import android.os.Bundle;

public class MainActivity extends BaseActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        applySystemBarInsets(R.id.root_screen);

        findViewById(R.id.module_photo_picker).setOnClickListener(view ->
                startActivity(new Intent(this, PhotoPickerActivity.class))
        );
        findViewById(R.id.module_intent_toolbox).setOnClickListener(view ->
                startActivity(new Intent(this, IntentToolboxActivity.class))
        );
    }
}
