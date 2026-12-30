package com.nitrogen.magnet.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.navigation.Navigation;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.nitrogen.magnet.R;
import com.nitrogen.magnet.customviews.MagnetBottomSheet;
import com.nitrogen.magnet.dialogs.PassengerDialog;

public class NotifAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {



    @NonNull
    @Override
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new ViewHolder1(LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_notif,parent,false));
    }
    @Override
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
    }
    @Override
    public int getItemCount() {
        return 9;
    }
    @Override
    public int getItemViewType(int position) {
        return super.getItemViewType(position);
    }

    class ViewHolder1 extends RecyclerView.ViewHolder{
        LinearLayout btnRoot;
        TextView btnAccept;
        public ViewHolder1(@NonNull View itemView) {
            super(itemView);
            btnRoot = itemView.findViewById(R.id.btn_root);
            btnAccept = itemView.findViewById(R.id.btn_accept);
            btnAccept.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    MagnetBottomSheet bottomSheet = new MagnetBottomSheet(itemView.getContext());
                    bottomSheet.setIcon(R.drawable.ic_question);
                    bottomSheet.setTitle("قبول کردن");
                    bottomSheet.setMessage("آیا این سفر با جزئیات نمایش داده شده را قبول میکنی؟");
                    bottomSheet.setOnPositiveButtonClickListener("آره", new MagnetBottomSheet.OnPositiveButtonClickListener() {
                        @Override
                        public boolean onPositiveClickListener(View v) {
//                            Navigation.findNavController(v).navigate(R.id.action_dashboardFragment_to_mapFragment);
                            bottomSheet.dismiss();
                            return false;
                        }
                    });
                    bottomSheet.setOnNegativeButtonClickListener("تمایلی ندارم", new MagnetBottomSheet.OnNegativeButtonClickListener() {
                        @Override
                        public boolean onNegativeClickListener(View v) {
                            bottomSheet.dismiss();
                            return false;
                        }
                    });
                    bottomSheet.show();

                }
            });
            btnRoot.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    PassengerDialog dialog = new PassengerDialog(itemView.getContext());
                    dialog.show();
                }
            });
        }
        public void fill(){

        }
    }
}
