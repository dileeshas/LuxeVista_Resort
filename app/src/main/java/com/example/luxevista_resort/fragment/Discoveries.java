package com.example.luxevista_resort.fragment;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;

import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.luxevista_resort.R;

public class Discoveries extends Fragment {

    View view;

    @Nullable
    @Override
    public View onCreateView(@Nullable LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        view=inflater.inflate(R.layout.fragment_discoveries, container, false);

        //map button
        Button openMapButton = view.findViewById(R.id.buttonOpenMap);
        openMapButton.setOnClickListener(v -> {
            Uri gmmIntentUri = Uri.parse("geo:6.0308,80.2168?q=123+Beach+Road,+Galle");
            Intent mapIntent = new Intent(Intent.ACTION_VIEW, gmmIntentUri);
            mapIntent.setPackage("com.google.android.apps.maps");
            startActivity(mapIntent);
        });

        return view;
    }
}