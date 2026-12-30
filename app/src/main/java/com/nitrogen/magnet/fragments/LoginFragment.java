package com.nitrogen.magnet.fragments;

import static com.nitrogen.magnet.utils.ExitMethod.DIALOG_EXIT;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatDelegate;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;

import com.nitrogen.magnet.MainActivity;
import com.nitrogen.magnet.R;
import com.nitrogen.magnet.customviews.MagnetFragment;
import com.nitrogen.magnet.customviews.MagnetProgressDialog;
import com.nitrogen.magnet.utils.FirstOpen;

public class LoginFragment extends MagnetFragment {

    AppCompatTextView btnLogin;
    AppCompatEditText inUsername,inPhone, inPassword;
    View view;
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        view = inflater.inflate(R.layout.fragment_login, container, false);

//            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
///*            window.getDecorView()
//                    .setSystemUiVisibility(View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR|
//                                    View.SYSTEM_UI_FLAG_LIGHT_NAVIGATION_BAR
//                    );*/
//                getActivity().getWindow().addFlags(WindowManager.LayoutParams.FLAG_DRAWS_SYSTEM_BAR_BACKGROUNDS);
//                getActivity().getWindow().setStatusBarColor(/*ColorDatabase.TRANSPARENT*/ContextCompat.getColor(getContext(), R.color.background));
//                getActivity().getWindow().setNavigationBarColor(ContextCompat.getColor(getContext(), R.color.background));
//            }

        inUsername = view.findViewById(R.id.in_username);
        inPhone = view.findViewById(R.id.in_phone);
        inPassword = view.findViewById(R.id.in_password);
        btnLogin = view.findViewById(R.id.btn_login);
        btnLogin.setOnClickListener((v) -> {
            String strUsername = inUsername.getText().toString();
            String strPhone = inPhone.getText().toString();
            String strPassword = inPassword.getText().toString();
            if (strUsername.isEmpty()||strPhone.isEmpty()||strPassword.isEmpty()){
                Toast.makeText(getContext(), "لطفا ورودی ها را پر کنید", Toast.LENGTH_SHORT).show();
                return;
            }
            FirstOpen open = new FirstOpen(getContext());
            SharedPreferences pref = getContext().getSharedPreferences("user-account" , Context.MODE_PRIVATE);
            pref.edit().putString("user-name",strUsername).putString("user-phone" , strPhone).putString("user-password",strPassword).apply();
            MagnetProgressDialog dialog = new MagnetProgressDialog(getContext());
            dialog.show();
            CountDownTimer timer = new CountDownTimer(5000,1000) {
                @Override
                public void onTick(long millisUntilFinished) {}
                @Override
                public void onFinish() {
                    DIALOG_EXIT = true;
                    dialog.dismiss();
                    open.setOpen(true);
                    startActivity(new Intent(getContext(), MainActivity.class));
                    getActivity().finish();
                }
            };
            timer.start();
        });
        return view;
    }
}