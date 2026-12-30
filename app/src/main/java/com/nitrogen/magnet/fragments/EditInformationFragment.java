package com.nitrogen.magnet.fragments;

import static com.nitrogen.magnet.utils.ExitMethod.ACTIVITY_EXIT;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.content.ContextCompat;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.nitrogen.magnet.R;
import com.nitrogen.magnet.StartActivity;
import com.nitrogen.magnet.customviews.MagnetAlertDialog;
import com.nitrogen.magnet.customviews.MagnetFragment;

public class EditInformationFragment extends MagnetFragment {

    private static final String ARG_PARAM1 = "param1";
    private static final String ARG_PARAM2 = "param2";

    // TODO: Rename and change types of parameters
    private String mParam1;
    private String mParam2;

    public EditInformationFragment() {
        // Required empty public constructor
    }
    public static EditInformationFragment newInstance(String param1, String param2) {
        EditInformationFragment fragment = new EditInformationFragment();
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
    AppCompatTextView btnLogout;
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        view = inflater.inflate(R.layout.fragment_edit_information, container, false);
        btnLogout = view.findViewById(R.id.btn_logout);
        btnLogout.setOnClickListener(v -> {
            MagnetAlertDialog bottomSheet = new MagnetAlertDialog(getActivity());
            bottomSheet.setTitle("خروج از حساب");
            bottomSheet.setMessage("مطمئنی میخوای از حساب کاربری خودت خارج بشی؟");
            bottomSheet.setIcon(R.drawable.ic_logout);
            bottomSheet.setIconTint(ContextCompat.getColor(getContext(),R.color.text_title));
            bottomSheet.setPositiveColor(ContextCompat.getColor(getContext(),R.color.alert));
            bottomSheet.setOnPositiveButtonClickListener("بله", new MagnetAlertDialog.OnPositiveButtonClickListener() {
                @Override
                public boolean onPositiveClickListener(View v) {
                    ACTIVITY_EXIT = true;
                    getContext().getSharedPreferences("first-open", Context.MODE_PRIVATE).edit().putBoolean("is-open", false).apply();
                    bottomSheet.dismiss();
                    startActivity(new Intent(getContext(), StartActivity.class));
                    getActivity().finish();
                    return false;
                }
            });
            bottomSheet.setOnNegativeButtonClickListener("خیر", new MagnetAlertDialog.OnNegativeButtonClickListener() {
                @Override
                public boolean onNegativeClickListener(View v) {
                    bottomSheet.dismiss();
                    return false;
                }
            });
            bottomSheet.show();
        });
        return view;
    }
}