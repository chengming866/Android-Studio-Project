package com.example.androidfourth;

import android.content.ActivityNotFoundException;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.PickVisualMediaRequest;
import androidx.activity.result.contract.ActivityResultContracts;

public class PhotoPickerActivity extends BaseActivity {

    private static final String STATE_SELECTED_URI = "selected_uri";

    private ImageView imagePreview;
    private TextView emptyState;
    private Button chooseButton;
    private Uri selectedUri;

    private final ActivityResultLauncher<PickVisualMediaRequest> pickImage =
            registerForActivityResult(
                    new ActivityResultContracts.PickVisualMedia(),
                    uri -> {
                        if (uri != null) {
                            showSelectedImage(uri);
                        }
                    }
            );

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_photo_picker);
        applySystemBarInsets(R.id.root_screen);

        imagePreview = findViewById(R.id.image_preview);
        emptyState = findViewById(R.id.empty_state);
        chooseButton = findViewById(R.id.choose_image);

        if (savedInstanceState != null) {
            String uri = savedInstanceState.getString(STATE_SELECTED_URI);
            if (uri != null) {
                showSelectedImage(Uri.parse(uri));
            }
        }

        chooseButton.setOnClickListener(view -> openPhotoPicker());
    }

    private void openPhotoPicker() {
        PickVisualMediaRequest request = new PickVisualMediaRequest.Builder()
                .setMediaType(ActivityResultContracts.PickVisualMedia.ImageOnly.INSTANCE)
                .build();

        try {
            pickImage.launch(request);
        } catch (ActivityNotFoundException exception) {
            Toast.makeText(this, R.string.photo_picker_unavailable, Toast.LENGTH_SHORT).show();
        }
    }

    private void showSelectedImage(Uri uri) {
        try {
            selectedUri = uri;
            imagePreview.setImageURI(uri);
            imagePreview.setVisibility(View.VISIBLE);
            emptyState.setVisibility(View.GONE);
            chooseButton.setText(R.string.choose_again);
        } catch (SecurityException | IllegalArgumentException exception) {
            Toast.makeText(this, R.string.image_open_failed, Toast.LENGTH_SHORT).show();
        }
    }

    @Override
    protected void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        if (selectedUri != null) {
            outState.putString(STATE_SELECTED_URI, selectedUri.toString());
        }
    }
}
