package com.example.pawsitivecare;

import androidx.appcompat.app.AppCompatActivity;

import android.content.pm.ActivityInfo;
import android.os.Bundle;
import android.webkit.WebChromeClient;
import android.webkit.WebView;

public class FirstAidPage extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_first_aid_page);

        setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_PORTRAIT);

        WebView yt1 = findViewById(R.id.yt1);
        String video1 = "<iframe width=\"100%\" height=\"100%\" src=\"https://www.youtube.com/embed/Yxtbvo2rFEA?si=NFxIMXXLaiBACieI\" title=\"YouTube video player\" " +
                "frameborder=\"0\" allow=\"accelerometer; autoplay; clipboard-write; encrypted-media; gyroscope; picture-in-picture; web-share\" allowfullscreen></iframe>";
        yt1.loadData(video1, "text/html", "utf-8");
        yt1.getSettings().setJavaScriptEnabled(true);
        yt1.setWebChromeClient(new WebChromeClient());

        WebView yt2 = findViewById(R.id.yt2);
        String video2 = "<iframe width=\"100%\" height=\"100%\" src=\"https://www.youtube.com/embed/J7vEnvn3OQs?si=NmxRB7CpIHOKelbj\" title=\"YouTube video player\" frameborder=\"0\" allow=\"accelerometer; autoplay; clipboard-write; encrypted-media; gyroscope; picture-in-picture; web-share\" allowfullscreen></iframe>";
        yt2.loadData(video2, "text/html", "utf-8");
        yt2.getSettings().setJavaScriptEnabled(true);
        yt2.setWebChromeClient(new WebChromeClient());
    }
}