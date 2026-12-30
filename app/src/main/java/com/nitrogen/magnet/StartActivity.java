package com.nitrogen.magnet;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

import com.nitrogen.magnet.R;
import com.nitrogen.magnet.customviews.MagnetActivity;

public class StartActivity extends MagnetActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_start);
        /*if (savedInstanceState == null) {
            getSupportFragmentManager().beginTransaction()
                    .replace(R.id.container, StartFragment.newInstance())
                    .commitNow();
        }*/
    }
}