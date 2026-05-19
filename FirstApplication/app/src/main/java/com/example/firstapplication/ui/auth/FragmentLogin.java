package com.example.firstapplication.ui.auth;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;

import androidx.fragment.app.Fragment;

import com.example.firstapplication.R;


public class FragmentLogin extends Fragment {

    public FragmentLogin(){
        super(R.layout.fragment_login);
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState){
        return inflater.inflate(R.layout.fragment_login, container, false);
    }

    @Override
    public void onViewCreated(View view, Bundle savedInstanceState){
        super.onViewCreated(view, savedInstanceState);
        Button regButton = view.findViewById(R.id.reg_button);
        Button signInButton = view.findViewById(R.id.sign_in_button);

        regButton.setOnClickListener(new View.OnClickListener(){
            @Override
            public void onClick(View v){

               getParentFragmentManager().beginTransaction().
                       replace(R.id.fragment_container_view_tag_login, new FragmentRegister()).
                       addToBackStack(null).commit();
                Log.d("TAG", "Нажата кнопка регистрации");
            }
        });
        signInButton.setOnClickListener(new View.OnClickListener(){
            @Override
            public void onClick(View v){

                getParentFragmentManager().beginTransaction().
                        replace(R.id.fragment_container_view_tag_login, new FragmentSignIn()).
                        addToBackStack(null).commit();
                Log.d("TAG", "Нажата кнопка входа");
            }
        });


    }

}


