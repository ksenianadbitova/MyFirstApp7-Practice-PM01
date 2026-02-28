package com.example.myfirstapp;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.navigation.fragment.NavHostFragment;

public class DetailsFragment extends Fragment {

    private DatabaseHelper dbHelper;
    private TextView tvTaskId, tvTaskTitle, tvTaskDescription;
    private Button btnBack, btnDelete;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_details, container, false);

        dbHelper = new DatabaseHelper(requireContext());

        tvTaskId = view.findViewById(R.id.tvTaskId);
        tvTaskTitle = view.findViewById(R.id.tvTaskTitle);
        tvTaskDescription = view.findViewById(R.id.tvTaskDescription);
        btnBack = view.findViewById(R.id.btnBack);
        btnDelete = view.findViewById(R.id.btnDelete);

        if (getArguments() != null) {
            int taskId = getArguments().getInt("TASK_ID", -1);
            Task task = dbHelper.getTask(taskId);
            if (task != null) {
                tvTaskId.setText("ID: " + task.getId());
                tvTaskTitle.setText(task.getTitle());
                tvTaskDescription.setText(task.getDescription());

                btnDelete.setOnClickListener(v -> {
                    dbHelper.deleteTask(taskId);
                    Toast.makeText(requireContext(), "Задача удалена", Toast.LENGTH_SHORT).show();
                    NavHostFragment.findNavController(this).navigateUp();
                });
            }
        }

        btnBack.setOnClickListener(v -> {
            NavHostFragment.findNavController(this).navigateUp();
        });

        return view;
    }
}