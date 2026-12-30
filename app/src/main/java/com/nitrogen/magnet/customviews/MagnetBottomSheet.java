package com.nitrogen.magnet.customviews;

import static android.content.Context.MODE_PRIVATE;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.View;
import android.view.WindowManager;
import android.widget.FrameLayout;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.content.ContextCompat;

import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.nitrogen.magnet.R;

import java.util.function.Consumer;

public class MagnetBottomSheet extends BottomSheetDialog {
    public MagnetBottomSheet(@NonNull Context context) {
        super(context);
        init(context);
//        setCanceledOnTouchOutside(false);
    }

    public MagnetBottomSheet(@NonNull Context context, int theme) {
        super(context, theme);
        init(context);
    }
    String title, message, btnPositive, btnNegative;
    int icon, banner;
    AppCompatTextView txtTitle, txtMessage, txtBtnPositive, txtBtnNegative, txtBtnNotural;
    AppCompatImageView imgIcon, imgBanner;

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

    public AppCompatImageView getImgBanner() {
        return imgBanner;
    }

    FrameLayout childLayer;
    MagnetProgressDialog dialog;

    private void init(Context ctx) {
        mWindowBackgroundDrawable = ctx.getDrawable(R.drawable.bg_bottom_sheet);
        if (buildIsAtLeastS()) {
//            getWindow().setBackgroundDrawable(mWindowBackgroundDrawable);
            // Enable blur behind. This can also be done in xml with R.attr#windowBlurBehindEnabled
            getWindow().addFlags(WindowManager.LayoutParams.FLAG_BLUR_BEHIND);
            // Register a listener to adjust window UI whenever window blurs are enabled/disabled
            setupWindowBlurListener();
        } else {
            // Window blurs are not available prior to Android S
            updateWindowForBlurs(false /* blursEnabled */);
        }
        getWindow().addFlags(WindowManager.LayoutParams.FLAG_DIM_BEHIND);
        // Enable dim. This can also be done in xml, see R.attr#backgroundDimEnabled
        setContentView(R.layout.bottom_sheet_alert);
        dialog = new MagnetProgressDialog(ctx);
        imgIcon = findViewById(R.id.icon);
        imgIcon.setImageTintList(ColorStateList.valueOf(ContextCompat.getColor(ctx, R.color.text_subtitle)));
        imgBanner = findViewById(R.id.img_banner);
        txtTitle = findViewById(R.id.title);
        txtMessage = findViewById(R.id.description);
        txtBtnPositive = findViewById(R.id.ok);
        txtBtnNegative = findViewById(R.id.cancel);
//        txtBtnNotural = binding.notral;
        childLayer = findViewById(R.id.child_layout);
        imgIcon.setVisibility(View.GONE);
        txtTitle.setVisibility(View.GONE);
        txtMessage.setVisibility(View.GONE);
        txtBtnPositive.setVisibility(View.GONE);
        txtBtnNegative.setVisibility(View.GONE);
        imgBanner.setVisibility(View.GONE);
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

    public void setChildLayout(View child) {
        childLayer.removeAllViews();
        childLayer.addView(child);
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

    public int getBanner() {
        return banner;
    }

    public void setBanner(int banner) {
        imgBanner.setVisibility(View.VISIBLE);
        imgBanner.setImageResource(banner);
        this.banner = banner;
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
