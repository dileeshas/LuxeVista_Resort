package com.example.luxevista_resort.fragment;

import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.luxevista_resort.R;
import com.example.luxevista_resort.RecyclerAdapter;
import com.example.luxevista_resort.RecyclerModel;

import java.util.ArrayList;

public class Stay extends Fragment {

    RecyclerView recyclerView;
    ArrayList<RecyclerModel> modelArrayList;
    RecyclerAdapter recyclerAdapter;

    String[] type = new String[]{
            "Premium King Room – Cityscape View",
            "Deluxe King Room – Ocean View",
            "Deluxe Queen Room – City View",
            "Premium Room – Ocean View",
            "Family Room – Ocean View",
            "Presidential Suite – City View",
            "Signature Suite – Sea View",
            "Royal Suite – Sea View",
            "Beachfront Room",
            "Panoramic Room – City & Sea View",
    };

    int[] image = new int[]{
            R.drawable.premierkingroom_cityscapeview,
            R.drawable.deluxe_kingroom_oceanview,
            R.drawable.deluxe_queenroom_cityview,
            R.drawable.premium_room_oceanview,
            R.drawable.family_room_oceanview,
            R.drawable.presidential_suite_cityview,
            R.drawable.signaturesuite_seaview,
            R.drawable.royalsuite_seaview,
            R.drawable.beachfrontroom,
            R.drawable.panoramic_room_city_and_sea_view,
    };

    String[] description = new String[]{
            "Immerse yourself in refined comfort with our Premier King Room, where contemporary design meets stunning city skyline views. Featuring a plush king-sized bed, elegant furnishings, and soft ambient lighting, this space is perfect for both business and leisure travelers seeking serenity amidst the urban energy.",
            "Indulge in a serene escape with our Deluxe King Room, offering uninterrupted views of the sparkling ocean. Unwind in the comfort of a luxurious king bed, surrounded by tasteful décor and soothing tones inspired by the sea. A haven for guests who appreciate tranquility paired with modern sophistication.",
            "Experience understated elegance in our Deluxe Queen Room, designed to offer both style and comfort. Gaze out over the vibrant cityscape from the comfort of your queen bed, and enjoy thoughtfully curated amenities that enhance your stay with a sense of effortless luxury.",
            "Elevate your coastal experience in our Premium Room, where expansive ocean views meet upscale finishes and refined comfort. The room features a modern layout, designer touches, and floor-to-ceiling windows that flood the space with natural light and seaside serenity.",
            "Crafted for shared memories, our Family Room combines spacious design with breathtaking ocean vistas. Elegant yet functional, it offers ample room for relaxation, tasteful décor, and thoughtful touches to ensure every family member enjoys a luxurious and comfortable stay.",
            "Command the city from the heights of sophistication in our Presidential Suite. This spacious retreat features a separate living area, exquisite interiors, and bespoke amenities designed to meet the standards of distinguished travelers. Luxury, privacy, and elegance converge in every detail.",
            "Our Signature Suite embodies timeless style and oceanfront grace. With an expansive layout, upscale amenities, and sweeping sea views, this suite is an invitation to unwind in a world of exclusive comfort and coastal luxury—perfect for those with discerning tastes.",
            "Live like royalty in our Royal Suite, where elegant architecture meets mesmerizing sea views. Featuring a spacious layout, handcrafted details, and private indulgences, this suite is designed for the most distinguished guests seeking an extraordinary escape by the sea.",
            "Awaken to the rhythm of the waves in our Beachfront Room—just steps from the shore. With coastal-inspired interiors, direct beach access, and floor-to-ceiling windows that frame the ocean, this room offers a seamless blend of barefoot luxury and relaxed sophistication.",
            "A stunning fusion of urban charm and coastal beauty, the Panoramic Room offers unmatched views of both the city skyline and the vast sea. Designed for the modern traveler, this spacious sanctuary features elevated design, luxurious bedding, and a truly unforgettable vista.",
    };

    String[] price = new String[]{
            "$95 (Per Night)",
            "$110 (Per Night)",
            "$90 (Per Night)",
            "$125 (Per Night)",
            "$140 (Per Night)",
            "$250 (Per Night)",
            "$220 (Per Night)",
            "$300 (Per Night)",
            "$150 (Per Night)",
            "$180 (Per Night)",
    };

    String[] button = new String[]{
            "Book Now",
            "Book Now",
            "Book Now",
            "Book Now",
            "Book Now",
            "Book Now",
            "Book Now",
            "Book Now",
            "Book Now",
            "Book Now",
    };

    Spinner Types;
    EditText SetPrice;

    View view;

    @Nullable
    @Override
    public View onCreateView(@Nullable LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        view = inflater.inflate(R.layout.fragment_stay, container, false);

        recyclerView = view.findViewById(R.id.recyclerview);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        recyclerView.setHasFixedSize(true);
        modelArrayList = new ArrayList<>();
        recyclerAdapter = new RecyclerAdapter(getContext(), modelArrayList);
        recyclerView.setAdapter(recyclerAdapter);

        for (int i = 0; i < type.length; i++) {
            RecyclerModel rcModel = new RecyclerModel(type[i], image[i], description[i], price[i], button[i]);
            modelArrayList.add(rcModel);
        }

        recyclerAdapter.notifyDataSetChanged();

        // Initialize filters
        Types = view.findViewById(R.id.Types);
        SetPrice = view.findViewById(R.id.SetPrice);

        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(
                getContext(), R.array.room_types, android.R.layout.simple_spinner_item);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        Types.setAdapter(adapter);

        Types.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                applyFilters();
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
            }
        });

        SetPrice.setOnEditorActionListener((v, actionId, event) -> {
            applyFilters();
            return false;
        });

        return view;
    }

    //apply the filters
    private void applyFilters() {
        String selectedType = Types.getSelectedItem().toString();
        String maxPriceStr = SetPrice.getText().toString().trim();

        int maxPrice = Integer.MAX_VALUE; // Default value if empty

        Log.d("Stay", "Selected Type: " + selectedType);
        Log.d("Stay", "Max Price Input: " + maxPriceStr);

        if (!maxPriceStr.isEmpty()) {
            try {
                maxPrice = Integer.parseInt(maxPriceStr);
            } catch (NumberFormatException e) {
                Log.e("Stay", "Invalid price input: " + maxPriceStr);
                Toast.makeText(getContext(), "Invalid price input. Please enter a valid number.", Toast.LENGTH_SHORT).show();
                return;
            }
        }

        modelArrayList.clear();

        for (int i = 0; i < type.length; i++) {
            boolean matchesType = selectedType.equals("All") || type[i].contains(selectedType);
            boolean matchesPrice = true;

            try {
                int roomPrice = Integer.parseInt(price[i].replaceAll("[^\\d]", ""));
                matchesPrice = roomPrice <= maxPrice;
            } catch (NumberFormatException e) {
                Log.e("Stay", "Error parsing price: " + price[i]);
                matchesPrice = false;
            }

            if (matchesType && matchesPrice) {
                modelArrayList.add(new RecyclerModel(type[i], image[i], description[i], price[i], button[i]));
            }
        }

        recyclerAdapter.notifyDataSetChanged();
    }
}