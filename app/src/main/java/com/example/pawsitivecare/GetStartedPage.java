package com.example.pawsitivecare;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;

public class GetStartedPage extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_get_started_page);

        setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_PORTRAIT);

        Button gsbtn = findViewById(R.id.gsbtn);
        gsbtn.setOnClickListener(view -> {
            Intent intent = new Intent(GetStartedPage.this, MainActivity.class);
            startActivity(intent);
        });

        Button fb = findViewById(R.id.fb);
        fb.setOnClickListener(view -> {
            Intent facebookIntent = new Intent(Intent.ACTION_VIEW, Uri.parse("https://www.facebook.com/groups/765242865490695/"));
            startActivity(facebookIntent);
        });

        Button ig = findViewById(R.id.ig);
        ig.setOnClickListener(view -> {
            Intent instagramIntent = new Intent(Intent.ACTION_VIEW, Uri.parse("https://www.instagram.com/pawsitivecare_ph?igsh=MXFwM2plY2xsZzlxdQ=="));
            startActivity(instagramIntent);
        });

        Button gmail = findViewById(R.id.gmail);
        gmail.setOnClickListener(view -> {
            Intent gmailIntent = new Intent(Intent.ACTION_VIEW, Uri.parse("https://mail.google.com/"));
            startActivity(gmailIntent);
        });

        Button twt = findViewById(R.id.twt);
        twt.setOnClickListener(view -> {
            Intent twitterIntent = new Intent(Intent.ACTION_VIEW, Uri.parse("https://twitter.com/?lang=en"));
            startActivity(twitterIntent);
        });
    }
}