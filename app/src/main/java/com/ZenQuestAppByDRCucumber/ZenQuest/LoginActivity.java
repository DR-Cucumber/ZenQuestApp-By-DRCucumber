package com.ZenQuestAppByDRCucumber.ZenQuest;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.os.Bundle;
import android.os.Handler;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;

import com.ZenQuestAppByDRCucumber.ZenQuest.databinding.ActivityLoginBinding;
import com.ZenQuestAppByDRCucumber.ZenQuest.databinding.ActivitySplashBinding;

//If there is an API, there is no need to manually enter information in the application's login section and it can be connected directly to user accounts or wallets.

public class LoginActivity extends AppCompatActivity {
    private ActivityLoginBinding binding;

    SharedPreferences pref;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityLoginBinding.inflate(getLayoutInflater());
        View view = binding.getRoot();
        setContentView(view);

        Window window1 = getWindow();
        window1.addFlags(WindowManager.LayoutParams.FLAG_DRAWS_SYSTEM_BAR_BACKGROUNDS);
        window1.setStatusBarColor(getResources().getColor(R.color.white));
        window1.setNavigationBarColor(getResources().getColor(R.color.white));
        View decor1 = getWindow().getDecorView();
        decor1.setSystemUiVisibility(Color.YELLOW);

        binding.btnLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                binding.btnLogin.setVisibility(View.GONE);
                binding.loginLoading.setVisibility(View.VISIBLE);
                String xId = binding.xUsername.getText().toString();
                String dcId = binding.dcUsername.getText().toString();
                String wallet = binding.walletAddress.getText().toString();

                pref = getApplicationContext().getSharedPreferences("MyPref", MODE_PRIVATE);
                if (pref.contains("point")){

                }else {
                    SharedPreferences.Editor editor2 = pref.edit();
                    editor2.putInt("point" , 0);
                    editor2.commit();
                }
                SharedPreferences.Editor editor = pref.edit();
                editor.putString("x_id" , xId);
                editor.putString("dc_id" , dcId);
                editor.putString("wallet" , wallet);
                editor.commit();

                Handler h = new Handler();
                Runnable r = new Runnable() {
                    @Override
                    public void run() {
                        Intent intent = new Intent(LoginActivity.this, MainActivity.class);
                        startActivity(intent);
                        finish();

                    }
                };h.postDelayed(r,3000);
            }
        });

    }
}