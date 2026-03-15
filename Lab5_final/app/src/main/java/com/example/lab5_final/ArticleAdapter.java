package com.example.lab5_final;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class ArticleAdapter extends RecyclerView.Adapter<ArticleAdapter.ViewHolder> {

    private List<Article> list;
    private OnItemClick listener;

    public interface OnItemClick {
        void onEdit(int position);
        void onDelete(int position);
    }

    public ArticleAdapter(List<Article> list, OnItemClick listener) {
        this.list = list;
        this.listener = listener;
    }

    class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvTitle, tvDesc, tvType;
        Button btnDelete;

        ViewHolder(View v) {
            super(v);
            tvTitle = v.findViewById(R.id.tvTitle);
            tvDesc = v.findViewById(R.id.tvDesc);
            tvType = v.findViewById(R.id.tvType);
            btnDelete = v.findViewById(R.id.btnDelete);

            // Click vào item để sửa
            v.setOnClickListener(view -> {
                int pos = getAdapterPosition();
                if (pos != RecyclerView.NO_POSITION) {
                    listener.onEdit(pos);
                }
            });

            // Click vào nút xóa để xóa
            btnDelete.setOnClickListener(view -> {
                int pos = getAdapterPosition();
                if (pos != RecyclerView.NO_POSITION) {
                    listener.onDelete(pos);
                }
            });
        }
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_article, parent, false);
        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder h, int pos) {
        Article a = list.get(pos);
        h.tvTitle.setText(a.getTitle());
        h.tvDesc.setText(a.getDescription());
        h.tvType.setText(a.getType());
    }

    @Override
    public int getItemCount() {
        return list.size();
    }
}
