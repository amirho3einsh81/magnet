package com.nitrogen.magnet;

import android.app.Activity;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;

import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.navigation.NavController;
import androidx.navigation.Navigation;
import androidx.navigation.ui.NavigationUI;

import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.nitrogen.magnet.customviews.MagnetActivity;
import com.nitrogen.magnet.customviews.MagnetBottomSheet;
import com.nitrogen.magnet.notifications.MagnetNotification;
import com.nitrogen.magnet.utils.Constans;
import com.nitrogen.magnet.utils.ExitMethod;

import java.util.ArrayList;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;

public class MainActivity extends MagnetActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        BottomNavigationView bnv = findViewById(R.id.bnv);
        NavController controller = Navigation.findNavController(this, R.id.fragment);
        NavigationUI.setupWithNavController(bnv, controller);


        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU && ContextCompat.checkSelfPermission(this,
                android.Manifest.permission.POST_NOTIFICATIONS)
                != PackageManager.PERMISSION_GRANTED) {
            try {
                final int READ_STORAGE_PERMISSION_REQUEST_CODE = 41;
                ActivityCompat.requestPermissions((Activity) this, new String[]{
//                                android.Manifest.permission.READ_EXTERNAL_STORAGE,
//                                android.Manifest.permission.WRITE_EXTERNAL_STORAGE,
//                                android.Manifest.permission.CAMERA,
                                android.Manifest.permission.POST_NOTIFICATIONS},
                        READ_STORAGE_PERMISSION_REQUEST_CODE);
            } catch (Exception e) {
                e.printStackTrace();
                throw e;
            }
        }

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            NotificationChannel channelFab = new NotificationChannel(Constans.CHANNEL_PASSENGER, "passenger notification", NotificationManager.IMPORTANCE_LOW);
            channelFab.enableVibration(false);
            channelFab.setShowBadge(false);
            channelFab.setDescription("this is channel for passengers request in passenger application");
            NotificationManager manager = getSystemService(NotificationManager.class);
            manager.createNotificationChannel(channelFab);
        }

        MagnetNotification notification = new MagnetNotification(this,Constans.CHANNEL_PASSENGER, Notification.PRIORITY_HIGH,1);
        notification.setSubText("magnet");
        notification.setContentTitle("سلام");
        notification.setContentText("این یک نوتیفیکیشن آزمایشی است.");
        List<PendingIntent> pendingIntents = new ArrayList<>();
        pendingIntents.add(PendingIntent.getActivity(this, 1, new Intent(this, MainActivity.class),PendingIntent.FLAG_IMMUTABLE));
        pendingIntents.add(PendingIntent.getActivity(this, 1, new Intent(this, MainActivity.class),PendingIntent.FLAG_IMMUTABLE));
        notification.setPendingIntents(pendingIntents);
        notification.setBtnOne("قبول کردن");
        notification.setBtnTwo("جزئیات");
        notification.build();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
    }
    boolean isFinish = false;
//    Handler handler = new Handler();
    @Override
    public void finish() {
        MagnetBottomSheet exitDialog = new MagnetBottomSheet(this);
        exitDialog.dismiss();
        if (ExitMethod.ACTIVITY_EXIT == false) {
            if (isFinish) {
                super.finish();
            } else {
                exitDialog.setTitle("خارج شدن");
                exitDialog.setMessage("مطمئنی می خوای از برنامه خارج بشی؟");
                exitDialog.setOnPositiveButtonClickListener("اره", new MagnetBottomSheet.OnPositiveButtonClickListener() {
                    @Override
                    public boolean onPositiveClickListener(View v) {
                        exitDialog.dismiss();
                        finish();
                        return false;
                    }
                });
                exitDialog.setOnNegativeButtonClickListener("نه", new MagnetBottomSheet.OnNegativeButtonClickListener() {
                    @Override
                    public boolean onNegativeClickListener(View v) {
                        isFinish = false;
                        exitDialog.dismiss();
                        return false;
                    }
                });
                exitDialog.setOnDismissListener(new DialogInterface.OnDismissListener() {
                    @Override
                    public void onDismiss(DialogInterface dialog) {
                        new Timer().schedule(new TimerTask() {
                            @Override
                            public void run() {
                                isFinish = false;
                            }
                        }, 2000);
                    }
                });
                exitDialog.show();
                isFinish = true;
            }
        } else {
            super.finish();
        }
    }
}