package com.example.myfirstapp;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.utils.MathUtils;

public class CalcFragment extends Fragment {

    private EditText etNumber1, etNumber2;
    private Button btnCalculate;
    private TextView tvResult;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_calc, container, false);

        etNumber1 = view.findViewById(R.id.etNumber1);
        etNumber2 = view.findViewById(R.id.etNumber2);
        btnCalculate = view.findViewById(R.id.btnCalculate);
        tvResult = view.findViewById(R.id.tvResult);

        btnCalculate.setOnClickListener(v -> calculateSum());

        return view;
    }

    private void calculateSum() {
        String n1Str = etNumber1.getText().toString().trim();
        String n2Str = etNumber2.getText().toString().trim();

        if (n1Str.isEmpty() || n2Str.isEmpty()) {
            Toast.makeText(requireContext(), "??????? ??? ?????", Toast.LENGTH_SHORT).show();
            tvResult.setText("?????????: ?");
            return;
        }

        try {
            int n1 = Integer.parseInt(n1Str);
            int n2 = Integer.parseInt(n2Str);
            int sum = MathUtils.add(n1, n2);
            tvResult.setText("?????????: " + sum);
        } catch (NumberFormatException e) {
            Toast.makeText(requireContext(), "?????? ?????", Toast.LENGTH_SHORT).show();
        }
    }
}
