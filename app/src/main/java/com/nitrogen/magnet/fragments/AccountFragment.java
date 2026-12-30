package com.nitrogen.magnet.fragments;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatDelegate;
import androidx.appcompat.widget.AppCompatCheckBox;
import androidx.fragment.app.Fragment;
import androidx.navigation.Navigation;

import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.PopupMenu;
import android.widget.PopupWindow;
import android.widget.TextView;

import com.google.android.material.checkbox.MaterialCheckBox;
import com.nitrogen.magnet.R;
import com.nitrogen.magnet.customviews.MagnetFragment;

public class AccountFragment extends MagnetFragment {

    private static final String ARG_PARAM1 = "param1";
    private static final String ARG_PARAM2 = "param2";

    // TODO: Rename and change types of parameters
    private String mParam1;
    private String mParam2;

    public AccountFragment() {
        // Required empty public constructor
    }
    public static AccountFragment newInstance(String param1, String param2) {
        AccountFragment fragment = new AccountFragment();
        Bundle args = new Bundle();
        args.putString(ARG_PARAM1, param1);
        args.putString(ARG_PARAM2, param2);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            mParam1 = getArguments().getString(ARG_PARAM1);
            mParam2 = getArguments().getString(ARG_PARAM2);
        }

    }

    View view;
    TextView tvName, tvState, tvRating, btnIncentive,btnSupport,btnQuestion,btnSaved,btnFavorite;
    MaterialCheckBox btnTheme;
    LinearLayout btnEditInfo;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        view = inflater.inflate(R.layout.fragment_account, container, false);
        btnTheme = view.findViewById(R.id.btn_theme);
        btnIncentive = view.findViewById(R.id.btn_incentive_plan);
        btnSupport = view.findViewById(R.id.btn_support);
        btnQuestion = view.findViewById(R.id.btn_question);
        SharedPreferences pref = getActivity().getSharedPreferences("user-account", Context.MODE_PRIVATE);
        btnTheme.setOnLongClickListener(new View.OnLongClickListener() {
            @Override
            public boolean onLongClick(View v) {

                PopupMenu menu = new PopupMenu(getContext(),v);
                menu.inflate(R.menu.theme);
                menu.setOnMenuItemClickListener(new PopupMenu.OnMenuItemClickListener() {
                    @Override
                    public boolean onMenuItemClick(MenuItem item) {
                        int id = item.getItemId();
                        pref.edit().putInt("ui-theme", (id == R.id.light) ? 1 : (id == R.id.night) ? 2 : -1).apply();
                        AppCompatDelegate.setDefaultNightMode(
                                (((id == R.id.light) ? AppCompatDelegate.MODE_NIGHT_NO :
                                        ((id == R.id.night) ? AppCompatDelegate.MODE_NIGHT_YES : AppCompatDelegate.MODE_NIGHT_FOLLOW_SYSTEM))));
                        return false;
                    }
                });
//                menu.show();
                return false;
            }
        });
        btnTheme.setChecked(
                (pref.getInt("ui-theme", 1) == 1 ? true : (pref.getInt("ui-theme", 2) == 2 ? false :
                        (AppCompatDelegate.getDefaultNightMode() == AppCompatDelegate.MODE_NIGHT_NO ? true : false))));
        btnTheme.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                pref.edit().putInt("ui-theme", isChecked ? 1 : !isChecked ? 2 : -1).apply();
                AppCompatDelegate.setDefaultNightMode(
                        ((pref.getInt("ui-theme", -1) == 1 ? AppCompatDelegate.MODE_NIGHT_NO :
                                (pref.getInt("ui-theme", -1) == 2 ? AppCompatDelegate.MODE_NIGHT_YES : AppCompatDelegate.MODE_NIGHT_FOLLOW_SYSTEM))));
            }
        });
        tvName = view.findViewById(R.id.tv_name);
        tvState = view.findViewById(R.id.tv_state);
        tvRating = view.findViewById(R.id.tv_rating);
        btnEditInfo = view.findViewById(R.id.btn_about);
        btnEditInfo.setOnClickListener((v) -> {
            Navigation.findNavController(v).navigate(R.id.action_accountFragment_to_editInformationFragment);
        });
        btnIncentive.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Navigation.findNavController(v).navigate(R.id.action_accountFragment_to_incentivePlanFragment);
            }
        });
        btnQuestion.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Navigation.findNavController(v).navigate(R.id.action_accountFragment_to_questionFragment);
            }
        });
        btnSupport.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Navigation.findNavController(v).navigate(R.id.action_accountFragment_to_suportFragment);
            }
        });
        tvName.setText(getActivity().getSharedPreferences("user-account", Context.MODE_PRIVATE).getString("user-name", "کاربرمهمان"));
        tvState.setText(getActivity().getSharedPreferences("user-account", Context.MODE_PRIVATE).getString("user-phone", ""));
        return view;
    }
}