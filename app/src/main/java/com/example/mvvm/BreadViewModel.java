package com.example.mvvm;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import java.util.ArrayList;
import java.util.List;

public class BreadViewModel extends ViewModel {
    private MutableLiveData<List<BreadItem>> breadList;

    public LiveData<List<BreadItem>> getBreadList() {
        if (breadList == null) {
            breadList = new MutableLiveData<>();
            loadBreadData();
        }
        return breadList;
    }

    private void loadBreadData() {
        List<BreadItem> items = new ArrayList<>();
        items.add(new BreadItem(1, "Baguette", "P50", R.drawable.baguette, "A long, thin loaf of French bread."));
        items.add(new BreadItem(2, "Ensaymada", "P8", R.drawable.ensaymada, "A soft, sweet pastry covered with butter and sugar."));
        items.add(new BreadItem(3, "Monay", "P10", R.drawable.monay, "A dense, slightly sweet bread with a characteristic split on top."));
        items.add(new BreadItem(4, "Pandecoco", "P6", R.drawable.pandecoco, "A sweet bread filled with grated coconut."));
        items.add(new BreadItem(5, "Pandesal", "P7", R.drawable.pandesal, "A classic Filipino bread roll, perfect for breakfast."));
        items.add(new BreadItem(6, "Spanish Bread", "P8", R.drawable.spanish_bread, "A soft bread roll filled with a sweet, buttery paste."));
        items.add(new BreadItem(7, "White Bread", "P100", R.drawable.white_bread, "A classic sliced bread, perfect for sandwiches."));
        
        breadList.setValue(items);
    }
}
