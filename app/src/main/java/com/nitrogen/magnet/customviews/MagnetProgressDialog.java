package com.nitrogen.magnet.customviews;

import static com.nitrogen.magnet.utils.ExitMethod.DIALOG_EXIT;

import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.View;
import android.view.WindowManager;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;

import com.nitrogen.magnet.R;

import java.util.function.Consumer;
public class MagnetProgressDialog extends Dialog {
    public MagnetProgressDialog(@NonNull Context context) {
        super(context);
        mWindowBackgroundDrawable = context.getDrawable(R.drawable.bg_bottom_sheet);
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
        setContentView(R.layout.dialog_progress);
        getWindow().setBackgroundDrawableResource(R.drawable.bg_dialog);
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
    MagnetAlertDialog alertDialog;
  /*  @Override
    public void dismiss() {
        if (DIALOG_EXIT){
            super.dismiss();
        }else {
            alertDialog = new MagnetAlertDialog(getContext());
            alertDialog.setTitle("توقف!");
            alertDialog.setMessage("آیا میخواهید پردازش را متوقف کنید؟");
            alertDialog.setOnPositiveButtonClickListener("بله", new MagnetBottomSheet.OnPositiveButtonClickListener() {
                @Override
                public boolean onPositiveClickListener(View v) {
                    alertDialog.dismiss();
                    MagnetProgressDialog.super.dismiss();
                    return false;
                }
            });
            alertDialog.setOnNegativeButtonClickListener("خیر", new MagnetBottomSheet.OnNegativeButtonClickListener() {
                @Override
                public boolean onNegativeClickListener(View v) {
                    alertDialog.dismiss();
//                MagnetProgressDialog.super.dismiss();
                    return false;
                }
            });
            alertDialog.show();
        }
    }*/
}
