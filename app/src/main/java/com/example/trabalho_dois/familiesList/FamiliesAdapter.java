package com.example.trabalho_dois.familiesList;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.trabalho_dois.R;

import java.util.List;

public class FamiliesAdapter extends RecyclerView.Adapter<FamiliesAdapter.FamilyViewHolder> {

    private Context context;
    private List<Families> familyList;

    public FamiliesAdapter(Context context, List<Families> list) {
        this.context = context;
        this.familyList = list;
    }

    @NonNull
    @Override
    public FamilyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_families, parent, false);
        return new FamilyViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull FamilyViewHolder holder, int position) {
        Families family = familyList.get(position);

        holder.familyName.setText(family.getFamilyName());

        // Configuração do RecyclerView Aninhado (Membros)
        MembersAdapter memberAdapter = new MembersAdapter(family.getMembersNames());
        holder.recyclerMembers.setLayoutManager(new LinearLayoutManager(context, LinearLayoutManager.HORIZONTAL, false));
        holder.recyclerMembers.setHasFixedSize(true);
        holder.recyclerMembers.setAdapter(memberAdapter);
    }

    @Override
    public int getItemCount() {
        return familyList.size();
    }

    public static class FamilyViewHolder extends RecyclerView.ViewHolder {
        private TextView familyName;
        private RecyclerView recyclerMembers;

        public FamilyViewHolder(@NonNull View itemView) {
            super(itemView);
            familyName = itemView.findViewById(R.id.familie_title);
            recyclerMembers = itemView.findViewById(R.id.recycler_members_family);
        }
    }
}
