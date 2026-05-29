package com.example.firstapplication.ui;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.firstapplication.R;
import com.example.firstapplication.data.CardItem;
import com.example.firstapplication.data.CardViewModel;

import java.util.ArrayList;
import java.util.List;

public class FragmentScroll extends Fragment {
    private RecyclerView recyclerView;

    @Nullable @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_scroll, container, false);
    }

    @Override public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        recyclerView = view.findViewById(R.id.recycler_scroll);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        List<CardItem> dummyData = new ArrayList<>();
        for (int i = 1; i <= 15; i++) {
            int imageRes = (i % 3 == 0) ? 0 : android.R.drawable.ic_menu_gallery;
            dummyData.add(new CardItem(
                    "Название: Пост №" + i,
                    "Краткое описание контента, который занимает одну-две строки...",
                    "#Android #Java #Дизайн",
                    imageRes
            ));
        }

        CardViewModel adapter = new CardViewModel(dummyData, (item, pos) ->
                Toast.makeText(getContext(), "Нажата карточка: " + item.getTitle(), Toast.LENGTH_SHORT).show()
        );
        recyclerView.setAdapter(adapter);
    }
}