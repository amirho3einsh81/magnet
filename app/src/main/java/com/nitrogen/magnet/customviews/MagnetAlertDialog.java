package com.nitrogen.magnet.customviews;

import android.app.Activity;
import android.app.Dialog;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.graphics.Point;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.content.ContextCompat;

import com.nitrogen.magnet.R;

import java.util.function.Consumer;

public class MagnetAlertDialog extends Dialog {

    public MagnetAlertDialog(@NonNull Activity activity) {
        super(activity);
        setContentView(R.layout.dialog_alert);
        Point scrSize = getScreenSize(activity);
        if (getWindow() != null) {
            getWindow().setLayout((int) (0.9 * scrSize.x), ViewGroup.LayoutParams.WRAP_CONTENT);
        }
        mWindowBackgroundDrawable = activity.getDrawable(R.drawable.bg_bottom_sheet);
//        getWindow().setBackgroundDrawable(mWindowBackgroundDrawable);
        if (buildIsAtLeastS()) {
            // Enable blur behind. This can also be done in xml with R.attr#windowBlurBehindEnabled
            getWindow().addFlags(WindowManager.LayoutParams.FLAG_BLUR_BEHIND);
            // Register a listener to adjust window UI whenever window blurs are enabled/disabled
            setupWindowBlurListener();
        } else {
            // Window blurs are not available prior to Android S
            updateWindowForBlurs(false /* blursEnabled */);
        }
        getWindow().addFlags(WindowManager.LayoutParams.FLAG_DIM_BEHIND);
        getWindow().setBackgroundDrawableResource(R.drawable.bg_dialog);
        dialog = new MagnetProgressDialog(activity);
        imgIcon = findViewById(R.id.icon);
        imgIcon.setImageTintList(ColorStateList.valueOf(ContextCompat.getColor(activity, R.color.text_subtitle)));
        txtTitle = findViewById(R.id.title);
        txtMessage = findViewById(R.id.description);
        txtBtnPositive = findViewById(R.id.ok);
        txtBtnNegative = findViewById(R.id.cancel);
        imgIcon.setVisibility(View.GONE);
        txtTitle.setVisibility(View.GONE);
        txtMessage.setVisibility(View.GONE);
        txtBtnPositive.setVisibility(View.GONE);
        txtBtnNegative.setVisibility(View.GONE);
        txtBtnPositive.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (onPositiveButtonClickListener != null) {
                    onPositiveButtonClickListener.onPositiveClickListener(v);
                    if (isShowingPositiveLoading) {
                        dialog.show();
                    }
                }
            }
        });
        txtBtnNegative.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (onNegativeButtonClickListener != null) {
                    onNegativeButtonClickListener.onNegativeClickListener(v);
                    if (isShowingNegativeLoading) {
                        dialog.show();
                    }
                }
            }
        });
    }


    String title, message, btnPositive, btnNegative;
    int icon, banner;
    int positiveColor, negativeColor, iconTint;
    AppCompatTextView txtTitle, txtMessage, txtBtnPositive, txtBtnNegative, txtBtnNotural;
    AppCompatImageView imgIcon;
    public AppCompatTextView getTxtTitle() {
        return txtTitle;
    }

    public AppCompatTextView getTxtMessage() {
        return txtMessage;
    }

    public AppCompatTextView getTxtBtnPositive() {
        return txtBtnPositive;
    }

    public AppCompatTextView getTxtBtnNegative() {
        return txtBtnNegative;
    }

    public AppCompatImageView getImgIcon() {
        return imgIcon;
    }

    MagnetProgressDialog dialog;


    public MagnetProgressDialog getDialog() {
        return dialog;
    }

    boolean isShowingPositiveLoading = false;
    public void setLoadingPositive(boolean isShowing) {
        this.isShowingPositiveLoading = isShowing;
    }
    boolean isShowingNegativeLoading = false;
    public void setLoadingNegative(boolean isShowing) {
        this.isShowingNegativeLoading = isShowing;
    }
    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        txtTitle.setVisibility(View.VISIBLE);
        txtTitle.setText(title);
        this.title = title;
    }
    public String getMessage() {
        return message;
    }
    public void setMessage(String message) {
        txtMessage.setVisibility(View.VISIBLE);
        txtMessage.setText(message);
        this.message = message;
    }
    public String getBtnPositive() {
        return btnPositive;
    }
    public void setBtnPositive(String btnPositive) {
        txtBtnPositive.setVisibility(View.VISIBLE);
        txtBtnPositive.setText(btnPositive);
        txtBtnPositive.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dismiss();
            }
        });
        this.btnPositive = btnPositive;
    }
    public String getBtnNegative() {
        return btnNegative;
    }
    public void setBtnNegative(String btnNegative) {
        txtBtnNegative.setVisibility(View.VISIBLE);
        txtBtnNegative.setText(btnNegative);
        txtBtnNegative.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dismiss();
            }
        });
        this.btnNegative = btnNegative;
    }
    public int getIcon() {
        return icon;
    }
    public void setIcon(int icon) {
        imgIcon.setVisibility(View.VISIBLE);
        imgIcon.setImageResource(icon);
        this.icon = icon;
    }

    public int getIconTint() {
        return iconTint;
    }

    public void setIconTint(int iconTint) {
        imgIcon.setImageTintList(ColorStateList.valueOf(iconTint));
        this.iconTint = iconTint;
    }

    public int getBanner() {
        return banner;
    }

    public int getPositiveColor() {
        return positiveColor;
    }

    public void setPositiveColor(int positiveColor) {
        txtBtnPositive.setTextColor(ColorStateList.valueOf(positiveColor));
        this.positiveColor = positiveColor;
    }

    public int getNegativeColor() {
        return negativeColor;
    }

    public void setNegativeColor(int negativeColor) {
        txtBtnNegative.setTextColor(ColorStateList.valueOf(negativeColor));
        this.negativeColor = negativeColor;
    }

    private final int mBackgroundBlurRadius = 80;
    private final int mBlurBehindRadius = 20;
    private final float mDimAmountWithBlur = 0.1f;
    private final float mDimAmountNoBlur = 0.4f;
    private final int mWindowBackgroundAlphaWithBlur = 5;
    private final int mWindowBackgroundAlphaNoBlur = 255;
    private Drawable mWindowBackgroundDrawable;
    @RequiresApi(api = Build.VERSION_CODES.S)
    private void setupWindowBlurListener() {
        Consumer<Boolean> windowBlurEnabledListener = this::updateWindowForBlurs;
        getWindow().getDecorView().addOnAttachStateChangeListener(
                new View.OnAttachStateChangeListener() {
                    @Override
                    public void onViewAttachedToWindow(View v) {
                        getWindow().getWindowManager().addCrossWindowBlurEnabledListener(windowBlurEnabledListener);
                    }
                    @Override
                    public void onViewDetachedFromWindow(View v) {
                        getWindow().getWindowManager().removeCrossWindowBlurEnabledListener(windowBlurEnabledListener);
                    }
                });
    }
    private void updateWindowForBlurs(boolean blursEnabled) {
        mWindowBackgroundDrawable.setAlpha(blursEnabled && mBackgroundBlurRadius > 0 ?
                mWindowBackgroundAlphaWithBlur : mWindowBackgroundAlphaNoBlur);
        getWindow().setDimAmount(blursEnabled && mBlurBehindRadius > 0 ?
                mDimAmountWithBlur : mDimAmountNoBlur);

        if (buildIsAtLeastS()) {
            // Set the window background blur and blur behind radii
            getWindow().setBackgroundBlurRadius(mBackgroundBlurRadius);
            getWindow().getAttributes().setBlurBehindRadius(mBlurBehindRadius);
            getWindow().setAttributes(getWindow().getAttributes());
        }
    }
    private static boolean buildIsAtLeastS() {
        return Build.VERSION.SDK_INT >= Build.VERSION_CODES.S;
    }
    private Point getScreenSize(Activity activity) {
        Point p = new Point();
        activity.getWindowManager().getDefaultDisplay().getSize(p);
        return p;
    }
    OnPositiveButtonClickListener onPositiveButtonClickListener;
    OnNegativeButtonClickListener onNegativeButtonClickListener;

    public void setOnPositiveButtonClickListener(String title, OnPositiveButtonClickListener onPositiveButtonClickListener) {
        setBtnPositive(title);
        this.onPositiveButtonClickListener = onPositiveButtonClickListener;
    }

    public void setOnNegativeButtonClickListener(String title, OnNegativeButtonClickListener onNegativeButtonClickListener) {
        setBtnNegative(title);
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
