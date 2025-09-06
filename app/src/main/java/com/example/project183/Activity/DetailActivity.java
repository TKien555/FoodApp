package com.example.project183.Activity;

import android.os.Bundle;

import com.bumptech.glide.Glide;
import com.bumptech.glide.load.resource.bitmap.CenterCrop;
import com.bumptech.glide.load.resource.bitmap.RoundedCorners;
import com.example.project183.Domain.Foods;
import com.example.project183.Helper.ManagmentCart;
import com.example.project183.Helper.FavoriteManager;
import com.example.project183.R;
import com.example.project183.databinding.ActivityDetailBinding;

public class DetailActivity extends BaseActivity {
    ActivityDetailBinding binding;
    private Foods object;
    private int num = 1;
    private ManagmentCart managmentCart;
    private FavoriteManager managmentFavorite;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityDetailBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        getIntentExtra();
        setVariable();

        managmentFavorite = new FavoriteManager(this);
        setFavoriteIcon(); // Chỉ cần gọi một lần ở đây
    }

    private void setFavoriteIcon() {
        if (managmentFavorite.isFavorite(object)) {
            binding.faveBtn.setImageResource(com.example.project183.R.drawable.ic_heart_filled);
        } else {
            binding.faveBtn.setImageResource(R.drawable.favorite);
        }

        binding.faveBtn.setOnClickListener(v -> {
            if (managmentFavorite.isFavorite(object)) {
                managmentFavorite.removeFavorite(object);
            } else {
                managmentFavorite.addFavorite(object);
            }
            setFavoriteIcon(); // Cập nhật icon sau khi thay đổi
        });
    }

    private void setVariable() {
        managmentCart = new ManagmentCart(this);

        binding.backBtn.setOnClickListener(v -> finish());

        Glide.with(this)
                .load(object.getImagePath())
                .transform(new CenterCrop(), new RoundedCorners(60))
                .into(binding.pic);

        binding.priceTxt.setText("$" + object.getPrice());
        binding.titleTxt.setText(object.getTitle());
        binding.descriptionTxt.setText(object.getDescription());
        binding.ratingTxt.setText(object.getStar() + " Rating");
        binding.ratingBar.setRating((float) object.getStar());
        binding.totalTxt.setText((num * object.getPrice()) + "$");
        binding.numTxt.setText(String.valueOf(num));

        binding.plusBtn.setOnClickListener(v -> {
            num++;
            binding.numTxt.setText(String.valueOf(num));
            binding.totalTxt.setText("$" + (num * object.getPrice()));
        });

        binding.minusBtn.setOnClickListener(v -> {
            if (num > 1) {
                num--;
                binding.numTxt.setText(String.valueOf(num));
                binding.totalTxt.setText("$" + (num * object.getPrice()));
            }
        });

        binding.addBtn.setOnClickListener(v -> {
            object.setNumberInCart(num);
            managmentCart.insertFood(object);
        });
    }

    private void getIntentExtra() {
        object = (Foods) getIntent().getSerializableExtra("object");
    }
}
