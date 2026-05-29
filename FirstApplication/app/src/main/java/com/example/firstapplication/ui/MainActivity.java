package com.example.firstapplication.ui;

import android.os.Bundle;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

import com.example.firstapplication.R;
import com.example.firstapplication.ui.FragmentScroll;
import com.example.firstapplication.ui.FragmentSearch;
import com.example.firstapplication.ui.FragmentTools;

public class MainActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        String userName = getIntent().getStringExtra("USER_NAME");
        if (userName != null) {
            Toast.makeText(this, "Добро пожаловать, " + userName + "!", Toast.LENGTH_SHORT).show();
        }

        if (savedInstanceState == null) {
            getSupportFragmentManager().beginTransaction()
                    .replace(R.id.container_search, new FragmentSearch())
                    .replace(R.id.container_scroll, new FragmentScroll()) // <-- Обновлено
                    .replace(R.id.container_tools, new FragmentTools())
                    .commit();
        }
    }
}