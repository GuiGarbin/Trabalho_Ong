package com.example.trabalho_dois.necessityList;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.trabalho_dois.R;

import java.text.SimpleDateFormat;
import java.util.List;
import java.util.Locale;

public class NecessityAdapter extends RecyclerView.Adapter<NecessityAdapter.NecessityViewHolder> {

    private Context context;
    private List<Necessity> necessityList;
    private ClickListenerNecessity listenerNecessity;
    private final SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy", Locale.getDefault());

    public NecessityAdapter(Context context, List<Necessity> list, ClickListenerNecessity listenerNecessity){
        this.context = context;
        this.necessityList = list;
        this.listenerNecessity = listenerNecessity;
    }

    @NonNull
    @Override
    public NecessityViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View itemNecessity = LayoutInflater.from(context).inflate(R.layout.item_recycler_necessity, parent, false);
        return new NecessityViewHolder(itemNecessity);
    }

    @Override
    public void onBindViewHolder(@NonNull NecessityViewHolder holder, int position) {
        Necessity necessity = necessityList.get(position);
        holder.name.setText(necessity.getName());
        String dateTextString = dateFormat.format(necessity.getDate());
        holder.date.setText(dateTextString);
        holder.urgencyLevel.setText(String.valueOf(necessity.getUrgencyLevel()));
        holder.quantity.setText(String.valueOf(necessity.getQuantity()));

        holder.itemView.setOnClickListener(v -> {
            if (listenerNecessity != null) {
                listenerNecessity.onClickListenerNecessity(necessity);
            }
        });
    }

    @Override
    public int getItemCount() {
        return necessityList.size();
    }

    public static class NecessityViewHolder extends RecyclerView.ViewHolder {
        private TextView name;
        private TextView urgencyLevel;
        private TextView quantity;
        private TextView date;

        public NecessityViewHolder(@NonNull View itemView) {
            super(itemView);
            name = itemView.findViewById(R.id.name_item_necessity);
            urgencyLevel = itemView.findViewById(R.id.item_level_urgency);
            date = itemView.findViewById(R.id.date_item_necessity);
            quantity = itemView.findViewById(R.id.item_quantity);
        }
    }
}
