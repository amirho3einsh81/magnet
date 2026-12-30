package com.nitrogen.magnet.dialogs;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.View;
import android.view.WindowManager;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.core.content.ContextCompat;

import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.nitrogen.magnet.R;

import java.util.function.Consumer;

public class MagnetUserNavBottomSheet extends BottomSheetDialog {
    public MagnetUserNavBottomSheet(@NonNull Context context) {
        super(context);
        init(context);
    }

    public MagnetUserNavBottomSheet(@NonNull Context context, int theme) {
        super(context, theme);
        init(context);
    }

    private void init(Context context) {
//        setCanceledOnTouchOutside(false);
        mWindowBackgroundDrawable = context.getDrawable(R.drawable.bg_bottom_sheet);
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
        // Enable dim. This can also be done in xml, see R.attr#backgroundDimEnabled
        getWindow().addFlags(WindowManager.LayoutParams.FLAG_DIM_BEHIND);
        setContentView(R.layout.bottom_sheet_user_nav);
//        getWindow().setBackgroundDrawableResource(R.drawable.bg_bottom_sheet);
//        getWindow().setStatusBarColor(ContextCompat.getColor(getContext(),R.color.background));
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
}
