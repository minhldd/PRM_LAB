package com.example.lab12.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

public class SharedViewModel extends ViewModel {
    private final MutableLiveData<Integer> number = new MutableLiveData<>(0);

    public LiveData<Integer> getNumber() {
        return number;
    }

    public void increaseNumber() {
        Integer currentValue = number.getValue();
        if (currentValue == null) {
            currentValue = 0;
        }
        number.setValue(currentValue + 1);
    }
}
