package com.nitrogen.magnet.customviews;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ActivityInfo;
import android.os.Bundle;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;

public class MagnetActivity extends AppCompatActivity {
    MagnetAlertDialog magnetAlertDialog;
    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        this.setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_PORTRAIT);
        super.onCreate(savedInstanceState);
        magnetAlertDialog = new MagnetAlertDialog(this);
        SharedPreferences pref = getSharedPreferences("user-account", Context.MODE_PRIVATE);
        AppCompatDelegate.setDefaultNightMode(
                ((pref.getInt("ui-theme", 0) == 1 ? AppCompatDelegate.MODE_NIGHT_NO :
                        (pref.getInt("ui-theme", 0) == 2 ? AppCompatDelegate.MODE_NIGHT_YES : AppCompatDelegate.MODE_NIGHT_YES))));
    }
    public void setTitle(String title){
        magnetAlertDialog.setTitle(title);
    }
    public void setMessage(String message){
        magnetAlertDialog.setMessage(message);
    }
    public void setPositive(String positive){
        magnetAlertDialog.setBtnPositive(positive);
    }
    public void setNegative(String negative){
        magnetAlertDialog.setBtnNegative(negative);
    }
    public void setIcon(int icon){
        magnetAlertDialog.setIcon(icon);
    }
    public void show(){
        magnetAlertDialog.show();
    }
}
