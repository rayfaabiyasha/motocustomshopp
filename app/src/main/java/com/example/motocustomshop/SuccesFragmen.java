package com.example.motocustomshop;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.fragment.app.Fragment;

public class SuccesFragmen extends Fragment {

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragmen_succes, container, false);

        Button btnBack = view.findViewById(R.id.btnBackHome);
        btnBack.setOnClickListener(v -> {
            // Menutup Activity dan kembali ke MainActivity
            if (getActivity() != null) {
                getActivity().finish();
            }
        });

        return view;
    }
}