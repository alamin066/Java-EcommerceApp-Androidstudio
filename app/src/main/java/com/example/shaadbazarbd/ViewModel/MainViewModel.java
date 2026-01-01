package com.example.shaadbazarbd.ViewModel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModel;

import com.example.shaadbazarbd.Domain.BannerModel;
import com.example.shaadbazarbd.Domain.CategoryModel;
import com.example.shaadbazarbd.Domain.ItemsModel;
import com.example.shaadbazarbd.Respository.MainRepository;

import java.util.ArrayList;

public class MainViewModel extends ViewModel {

    private final MainRepository repository=new MainRepository();
    public LiveData<ArrayList<CategoryModel>> loadCategory(){

        return repository.loadCategory();
    }
    public LiveData<ArrayList<BannerModel>>loadBanner(){
        return repository.loadBanner();
    }
    public LiveData<ArrayList<ItemsModel>>loadPopular() {

        return repository.loadPopular();

    }

}
