package com.example.myfirstapp;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.navigation.fragment.NavHostFragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

public class GalleryFragment extends Fragment {

    private RecyclerView rvGallery;
    private GalleryAdapter adapter;
    private List<GalleryItem> allItems;
    private EditText etFilter;
    private Button btnFilter;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_gallery, container, false);

        rvGallery = view.findViewById(R.id.rvGallery);
        etFilter = view.findViewById(R.id.etFilter);
        btnFilter = view.findViewById(R.id.btnFilter);

        rvGallery.setLayoutManager(new LinearLayoutManager(requireContext()));

        allItems = loadItemsFromAssets();

        adapter = new GalleryAdapter(requireContext(), allItems, item -> {
            Bundle args = new Bundle();
            args.putString("imageFileName", item.getImageFileName());
            args.putString("imageTitle", item.getTitle());
            NavHostFragment.findNavController(GalleryFragment.this)
                    .navigate(R.id.action_galleryFragment_to_fullscreenImageFragment, args);
        });

        rvGallery.setAdapter(adapter);

        btnFilter.setOnClickListener(v -> {
            String filterText = etFilter.getText().toString().toLowerCase();
            filterItems(filterText);
        });

        return view;
    }

    private void filterItems(String filterText) {
        List<GalleryItem> filteredList = new ArrayList<>();
        if (filterText.isEmpty()) {
            filteredList.addAll(allItems);
        } else {
            for (GalleryItem item : allItems) {
                if (item.getTitle().toLowerCase().contains(filterText)) {
                    filteredList.add(item);
                }
            }
        }
        adapter.updateList(filteredList);
        if (filteredList.isEmpty()) {
            Toast.makeText(requireContext(), "?????? ?? ???????", Toast.LENGTH_SHORT).show();
        }
    }

    private List<GalleryItem> loadItemsFromAssets() {
        List<GalleryItem> items = new ArrayList<>();
        try {
            InputStream is = requireContext().getAssets().open("gallery.txt");
            BufferedReader reader = new BufferedReader(new InputStreamReader(is));
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(";");
                if (parts.length == 3) {
                    items.add(new GalleryItem(parts[0], parts[1], parts[2]));
                }
            }
            reader.close();
        } catch (Exception e) {
            e.printStackTrace();
            Toast.makeText(requireContext(), "?????? ???????? ???????", Toast.LENGTH_SHORT).show();
        }
        return items;
    }
}
