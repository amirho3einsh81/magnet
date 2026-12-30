package com.nitrogen.magnet.customviews;

import static com.nitrogen.magnet.utils.Constans.CHANNEL_PASSENGER;

import android.app.Activity;
import android.app.Dialog;
import android.app.Notification;
import android.graphics.Point;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.nitrogen.magnet.notifications.MagnetNotification;

import java.util.Random;

public class MagnetFragment extends Fragment{
    MagnetAlertDialog magnetAlertDialog;
    MagnetNotification magnetNotification;
    MagnetBottomSheet magnetBottomSheet;
    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (msgType == MSG_NOTIFICATION){
            magnetNotification = new MagnetNotification(getContext(),CHANNEL_PASSENGER, Notification.PRIORITY_HIGH,new Random().nextInt());
        } else if (msgType == MSG_ALERT_DIALOG) {
            magnetAlertDialog = new MagnetAlertDialog(getActivity());
        } else if (msgType == MSG_ALERT_SHEET) {
            magnetBottomSheet = new MagnetBottomSheet(getContext());
        }

    }
    int msgType = MSG_ALERT_DIALOG;
    public static final int MSG_NOTIFICATION = 0;
    public static final int MSG_ALERT_DIALOG = 1;
    public static final int MSG_ALERT_SHEET = 2;
    public void createMessage(int msgType){
        this.msgType = msgType;
        if (msgType == MSG_NOTIFICATION){
            magnetNotification = new MagnetNotification(getContext(),CHANNEL_PASSENGER, Notification.PRIORITY_HIGH,new Random().nextInt());
        } else if (msgType == MSG_ALERT_DIALOG) {
            magnetAlertDialog = new MagnetAlertDialog(getActivity());
            magnetAlertDialog.setOnPositiveButtonClickListener(new MagnetAlertDialog.OnPositiveButtonClickListener() {
                @Override
                public boolean onPositiveClickListener(View v) {
                    onPositiveButtonClickListener.onPositiveClickListener(v);
                    return false;
                }
            });
            magnetAlertDialog.setOnNegativeButtonClickListener(new MagnetAlertDialog.OnNegativeButtonClickListener() {
                @Override
                public boolean onNegativeClickListener(View v) {
                    onNegativeButtonClickListener.onNegativeClickListener(v);
                    return false;
                }
            });
        } else if (msgType == MSG_ALERT_SHEET) {
            magnetBottomSheet = new MagnetBottomSheet(getContext());
            magnetBottomSheet.setOnPositiveButtonClickListener(new MagnetBottomSheet.OnPositiveButtonClickListener() {
                @Override
                public boolean onPositiveClickListener(View v) {
                    onPositiveButtonClickListener.onPositiveClickListener(v);
                    return false;
                }
            });
            magnetBottomSheet.setOnNegativeButtonClickListener(new MagnetBottomSheet.OnNegativeButtonClickListener() {
                @Override
                public boolean onNegativeClickListener(View v) {
                    onNegativeButtonClickListener.onNegativeClickListener(v);
                    return false;
                }
            });
        }
    }
    public void setTitle(String title){
        if (msgType == MSG_NOTIFICATION){
            magnetNotification.setContentTitle(title);
        } else if (msgType == MSG_ALERT_DIALOG) {
            magnetAlertDialog.setTitle(title);
        } else if (msgType == MSG_ALERT_SHEET) {
            magnetBottomSheet.setTitle(title);
        }
    }
    public void setMessage(String message){
        if (msgType == MSG_NOTIFICATION){
            magnetNotification.setContentText(message);
        } else if (msgType == MSG_ALERT_DIALOG) {
            magnetAlertDialog.setMessage(message);
        } else if (msgType == MSG_ALERT_SHEET) {
            magnetBottomSheet.setMessage(message);
        }
    }
    public void setPositive(String positive){
        if (msgType == MSG_NOTIFICATION){
            magnetNotification.setBtnOne(positive);
        } else if (msgType == MSG_ALERT_DIALOG) {
            magnetAlertDialog.setBtnPositive(positive);
        } else if (msgType == MSG_ALERT_SHEET) {
            magnetBottomSheet.setBtnPositive(positive);
        }
    }
    public void setNegative(String negative){
        if (msgType == MSG_NOTIFICATION){
            magnetNotification.setBtnOne(negative);
        } else if (msgType == MSG_ALERT_DIALOG) {
            magnetAlertDialog.setBtnNegative(negative);
        } else if (msgType == MSG_ALERT_SHEET) {
            magnetBottomSheet.setBtnNegative(negative);
        }
    }
    public void setIcon(int icon){
        if (msgType == MSG_NOTIFICATION){
            magnetNotification.setIconId(icon);
        } else if (msgType == MSG_ALERT_DIALOG) {
            magnetAlertDialog.setIcon(icon);
        } else if (msgType == MSG_ALERT_SHEET) {
            magnetBottomSheet.setIcon(icon);
        }
    }
    public void show(){
        if (msgType == MSG_NOTIFICATION){
//            magnetNotification.
        } else if (msgType == MSG_ALERT_DIALOG) {
            magnetAlertDialog.show();
        } else if (msgType == MSG_ALERT_SHEET) {
            magnetBottomSheet.show();
        }
    }

//    interfaces
    OnPositiveButtonClickListener onPositiveButtonClickListener;
    OnNegativeButtonClickListener onNegativeButtonClickListener;

    public void setOnPositiveButtonClickListener(String title, OnPositiveButtonClickListener onPositiveButtonClickListener) {
        if (msgType == MSG_NOTIFICATION){
            magnetNotification.setContentTitle(title);
        } else if (msgType == MSG_ALERT_DIALOG) {
            magnetAlertDialog.setTitle(title);
        } else if (msgType == MSG_ALERT_SHEET) {
            magnetBottomSheet.setTitle(title);
        }
        this.onPositiveButtonClickListener = onPositiveButtonClickListener;
    }

    public void setOnNegativeButtonClickListener(String title, OnNegativeButtonClickListener onNegativeButtonClickListener) {
        if (msgType == MSG_NOTIFICATION){
            magnetNotification.setContentTitle(title);
        } else if (msgType == MSG_ALERT_DIALOG) {
            magnetAlertDialog.setTitle(title);
        } else if (msgType == MSG_ALERT_SHEET) {
            magnetBottomSheet.setTitle(title);
        }
        this.onNegativeButtonClickListener = onNegativeButtonClickListener;
    }

    public void setOnPositiveButtonClickListener(OnPositiveButtonClickListener onPositiveButtonClickListener) {
        this.onPositiveButtonClickListener = onPositiveButtonClickListener;
    }

    public void setOnNegativeButtonClickListener(OnNegativeButtonClickListener onNegativeButtonClickListener) {
        this.onNegativeButtonClickListener = onNegativeButtonClickListener;
    }

    public interface OnPositiveButtonClickListener {
        public boolean onPositiveClickListener(View v);
    }

    public interface OnNegativeButtonClickListener {
        public boolean onNegativeClickListener(View v);
    }
}
