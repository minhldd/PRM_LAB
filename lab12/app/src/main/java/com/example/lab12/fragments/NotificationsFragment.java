package com.example.lab12.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import com.example.lab12.R;
import com.example.lab12.viewmodel.SharedViewModel;

public class NotificationsFragment extends Fragment {

    public NotificationsFragment() {
        super(R.layout.fragment_notifications);
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_notifications, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        TextView txtNotificationsValue = view.findViewById(R.id.txtNotificationsValue);
        SharedViewModel sharedViewModel = new ViewModelProvider(requireActivity()).get(SharedViewModel.class);
        sharedViewModel.getNumber().observe(getViewLifecycleOwner(),
                value -> txtNotificationsValue.setText(getString(R.string.shared_value_label, value)));
    }
}
