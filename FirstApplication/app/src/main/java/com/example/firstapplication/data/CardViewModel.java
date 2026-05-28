package com.example.firstapplication.data;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.firstapplication.R;

import java.util.List;

public class CardViewModel extends RecyclerView.Adapter<CardViewModel.CardViewHolder> {
    private List<CardItem> cardList;
    private OnCardClickListener listener;

    public interface OnCardClickListener {
        void onCardClick(CardItem item, int position);
    }

    public CardViewModel(List<CardItem> cardList, OnCardClickListener listener) {
        this.cardList = cardList;
        this.listener = listener;
    }

    @NonNull @Override
    public CardViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.post_card, parent, false);
        return new CardViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull CardViewHolder holder, int position) {
        CardItem item = cardList.get(position);
        holder.tvTitle.setText(item.getTitle());
        holder.tvDesc.setText(item.getDescription());
        holder.tvTags.setText(item.getTags());

        // 🔽 ЛОГИКА ЗАГЛУШКИ
        if (item.getImageResId() == 0) {
            holder.ivImage.setImageResource(R.drawable.ic_placeholder_image);
        } else {
            holder.ivImage.setImageResource(item.getImageResId());
        }

        holder.itemView.setOnClickListener(v -> listener.onCardClick(item, position));
    }

    @Override public int getItemCount() { return cardList.size(); }

    static class CardViewHolder extends RecyclerView.ViewHolder {
        ImageView ivImage;
        TextView tvTitle, tvDesc, tvTags;

        CardViewHolder(View itemView) {
            super(itemView);
            ivImage = itemView.findViewById(R.id.iv_card_image);
            tvTitle = itemView.findViewById(R.id.tv_title);
            tvDesc = itemView.findViewById(R.id.tv_desc);
            tvTags = itemView.findViewById(R.id.tv_tags);
        }
    }
}