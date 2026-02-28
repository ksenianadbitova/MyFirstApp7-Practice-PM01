package com.example.myfirstapp;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.navigation.fragment.NavHostFragment;

import java.io.InputStream;

public class FullscreenImageFragment extends Fragment {

    private ImageView ivFullscreenImage;
    private TextView tvImageTitle;
    private View btnBack;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_fullscreen_image, container, false);

        ivFullscreenImage = view.findViewById(R.id.ivFullscreenImage);
        tvImageTitle = view.findViewById(R.id.tvImageTitle);
        btnBack = view.findViewById(R.id.btnBack);

        // Получаем аргументы из Bundle
        if (getArguments() != null) {
            String imageFileName = getArguments().getString("imageFileName");
            String imageTitle = getArguments().getString("imageTitle");

            tvImageTitle.setText(imageTitle);

            // Загружаем изображение из assets
            try {
                InputStream is = requireContext().getAssets()
                        .open("images/" + imageFileName);
                Bitmap bitmap = BitmapFactory.decodeStream(is);
                ivFullscreenImage.setImageBitmap(bitmap);
                is.close();
            } catch (Exception e) {
                e.printStackTrace();
                // Если не удалось загрузить, ставим заглушку
                ivFullscreenImage.setImageResource(android.R.drawable.ic_menu_gallery);
            }
        }

        // Кнопка "Назад"
        btnBack.setOnClickListener(v -> {
            NavHostFragment.findNavController(this).navigateUp();
        });

        // Клик на изображение тоже закрывает (для удобства)
        ivFullscreenImage.setOnClickListener(v -> {
            NavHostFragment.findNavController(this).navigateUp();
        });

        return view;
    }
}
