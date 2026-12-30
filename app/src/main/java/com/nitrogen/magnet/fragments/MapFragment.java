package com.nitrogen.magnet.fragments;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.Point;
import android.graphics.Typeface;
import android.net.IpSecManager;
import android.os.Build;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;

import android.os.Handler;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.Display;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.CompoundButton;
import android.widget.TextView;

import com.getkeepsafe.taptargetview.TapTarget;
import com.getkeepsafe.taptargetview.TapTargetSequence;
import com.getkeepsafe.taptargetview.TapTargetView;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.SupportMapFragment;

import com.google.android.material.checkbox.MaterialCheckBox;
import com.nitrogen.magnet.MainActivity;
import com.nitrogen.magnet.R;
import com.nitrogen.magnet.customviews.MagnetBottomSheet;
import com.nitrogen.magnet.customviews.MagnetFragment;
import com.nitrogen.magnet.customviews.MagnetProgressDialog;
import com.nitrogen.magnet.dialogs.MagnetUserNavBottomSheet;

public class MapFragment extends MagnetFragment {
    View view;
    WebView webView;
        MaterialCheckBox btnTaxiOnOff;
    int isExpanded = 0;
    public static boolean isOpen;
    TextView tvAlert;
    AppCompatImageView imgProfile, btnMenu;
    Handler mh = new Handler();
    Runnable run;
    SharedPreferences pref;
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        view = inflater.inflate(R.layout.fragment_map, container, false);
        pref = getActivity().getSharedPreferences("user-account" , Context.MODE_PRIVATE);
        imgProfile = view.findViewById(R.id.img_profile);
        btnMenu = view.findViewById(R.id.btn_menu);
        btnMenu.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                MagnetUserNavBottomSheet navBottomSheet = new MagnetUserNavBottomSheet(getContext());
                navBottomSheet.show();
            }
        });
        webView = view.findViewById(R.id.map);
        tvAlert = view.findViewById(R.id.tv_alert);
        webView.getSettings().setJavaScriptEnabled(true);
        webView.setWebViewClient(new WebViewClient());
        webView.loadUrl("https://www.google.com/maps/");
        btnTaxiOnOff = view.findViewById(R.id.btn_taxi_on_off);
        tvAlert.getLayoutParams().height = 1;
        String hi = "";
        int textSize = 12;
        run = new Runnable() {
            @Override
            public void run() {
                animAlert(hi, textSize, 200);
                btnTaxiOnOff.setEnabled(true);
            }
        };
        tvAlert.setTextSize(textSize);
        tvAlert.setText(hi);
        btnTaxiOnOff.setChecked(!pref.getBoolean("taxi-is-on",false)?false:true);
        btnTaxiOnOff.setText(!pref.getBoolean("taxi-is-on",false)?"خاموش":"روشن");
        btnTaxiOnOff.setTextColor(!pref.getBoolean("taxi-is-on",false)? ContextCompat.getColor(getContext(),R.color.alert):ContextCompat.getColor(getContext(),R.color.success));
        btnTaxiOnOff.setButtonTintList(!pref.getBoolean("taxi-is-on",false)? ColorStateList.valueOf(Color.parseColor("#eb5757")):ColorStateList.valueOf(Color.parseColor("#00cc99")));
        btnTaxiOnOff.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                MagnetBottomSheet bottomSheet = new MagnetBottomSheet(getContext());
                bottomSheet.setTitle("خاموش کردن!");
                bottomSheet.setMessage("مطمئنی میخوای مگنت رو خاموش کنی؟");
                bottomSheet.setIcon(R.drawable.ic_support);
                bottomSheet.setOnPositiveButtonClickListener("آره",new MagnetBottomSheet.OnPositiveButtonClickListener() {
                    @Override
                    public boolean onPositiveClickListener(View v) {
                        setButtonOnOff(isChecked, hi, textSize);

                        return false;
                    }
                });
                bottomSheet.setOnNegativeButtonClickListener("نه", new MagnetBottomSheet.OnNegativeButtonClickListener() {
                    @Override
                    public boolean onNegativeClickListener(View v) {
                        bottomSheet.dismiss();
                        return false;
                    }
                });
                setButtonOnOff(isChecked, hi, textSize);
            }
        });
        if (!pref.getBoolean("is-helper",false)){
            new TapTargetSequence(getActivity())
                    .targets(
                            TapTarget.forView(imgProfile,
                                            "صفحه راننده",
                                            "از این قسمت میشود اطلاعات خود را مشاهده و ویرایش کرد.")
                                    // All options below are optional
                                    .outerCircleColor(R.color.gray)      // Specify a color for the outer circle
//                        .outerCircleAlpha(0.96f)            // Specify the alpha amount for the outer circle
                                    .drawShadow(true)
                                    .targetCircleColor(R.color.white)   // Specify a color for the target circle
                                    .titleTextSize(24)                  // Specify the size (in sp) of the title text
                                    .titleTextColor(R.color.yellow_700)      // Specify the color of the title text
                                    .descriptionTextSize(18)
                                    .descriptionTextColor(R.color.text_subtitle)  // Specify the color of the description text
                                    .cancelable(false)                 // Whether to tint the target view's color
                                    .transparentTarget(true),
                            TapTarget.forView(btnTaxiOnOff,
                                            "روشن/خاموش",
                                            "اگر این دکمه در حالت روشن قرار داشته باشد شما میتوانید درخواست سفر کاربران مگنت را ببینید و سفرشان را رد یا قبول کنید.")
                                    .outerCircleColor(R.color.gray)      // Specify a color for the outer circle
                                    .drawShadow(true)
                                    .cancelable(false)
                                    .targetCircleColor(R.color.white)   // Specify a color for the target circle
                                    .titleTextSize(24)
                                    .titleTextColor(R.color.yellow_700)      // Specify the color of the title text
                                    .descriptionTextSize(18)            // Specify the size (in sp) of the description text
                                    .descriptionTextColor(R.color.text_subtitle)  // Specify the color of the description text
                                    .transparentTarget(true))
                    .listener(new TapTargetSequence.Listener() {
                        @Override
                        public void onSequenceFinish() {
                            pref.edit().putBoolean("is-helper", true).apply();
                        }

                        @Override
                        public void onSequenceStep(TapTarget lastTarget, boolean targetClicked) {
                        }

                        @Override
                        public void onSequenceCanceled(TapTarget lastTarget) {
                            // Boo
                        }
                    }).start();
        }
        return view;
    }

    private void setButtonOnOff(boolean isChecked, String hi, int textSize) {
        pref.edit().putBoolean("taxi-is-on", isChecked).apply();
        btnTaxiOnOff.setEnabled(false);
        btnTaxiOnOff.setText(!isChecked ?"خاموش":"روشن");
        btnTaxiOnOff.setTextColor(!isChecked ? ContextCompat.getColor(getContext(),R.color.alert):ContextCompat.getColor(getContext(),R.color.success));
        btnTaxiOnOff.setButtonTintList(!isChecked ? ColorStateList.valueOf(Color.parseColor("#eb5757")):ColorStateList.valueOf(Color.parseColor("#00cc99")));
        tvAlert.setText(!isChecked ?"اکنون مگنت برای شما غیرفعال شده.":"اکنون مگنت برای شما فعال شده است.");
        tvAlert.setTextColor(!isChecked ? ContextCompat.getColor(getContext(),R.color.alert):ContextCompat.getColor(getContext(),R.color.success));
        animAlert(hi, textSize, 300);
        mh.postDelayed(run,3000);
    }

    private void animAlert(String hi, int textSize, int duration) {
        int answerTextViewHeight = height(getContext(), hi, Typeface.DEFAULT, textSize, dp2px(tvAlert.getHeight() * 25, getContext()));
        if (isExpanded == 0) {
// Calculate the height of the Answer Text
            answerTextViewHeight = 150;
            changeViewSizeWithAnimation(tvAlert, answerTextViewHeight, duration);
            isExpanded = answerTextViewHeight;
            isOpen = true;
        } else {
            changeViewSizeWithAnimation(tvAlert, 0, duration);
            isExpanded = 0;
            isOpen = false;
        }
    }

    private Point getScreenSize(Activity activity) {
        Point p = new Point();
        activity.getWindowManager().getDefaultDisplay().getSize(p);
        return p;
    }

    private void changeDialogSize(Dialog dialog) {
        Point scrSize = getScreenSize(getActivity());
        if (dialog.getWindow() != null) {
            dialog.getWindow().setLayout((int) (0.7 * scrSize.x), ViewGroup.LayoutParams.WRAP_CONTENT);
        }
    }

    private void changeViewSizeWithAnimation(View view, int viewSize, long duration) {
        int startViewSize = view.getMeasuredHeight();
        int endViewSize = 0;
        if (viewSize < startViewSize) {
            endViewSize = viewSize;
        } else {
            endViewSize = view.getMeasuredHeight() + viewSize;
        }
        ValueAnimator valueAnimator = ValueAnimator.ofInt(startViewSize, endViewSize);
        valueAnimator.setDuration(duration);
        valueAnimator.addUpdateListener((ValueAnimator animation) -> {
            int animatedValue = (int) valueAnimator.getAnimatedValue();
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            layoutParams.height = animatedValue;
            view.setLayoutParams(layoutParams);
        });
        valueAnimator.start();
    }

    private int dp2px(float dpValue, Context ctx) {
        float scale = ctx.getResources().getDisplayMetrics().density;
        return ((int) (dpValue * scale + 0.2f));
    }

    private int getDeviceWidth(Context ctx) {
        int widthPixels = 0;
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
            DisplayMetrics displayMetrics = new DisplayMetrics();
            Display display = ctx.getDisplay();
            display.getRealMetrics(displayMetrics);
            widthPixels = displayMetrics.widthPixels;
        } else {
            WindowManager wm = (WindowManager) ctx.getSystemService(Context.WINDOW_SERVICE);
            DisplayMetrics displayMetrics = new DisplayMetrics();
            wm.getDefaultDisplay().getMetrics(displayMetrics);
            widthPixels = displayMetrics.widthPixels;
        }
        return widthPixels;
    }

    private int height(Context ctx, String text, Typeface typeface, int textSize, int padding) {
        AppCompatTextView textView = new AppCompatTextView(ctx);
        textView.setTextSize(TypedValue.COMPLEX_UNIT_SP, textSize);
//        textView.setPadding(padding, padding, padding, padding);
        textView.setTypeface(typeface);
//        textView.setText(text);
        int mMeasureSpecWidth = View.MeasureSpec.makeMeasureSpec(getDeviceWidth(ctx), View.MeasureSpec.AT_MOST);
        int mMeasureSpecHeight = View.MeasureSpec.makeMeasureSpec(0, View.MeasureSpec.UNSPECIFIED);
        textView.measure(mMeasureSpecWidth, mMeasureSpecHeight);
        return textView.getMeasuredHeight();
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        mh.removeCallbacks(run);
    }
}