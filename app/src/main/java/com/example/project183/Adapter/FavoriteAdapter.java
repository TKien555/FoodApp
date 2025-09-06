package com.example.project183.Adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.bumptech.glide.load.resource.bitmap.CenterCrop;
import com.bumptech.glide.load.resource.bitmap.RoundedCorners;
import com.example.project183.Domain.Foods;
import com.example.project183.Helper.FavoriteManager;
import com.example.project183.R;

import java.util.List;

public class FavoriteAdapter extends RecyclerView.Adapter<FavoriteAdapter.ViewHolder> {
    private List<Foods> list;
    private FavoriteManager favoriteManager;
    private Runnable onFavoriteChanged;

    public FavoriteAdapter(List<Foods> list, FavoriteManager favoriteManager, Runnable onFavoriteChanged) {
        this.list = list;
        this.favoriteManager = favoriteManager;
        this.onFavoriteChanged = onFavoriteChanged;
    }

    @NonNull
    @Override
    public FavoriteAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.viewholder_favorite, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull FavoriteAdapter.ViewHolder holder, int position) {
        Foods item = list.get(position);

        holder.title.setText(item.getTitle());
        holder.fee.setText("$" + item.getPrice());

        Glide.with(holder.itemView.getContext())
                .load(item.getImagePath())
                .transform(new CenterCrop(), new RoundedCorners(30))
                .into(holder.pic);

        holder.removeBtn.setOnClickListener(v -> {
            favoriteManager.removeFavorite(item);
            list.remove(position);
            notifyItemRemoved(position);
            notifyItemRangeChanged(position, list.size());
            if (onFavoriteChanged != null) {
                onFavoriteChanged.run();
            }
        });
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView title, fee;
        ImageView pic;
        ConstraintLayout removeBtn;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            title = itemView.findViewById(R.id.titleTxt);
            fee = itemView.findViewById(R.id.feeTxt);
            pic = itemView.findViewById(R.id.pic);
            removeBtn = itemView.findViewById(R.id.removeBtn);
        }
    }
}
