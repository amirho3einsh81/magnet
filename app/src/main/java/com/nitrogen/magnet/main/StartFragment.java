package com.nitrogen.magnet.main;

import android.content.Intent;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.navigation.Navigation;

import com.nitrogen.magnet.MainActivity;
import com.nitrogen.magnet.R;
import com.nitrogen.magnet.utils.FirstOpen;

public class StartFragment extends Fragment {

    private MainViewModel mViewModel;

    public static StartFragment newInstance() {
        return new StartFragment();
    }

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        mViewModel = new ViewModelProvider(this).get(MainViewModel.class);
        // TODO: Use the ViewModel
    }

    View view;
    AppCompatImageView magnet;
    Handler mainHandler = new Handler();
    Runnable run;
    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        view = inflater.inflate(R.layout.fragment_start, container, false);
        magnet = view.findViewById(R.id.magnet);
        magnet.animate().rotation(1).translationY(1).scaleX(1).scaleY(1).alpha(1).setDuration(1000).start();
        run = new Runnable() {
            @Override
            public void run() {
                //                startActivity(new Intent(StartActivity.this, MainActivity.class));
                FirstOpen open = new FirstOpen(getContext());
                if (open.isOpen()) {
                    startActivity(new Intent(getContext(), MainActivity.class));
                    getActivity().finish();
                } else {
                    Navigation.findNavController(view).navigate(R.id.startFragment_to_loginFragment);
                }
            }
        };
        mainHandler.postDelayed(run,3000);
        return view;
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        mainHandler.removeCallbacks(run);
    }

    @Override
    public void onStop() {
        super.onStop();
        mainHandler.removeCallbacks(run);
    }
}