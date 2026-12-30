package com.nitrogen.magnet.fragments;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.Fragment;
import androidx.navigation.Navigation;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.nitrogen.magnet.R;
import com.nitrogen.magnet.adapters.NotifAdapter;
import com.nitrogen.magnet.adapters.MagnetDefAdapter;
import com.nitrogen.magnet.customviews.MagnetFragment;
import com.nitrogen.magnet.dialogs.MagnetUserNavBottomSheet;

/**
 * A simple {@link Fragment} subclass.
 * Use the {@link DashboardFragment#newInstance} factory method to
 * create an instance of this fragment.
 */
public class DashboardFragment extends MagnetFragment {

    // TODO: Rename parameter arguments, choose names that match
    // the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
    private static final String ARG_PARAM1 = "param1";
    private static final String ARG_PARAM2 = "param2";

    // TODO: Rename and change types of parameters
    private String mParam1;
    private String mParam2;

    public DashboardFragment() {
        // Required empty public constructor
    }

    /**
     * Use this factory method to create a new instance of
     * this fragment using the provided parameters.
     *
     * @param param1 Parameter 1.
     * @param param2 Parameter 2.
     * @return A new instance of fragment DashboardFragment.
     */
    // TODO: Rename and change types and number of parameters
    public static DashboardFragment newInstance(String param1, String param2) {
        DashboardFragment fragment = new DashboardFragment();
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
    SharedPreferences pref;
    NotifAdapter adapter;
    RecyclerView recyclerView;
    AppCompatTextView tvAlert;
    ImageView btnNotif, btnMenu;
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        view = inflater.inflate(R.layout.fragment_home, container, false);
        btnMenu = view.findViewById(R.id.btn_menu);
        btnMenu.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                MagnetUserNavBottomSheet navBottomSheet = new MagnetUserNavBottomSheet(getContext());
                navBottomSheet.show();
            }
        });
        btnNotif = view.findViewById(R.id.btn_notif);
        btnNotif.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Navigation.findNavController(v).navigate(R.id.action_dashboardFragment_to_notifFragment);
            }
        });
        tvAlert = view.findViewById(R.id.tv_alert);
        recyclerView = view.findViewById(R.id.recycler_view);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext(),LinearLayoutManager.VERTICAL,false));
        adapter = new NotifAdapter();
        pref = getActivity().getSharedPreferences("user-account", Context.MODE_PRIVATE);
        if (!pref.getBoolean("taxi-is-on",false)){
//            tvAlert.setVisibility(View.VISIBLE);
            tvAlert.setText("برای نمایش این بخش، نیاز به فعال کردن مگنت خود دارید.");
            recyclerView.setVisibility(View.VISIBLE);
            recyclerView.setAdapter(new MagnetDefAdapter());
        }else {
//            tvAlert.setVisibility(View.GONE);
            tvAlert.setText("این بخش سفر های کاربران مکنت را نمایش میدهد.");
            recyclerView.setVisibility(View.VISIBLE);
            recyclerView.setAdapter(adapter);
        }
        return view;

    }
}