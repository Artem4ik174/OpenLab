package com.example.firstapplication.ui.auth;

import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;

import com.example.firstapplication.R;

import java.io.IOException;

import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;

public class FragmentSignIn extends Fragment {

    public FragmentSignIn(){
        super(R.layout.fragment_sign_in);
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState){
        return inflater.inflate(R.layout.fragment_sign_in, container, false);
    }

    @Override
    public void onViewCreated(View view, Bundle savedInstanceState){
        EditText password = view.findViewById(R.id.password);
        EditText login = view.findViewById(R.id.login);
        Button signIn = view.findViewById(R.id.sign_in_button);

        signIn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Log.d("TAG", "password: " + password.getText().toString() + "\n login: " + login.getText().toString());
                OkHttpClient client = new OkHttpClient();

                Request request = new Request.Builder()
                        .url("http:/192.168.99.101:8080/users/1")
                        .build();

                 client.newCall(request).enqueue(new Callback() {
                    @Override
                    public void onFailure(@NonNull Call call, @NonNull IOException e) {
                        Log.e("e", e.getMessage());
                        System.out.println("response.body().string()");
                    }

                    @Override
                    public void onResponse(@NonNull Call call, @NonNull Response response) throws IOException {
                        System.out.println(response.body().string());
                    }
                });
            }
        });

    }

}
