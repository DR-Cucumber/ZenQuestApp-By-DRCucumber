package com.ZenQuestAppByDRCucumber.ZenQuest;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;

import com.ZenQuestAppByDRCucumber.ZenQuest.databinding.ActivityMainBinding;
import com.ZenQuestAppByDRCucumber.ZenQuest.databinding.ActivitySplashBinding;

public class Splash extends AppCompatActivity {
    private ActivitySplashBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivitySplashBinding.inflate(getLayoutInflater());
        View view = binding.getRoot();
        setContentView(view);

        Window window1 = getWindow();
        window1.addFlags(WindowManager.LayoutParams.FLAG_DRAWS_SYSTEM_BAR_BACKGROUNDS);
        window1.setStatusBarColor(getResources().getColor(R.color.white));
        window1.setNavigationBarColor(getResources().getColor(R.color.white));
        View decor1 = getWindow().getDecorView();
        decor1.setSystemUiVisibility(Color.YELLOW);
        binding.progress.setIndeterminateTintList(getResources().getColorStateList(R.color.green_primary));
        Handler h = new Handler();
        Runnable r = new Runnable() {
            @Override
            public void run() {
                Intent intent = new Intent(Splash.this, LoginActivity.class);
                startActivity(intent);
                finish();

            }
        };h.postDelayed(r,3000);

    }

    @Override
    public void onBackPressed() {

    }
}