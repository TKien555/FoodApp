package com.example.project183.Activity;

import android.os.Bundle;
import android.view.View;

import androidx.recyclerview.widget.LinearLayoutManager;

import com.example.project183.Adapter.FavoriteAdapter;
import com.example.project183.Domain.Foods;
import com.example.project183.Helper.FavoriteManager;
import com.example.project183.databinding.ActivityFavoriteBinding;

import java.util.List;

public class FavoriteActivity extends BaseActivity {

    private ActivityFavoriteBinding binding;
    private FavoriteAdapter adapter;
    private FavoriteManager favoriteManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityFavoriteBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        favoriteManager = new FavoriteManager(this);

        // Nút quay lại
        binding.backBtn.setOnClickListener(v -> finish());

        // Hiển thị danh sách yêu thích
        initFavoriteList();
    }

    private void initFavoriteList() {
        List<Foods> list = favoriteManager.getFavoriteList();

        if (list == null || list.isEmpty()) {
            binding.emptyFavoriteTxt.setVisibility(View.VISIBLE);
            binding.scrollViewFavorite.setVisibility(View.GONE);
        } else {
            binding.emptyFavoriteTxt.setVisibility(View.GONE);
            binding.scrollViewFavorite.setVisibility(View.VISIBLE);

            binding.favoriteRecyclerView.setLayoutManager(new LinearLayoutManager(this));
            adapter = new FavoriteAdapter(list, favoriteManager, this::initFavoriteList);
            binding.favoriteRecyclerView.setAdapter(adapter);
        }
    }
}
