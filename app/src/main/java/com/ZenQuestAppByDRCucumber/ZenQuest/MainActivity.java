package com.ZenQuestAppByDRCucumber.ZenQuest;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;

import android.content.SharedPreferences;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.ZenQuestAppByDRCucumber.ZenQuest.databinding.ActivityMainBinding;
import com.google.android.material.bottomsheet.BottomSheetDialog;

import java.util.ArrayList;

//If there is an API, all tasks will be displayed and updated online.
//If an API is present, all user activities are verified and their points are stored in the database.
public class MainActivity extends AppCompatActivity {

    private ActivityMainBinding binding;
    XAdapter xAdapter;
    DcAdapter dcAdapter;
    OnchainAdapter onchainAdapter;

    ArrayList<XModel> xList = new ArrayList<>();
    ArrayList<DcModel> dcList = new ArrayList<>();
    ArrayList<OnchainModel> onList = new ArrayList<>();

    SharedPreferences pref;

    String xId;
    String dcId;
    String wAddress;

    int pointsCount;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        View view = binding.getRoot();
        setContentView(view);

        Window window1 = getWindow();
        window1.addFlags(WindowManager.LayoutParams.FLAG_DRAWS_SYSTEM_BAR_BACKGROUNDS);
        window1.setStatusBarColor(getResources().getColor(R.color.frame_bg));
        window1.setNavigationBarColor(getResources().getColor(R.color.frame_bg));
        View decor1 = getWindow().getDecorView();
        decor1.setSystemUiVisibility(Color.YELLOW);

        XModel xModel1 = new XModel();
        xModel1.title = "Like our tweet #01";
        xModel1.desc = "Like our tweet and earn points.";
        xModel1.type = "like";
        xModel1.link = "https://x.com/zen_chain/status/1845756219367305506";
        xModel1.point = 50;
        xList.add(xModel1);
        XModel xModel2 = new XModel();
        xModel2.title = "Retweet our tweet #01";
        xModel2.desc = "Retweet our tweet and earn points.";
        xModel2.type = "retweet";
        xModel2.link = "https://x.com/zen_chain/status/1845756219367305506";
        xModel2.point = 100;
        xList.add(xModel2);
        XModel xModel3 = new XModel();
        xModel3.title = "Comment on our tweet #01";
        xModel3.desc = "Comment on our tweet and earn points.";
        xModel3.type = "comment";
        xModel3.link = "https://x.com/zen_chain/status/1845756219367305506";
        xModel3.point = 150;
        xList.add(xModel3);
        XModel xModel4 = new XModel();
        xModel4.title = "Like our tweet #02";
        xModel4.desc = "Like our tweet and earn points.";
        xModel4.type = "like";
        xModel4.link = "https://x.com/zen_chain/status/1951324810614886567";
        xModel4.point = 50;
        xList.add(xModel4);
        XModel xModel5 = new XModel();
        xModel5.title = "Retweet our tweet #02";
        xModel5.desc = "Retweet our tweet and earn points.";
        xModel5.type = "retweet";
        xModel5.link = "https://x.com/zen_chain/status/1951324810614886567";
        xModel5.point = 100;
        xList.add(xModel5);
        XModel xModel6 = new XModel();
        xModel6.title = "Comment on our tweet #02";
        xModel6.desc = "Comment on our tweet and earn points.";
        xModel6.type = "comment";
        xModel6.link = "https://x.com/zen_chain/status/1951324810614886567";
        xModel6.point = 150;
        xList.add(xModel6);
        DcModel dcModel1 = new DcModel();
        dcModel1.title = "Get role \"Acolyte\" in Discord";
        dcModel1.desc = "Earn XP level 1 by chatting in the server and get role";
        dcModel1.point = 150;
        dcList.add(dcModel1);
        DcModel dcModel2 = new DcModel();
        dcModel2.title = "Get role \"Guardian\" in Discord";
        dcModel2.desc = "Earn XP level 2 by chatting in the server and get role";
        dcModel2.point = 170;
        dcList.add(dcModel2);
        DcModel dcModel3 = new DcModel();
        dcModel3.title = "Get role \"Shrimp (ETH)\" in Discord";
        dcModel3.desc = "Community members with $ZCX 1-2777 holdings.";
        dcModel3.point = 250;
        dcList.add(dcModel3);
        DcModel dcModel4 = new DcModel();
        dcModel4.title = "Get role \"Shrimp (POLY)\" in Discord";
        dcModel4.desc = "Community members with $ZCX 1-2777 holdings.";
        dcModel4.point = 250;
        dcList.add(dcModel4);
        DcModel dcModel5 = new DcModel();
        dcModel5.title = "Get role \"\uD83D\uDEE0️ | ZenBuilder\" in Discord";
        dcModel5.desc = "This role will be used to incentivise developers to join the builder's program.";
        dcModel5.point = 1000;
        dcList.add(dcModel5);
        OnchainModel onchainModel1 = new OnchainModel();
        onchainModel1.title = "Get Faucet";
        onchainModel1.desc = "Get Testnet Faucet from https://faucet.zenchain.io";
        onchainModel1.point = 300;
        onList.add(onchainModel1);
        OnchainModel onchainModel2 = new OnchainModel();
        onchainModel2.title = "Deploy a smart contract";
        onchainModel2.desc = "Deploy a smart contract to earn experience points.";
        onchainModel2.point = 500;
        onList.add(onchainModel2);
        OnchainModel onchainModel3 = new OnchainModel();
        onchainModel3.title = "Mint NFT";
        onchainModel3.desc = "Mint NFT to earn experience points.";
        onchainModel3.point = 700;
        onList.add(onchainModel3);

        pointsCount = 0;

        BottomSheetDialog sheetMenu = new BottomSheetDialog(this, R.style.BottomSheetDialog);
        sheetMenu.setContentView(R.layout.bottom_menu);
        TextView pointTxt = sheetMenu.findViewById(R.id.points_txt);
        TextView dcIdTxt = sheetMenu.findViewById(R.id.dc_menu);
        TextView xIdTxt = sheetMenu.findViewById(R.id.x_menu);
        TextView wTxt = sheetMenu.findViewById(R.id.wallet_menu);

        pref = getApplicationContext().getSharedPreferences("MyPref" , MODE_PRIVATE);
        pointsCount = pref.getInt("point" , -1);
        xId = pref.getString("x_id","");
        dcId = pref.getString("dc_id","");
        wAddress = pref.getString("wallet","");
        binding.points.setText(String.valueOf(pointsCount));
        dcIdTxt.setText(dcId);
        xIdTxt.setText(xId);
        wTxt.setText(wAddress);

        sheetMenu.findViewById(R.id.logout).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });

        binding.menu.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                sheetMenu.show();
            }
        });


        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(MainActivity.this, LinearLayoutManager.VERTICAL, false);
        binding.xRecycler.setLayoutManager(linearLayoutManager);
        binding.xRecycler.setNestedScrollingEnabled(false);
        binding.xRecycler.setTouchscreenBlocksFocus(true);
        xAdapter = new XAdapter(xList, MainActivity.this, new ChangePointListener() {
            @Override
            public void changePoint(int point) {
                pointsCount = pref.getInt("point" , -1);
                pointsCount += point;
                SharedPreferences.Editor editor = pref.edit();
                editor.putInt("point" , pointsCount);
                editor.commit();
                binding.points.setText(String.valueOf(pointsCount));
                pointTxt.setText(String.valueOf(pointsCount));
            }
        });
        binding.xRecycler.setAdapter(xAdapter);

        LinearLayoutManager linearLayoutManager2 = new LinearLayoutManager(MainActivity.this, LinearLayoutManager.VERTICAL, false);
        binding.dcRecycler.setLayoutManager(linearLayoutManager2);
        binding.dcRecycler.setNestedScrollingEnabled(false);
        binding.dcRecycler.setTouchscreenBlocksFocus(true);
        dcAdapter = new DcAdapter(dcList, new ChangePointListener() {
            @Override
            public void changePoint(int point) {
                pointsCount = pref.getInt("point" , -1);
                pointsCount += point;
                SharedPreferences.Editor editor = pref.edit();
                editor.putInt("point" , pointsCount);
                editor.commit();
                binding.points.setText(String.valueOf(pointsCount));
                pointTxt.setText(String.valueOf(pointsCount));
            }
        });
        binding.dcRecycler.setAdapter(dcAdapter);

        LinearLayoutManager linearLayoutManager3 = new LinearLayoutManager(MainActivity.this, LinearLayoutManager.VERTICAL, false);
        binding.onchainRecycler.setLayoutManager(linearLayoutManager3);
        binding.onchainRecycler.setNestedScrollingEnabled(false);
        binding.onchainRecycler.setTouchscreenBlocksFocus(true);
        onchainAdapter = new OnchainAdapter(onList, new ChangePointListener() {
            @Override
            public void changePoint(int point) {
                pointsCount = pref.getInt("point" , -1);
                pointsCount += point;
                SharedPreferences.Editor editor = pref.edit();
                editor.putInt("point" , pointsCount);
                editor.commit();
                binding.points.setText(String.valueOf(pointsCount));
                pointTxt.setText(String.valueOf(pointsCount));
            }
        });
        binding.onchainRecycler.setAdapter(onchainAdapter);






        binding.dcTasks.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                binding.xTasks.setBackgroundTintList(ColorStateList.valueOf(getResources().getColor(R.color.white)));
                binding.dcTasks.setBackgroundTintList(ColorStateList.valueOf(getResources().getColor(R.color.green_primary)));
                binding.onchainTasks.setBackgroundTintList(ColorStateList.valueOf(getResources().getColor(R.color.white)));
                binding.xRecycler.setVisibility(View.GONE);
                binding.onchainRecycler.setVisibility(View.GONE);
                binding.dcRecycler.setVisibility(View.VISIBLE);
            }
        });
        binding.onchainTasks.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                binding.xTasks.setBackgroundTintList(ColorStateList.valueOf(getResources().getColor(R.color.white)));
                binding.dcTasks.setBackgroundTintList(ColorStateList.valueOf(getResources().getColor(R.color.white)));
                binding.onchainTasks.setBackgroundTintList(ColorStateList.valueOf(getResources().getColor(R.color.green_primary)));
                binding.xRecycler.setVisibility(View.GONE);
                binding.onchainRecycler.setVisibility(View.VISIBLE);
                binding.dcRecycler.setVisibility(View.GONE);
            }
        });
        binding.xTasks.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                binding.xTasks.setBackgroundTintList(ColorStateList.valueOf(getResources().getColor(R.color.green_primary)));
                binding.dcTasks.setBackgroundTintList(ColorStateList.valueOf(getResources().getColor(R.color.white)));
                binding.onchainTasks.setBackgroundTintList(ColorStateList.valueOf(getResources().getColor(R.color.white)));
                binding.xRecycler.setVisibility(View.VISIBLE);
                binding.onchainRecycler.setVisibility(View.GONE);
                binding.dcRecycler.setVisibility(View.GONE);
            }
        });

    }
}