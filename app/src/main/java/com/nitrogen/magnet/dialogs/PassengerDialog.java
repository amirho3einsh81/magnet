package com.nitrogen.magnet.dialogs;

import static com.google.android.material.resources.MaterialResources.getDrawable;

import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.navigation.Navigation;

import com.nitrogen.magnet.R;
import com.nitrogen.magnet.customviews.MagnetBottomSheet;

import java.util.function.Consumer;


public class PassengerDialog extends Dialog {
    public PassengerDialog(@NonNull Context context) {
        super(context);
        setContentView(R.layout.dialog_passenger);
        getWindow().setBackgroundDrawableResource(R.drawable.bg_dialog);
//        setCanceledOnTouchOutside(false);
        mWindowBackgroundDrawable = context.getDrawable(R.drawable.bg_fill);
        if (buildIsAtLeastS()) {
            getWindow().setBackgroundDrawable(mWindowBackgroundDrawable);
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

        TextView btnAccept = findViewById(R.id.btn_accept);
        TextView btnIgnored = findViewById(R.id.btn_ignored);
        btnAccept.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                MagnetBottomSheet bottomSheet = new MagnetBottomSheet(context);
                bottomSheet.setIcon(R.drawable.ic_question);
                bottomSheet.setTitle("قبول کردن");
                bottomSheet.setMessage("آیا این سفر با جزئیات نمایش داده شده را قبول میکنی؟");
                bottomSheet.setOnPositiveButtonClickListener("آره", new MagnetBottomSheet.OnPositiveButtonClickListener() {
                    @Override
                    public boolean onPositiveClickListener(View v) {
//                        Navigation.findNavController(v).navigate(R.id.action_dashboardFragment_to_mapFragment);
                        bottomSheet.dismiss();
                        dismiss();
                        return false;
                    }
                });
                bottomSheet.setOnNegativeButtonClickListener("تمایلی ندارم", new MagnetBottomSheet.OnNegativeButtonClickListener() {
                    @Override
                    public boolean onNegativeClickListener(View v) {
                        bottomSheet.dismiss();
                        dismiss();
                        return false;
                    }
                });
                bottomSheet.show();
//                dismiss();
            }
        });
        btnIgnored.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dismiss();
            }
        });
    }
    private final int mBackgroundBlurRadius = 80;
    private final int mBlurBehindRadius = 20;
    private final float mDimAmountWithBlur = 0.1f;
    private final float mDimAmountNoBlur = 0.4f;
    private final int mWindowBackgroundAlphaWithBlur = 170;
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
