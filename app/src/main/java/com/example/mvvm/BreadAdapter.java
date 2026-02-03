package com.example.mvvm;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class BreadAdapter extends RecyclerView.Adapter<BreadAdapter.ViewHolder> {
    private List<BreadItem> breadItems;

    public void setList(List<BreadItem> items) {
        this.breadItems = items;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_bread, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        BreadItem item = breadItems.get(position);
        holder.nameTxt.setText(item.getName());
        holder.priceTxt.setText(item.getPrice());
        holder.breadImg.setImageResource(item.getImageRes());
        holder.descriptionTxt.setText(item.getDescription());
    }

    @Override
    public int getItemCount() {
        return breadItems == null ? 0 : breadItems.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView nameTxt, priceTxt, descriptionTxt;
        ImageView breadImg;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            nameTxt = itemView.findViewById(R.id.nameTxt);
            priceTxt = itemView.findViewById(R.id.priceTxt);
            breadImg = itemView.findViewById(R.id.breadImage);
            descriptionTxt = itemView.findViewById(R.id.breadDescription);
        }
    }
}