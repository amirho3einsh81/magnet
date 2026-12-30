package com.nitrogen.magnet.notifications;

import android.Manifest;
import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;

import androidx.core.app.ActivityCompat;
import androidx.core.app.NotificationCompat;
import androidx.core.app.NotificationManagerCompat;

import com.nitrogen.magnet.R;

import java.util.List;

public class MagnetNotification {

    Context ctx;
    String channelId, contentText, subText, contentTitle, btnOne, btnTwo;
    List<PendingIntent> pendingIntents;
    int notifyId, priority, iconId;
    NotificationCompat.Builder builder;
    Notification.Builder build;

    public MagnetNotification(Context ctx, String channelId, int priority, int notifyId) {
        this.ctx = ctx;
        this.channelId = channelId;
        this.priority = priority;
        this.notifyId = notifyId;
        builder = new NotificationCompat.Builder(ctx, channelId);
        build = new Notification.Builder(ctx);
    }

    public void build() {
        if (Build.VERSION.SDK_INT > Build.VERSION_CODES.O) {
            builder.setSmallIcon(R.mipmap.ic_launcher);
            builder.setContentTitle(contentTitle);
            builder.setContentText(contentText);
            builder.setSubText(subText);
            builder.setPriority(priority);
            if (btnOne != null) {
                builder.addAction(R.drawable.ic_map1, btnOne, pendingIntents.get(0));
            }
            if (btnTwo != null) {
                builder.addAction(R.drawable.ic_map1, btnTwo, pendingIntents.get(1));
            }
//          builder.setColor(Color.parseColor("#15E391"));
            NotificationManagerCompat notificationManager = NotificationManagerCompat.from(ctx);
            if (ActivityCompat.checkSelfPermission(ctx, Manifest.permission.POST_NOTIFICATIONS) != PackageManager.PERMISSION_GRANTED) {
                // TODO: Consider calling
                //    ActivityCompat#requestPermissions
                // here to request the missing permissions, and then overriding
                //   public void onRequestPermissionsResult(int requestCode, String[] permissions,
                //                                          int[] grantResults)
                // to handle the case where the user grants the permission. See the documentation
                // for ActivityCompat#requestPermissions for more details.
                return;
            }
            notificationManager.notify(notifyId, builder.build());
        }else{
            build.setSmallIcon(R.mipmap.ic_launcher);
            build.setSubText(subText);
            build.setContentText(contentText);
            build.setContentTitle(contentTitle);
            build.setPriority(priority);
            if (btnOne!=null){
                build.addAction(R.drawable.ic_map1, btnOne, pendingIntents.get(0));
            }
            if (btnTwo!=null){
                build.addAction(R.drawable.ic_map1, btnTwo, pendingIntents.get(1));
            }
//          build.setColor(Color.parseColor("#15E391"));
            NotificationManagerCompat notificationManager = NotificationManagerCompat.from(ctx);
            notificationManager.notify((int) notifyId, build.build());
        }
    }
    public void setIconId(int iconId) {
        this.iconId = (iconId==0)?R.drawable.ic_launcher_background:iconId;
    }
    public void setContentText(String contentText) {
        this.contentText = (contentText.isEmpty())?"":contentText;
    }
    public void setSubText(String subText) {
        this.subText = (subText.isEmpty())?"":subText;
    }
    public void setContentTitle(String contentTitle) {
        this.contentTitle = (contentTitle.isEmpty())?"":contentTitle;
    }
    public void setBtnOne(String btnOne){
        this.btnOne = (btnOne.isEmpty())?"":btnOne;
    }
    public void setBtnTwo(String btnTwo){
        this.btnTwo = (btnTwo.isEmpty())?"":btnTwo;
    }
    public List<PendingIntent> getPendingIntents() {
        return pendingIntents;
    }
    public void setPendingIntents(List<PendingIntent> pendingIntents) {
        this.pendingIntents = pendingIntents;
    }
}
