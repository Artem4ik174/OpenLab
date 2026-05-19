package com.example.firstapplication.ui;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.firstapplication.R;

public class FragmentTools extends Fragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_tools, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        view.findViewById(R.id.btn1).setOnClickListener(v ->
                Toast.makeText(requireContext(), "Кнопка 1", Toast.LENGTH_SHORT).show()
        );
        view.findViewById(R.id.btn2).setOnClickListener(v ->
                Toast.makeText(requireContext(), "Кнопка 2", Toast.LENGTH_SHORT).show()
        );
        view.findViewById(R.id.btn3).setOnClickListener(v ->
                Toast.makeText(requireContext(), "Кнопка 3", Toast.LENGTH_SHORT).show()
        );
    }
}