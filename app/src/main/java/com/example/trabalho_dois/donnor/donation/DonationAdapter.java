package com.example.trabalho_dois.donnor.donation;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.trabalho_dois.R;
import com.example.trabalho_dois.necessityList.ClickListenerNecessity;

import java.util.List;

public class DonationAdapter extends RecyclerView.Adapter<DonationAdapter.DonationViewHolder> {

    private Context context;
    private List<Donation> donationList;
    private ClickListenerDonation listenerDonation;

    public DonationAdapter(Context context, List<Donation> list, ClickListenerDonation listenerDonation){
        this.context = context;
        this.donationList = list;
        this.listenerDonation = listenerDonation;
    }

    @NonNull
    @Override
    public DonationAdapter.DonationViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View itemNecessity = LayoutInflater.from(context).inflate(R.layout.item_recycler_necessity, parent, false);
        return new DonationAdapter.DonationViewHolder(itemNecessity);
    }

    @Override
    public void onBindViewHolder(@NonNull DonationAdapter.DonationViewHolder holder, int position) {
        Donation donation = donationList.get(position);
        holder.name.setText(donation.getName());
        holder.quantity.setText(String.valueOf(donation.getQuantity()));

        holder.itemView.setOnClickListener(v -> {
            if (listenerDonation != null) {
                listenerDonation.onClickListenerDonation(donation);
            }
        });
    }

    @Override
    public int getItemCount() {
        return donationList.size();
    }

    public static class DonationViewHolder extends RecyclerView.ViewHolder {
        private TextView name;
        private TextView quantity;

        public DonationViewHolder(@NonNull View itemView) {
            super(itemView);
            name = itemView.findViewById(R.id.name_item_necessity);
            quantity = itemView.findViewById(R.id.item_level_urgency);
        }
    }
}
