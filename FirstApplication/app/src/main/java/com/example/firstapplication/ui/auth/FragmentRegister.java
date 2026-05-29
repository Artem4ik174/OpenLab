package com.example.firstapplication.ui.auth;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;

import androidx.fragment.app.Fragment;

import com.example.firstapplication.R;
import com.example.firstapplication.ui.MainActivity;

public class FragmentRegister extends Fragment {

    public FragmentRegister(){
        super(R.layout.fragment_register);
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState){
        return inflater.inflate(R.layout.fragment_register, container, false);
    }

    @Override
    public void onViewCreated(View view, Bundle savedInstanceState){
        EditText password = view.findViewById(R.id.password);
        EditText login = view.findViewById(R.id.login);
        Button reg = view.findViewById(R.id.reg_button);
        

        reg.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Log.d("TAG", "password" + password.getText().toString() + "\n login" + login.getText().toString());
                // Переход в основную активность
                Intent intent = new Intent(getActivity(), MainActivity.class);
                //intent.putExtra("USER_NAME", name); // Передаём имя пользователя
                startActivity(intent);
                // Закрываем регистрацию, чтобы кнопка "Назад" не возвращала сюда
                requireActivity().finish();

            }
        });

    }

}
