package com.example.lab9;

import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import java.util.List;

public class CongViecAdapter extends ArrayAdapter<CongViec> {

    public interface TaskActionListener {
        void onEdit(CongViec congViec);
        void onDelete(CongViec congViec);
    }

    private final Activity activity;
    private final int resource;
    private final List<CongViec> congViecs;
    private final TaskActionListener listener;

    public CongViecAdapter(Activity activity, int resource, List<CongViec> congViecs, TaskActionListener listener) {
        super(activity, resource, congViecs);
        this.activity = activity;
        this.resource = resource;
        this.congViecs = congViecs;
        this.listener = listener;
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        View view = convertView;
        if (view == null) {
            view = LayoutInflater.from(activity).inflate(resource, parent, false);
        }

        CongViec congViec = congViecs.get(position);

        TextView txtTaskName = view.findViewById(R.id.txtTaskName);
        TextView txtTaskContent = view.findViewById(R.id.txtTaskContent);
        Button btnEdit = view.findViewById(R.id.btnEdit);
        Button btnDelete = view.findViewById(R.id.btnDelete);

        txtTaskName.setText(congViec.getTenCongViec());
        txtTaskContent.setText(congViec.getNoiDung());

        btnEdit.setOnClickListener(v -> listener.onEdit(congViec));
        btnDelete.setOnClickListener(v -> listener.onDelete(congViec));

        return view;
    }
}
