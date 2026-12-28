package com.example.luxevista_resort.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Button;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.luxevista_resort.DBHelper;
import com.example.luxevista_resort.R;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Services extends Fragment {

    View view;
    TextView total_price;
    TextView roomTypeText;
    TextView summaryTextView;
    Button confirmBookingButton;

    int currentTotal;
    String roomType;
    String checkInDate;
    String checkOutDate;
    List<String> selectedServices = new ArrayList<>();
    Set<String> selectedServiceNames = new HashSet<>();

    @Nullable
    @Override
    public View onCreateView(@Nullable LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        view = inflater.inflate(R.layout.fragment_services, container, false);

        total_price = view.findViewById(R.id.total_price);
        roomTypeText = view.findViewById(R.id.roomTypeText);
        summaryTextView = view.findViewById(R.id.summaryTextView);
        confirmBookingButton = view.findViewById(R.id.confirmFinalButton);

        //Back Button code
        ImageButton backButton = view.findViewById(R.id.backButton);
        backButton.setOnClickListener(v -> requireActivity().onBackPressed());

        Bundle bundle = getArguments();
        if (bundle != null) {
            int basePrice = bundle.getInt("basePrice", 0);
            roomType = bundle.getString("roomType", "N/A");
            checkInDate = bundle.getString("checkInDate", "N/A");
            checkOutDate = bundle.getString("checkOutDate", "N/A");
            currentTotal = basePrice;
            total_price.setText("Total Price: $" + currentTotal);
        }

        // Service Add buttons
        Button spaServiceButton = view.findViewById(R.id.btn_book_spa);
        Button diningServiceButton = view.findViewById(R.id.btn_book_dining);
        Button poolsidecabanaServiceButton = view.findViewById(R.id.btn_book_cabanas);
        Button beachtourServiceButton = view.findViewById(R.id.btn_book_tour);

        spaServiceButton.setOnClickListener(v -> addService("Spa Treatment", 120));
        diningServiceButton.setOnClickListener(v -> addService("Fine Dining", 90));
        poolsidecabanaServiceButton.setOnClickListener(v -> addService("Poolside Cabana", 70));
        beachtourServiceButton.setOnClickListener(v -> addService("Beach Tour", 50));

        // Service Cancel buttons
        Button cancelSpaButton = view.findViewById(R.id.btn_cancel_spa);
        Button cancelDiningButton = view.findViewById(R.id.btn_cancel_dining);
        Button cancelCabanaButton = view.findViewById(R.id.btn_cancel_cabanas);
        Button cancelTourButton = view.findViewById(R.id.btn_cancel_tour);

        cancelSpaButton.setOnClickListener(v -> removeService("Spa Treatment", 120));
        cancelDiningButton.setOnClickListener(v -> removeService("Fine Dining", 90));
        cancelCabanaButton.setOnClickListener(v -> removeService("Poolside Cabana", 70));
        cancelTourButton.setOnClickListener(v -> removeService("Beach Tour", 50));

        // Confirm Booking
        confirmBookingButton.setOnClickListener(v -> {saveBookingToDatabase();
        });

        return view;
    }

    //add services
    public void addService(String serviceName, int servicePrice) {
        if (selectedServiceNames.contains(serviceName)) return;

        selectedServiceNames.add(serviceName);
        selectedServices.add(serviceName + " ($" + servicePrice + ")");
        currentTotal += servicePrice;
        total_price.setText("Total Price: $" + currentTotal);
    }

    //remove services
    public void removeService(String serviceName, int servicePrice) {
        String formattedService = serviceName + " ($" + servicePrice + ")";
        if (!selectedServiceNames.contains(serviceName)) return;

        selectedServiceNames.remove(serviceName);
        selectedServices.remove(formattedService);
        currentTotal -= servicePrice;
        total_price.setText("Total Price: $" + currentTotal);
    }

    //save data to the db
    private void saveBookingToDatabase() {
        DBHelper dbHelper = new DBHelper(requireContext());

        StringBuilder servicesBuilder = new StringBuilder();
        for (String service : selectedServices) {
            servicesBuilder.append(service).append(", ");
        }
        String servicesString = servicesBuilder.toString();
        if (servicesString.endsWith(", ")) {
            servicesString = servicesString.substring(0, servicesString.length() - 2);
        }

        boolean inserted = dbHelper.insertBooking(
                roomType,
                checkInDate,
                checkOutDate,
                servicesString,
                currentTotal
        );

        if (inserted) {
            Toast.makeText(getContext(), "Booking Saved Successfully!", Toast.LENGTH_SHORT).show();
            showSummary(); // Update the summary view
        } else {
            Toast.makeText(getContext(), "Failed to Save Booking!", Toast.LENGTH_SHORT).show();
        }
    }

    //display the final confirmation
    public void showSummary() {
        StringBuilder summary = new StringBuilder();

        summary.append("Room Type: ").append(roomType).append("\n");
        summary.append("Check-In Date: ").append(checkInDate).append("\n");
        summary.append("Check-Out Date: ").append(checkOutDate).append("\n\n");

        summary.append("Selected Services:\n");
        if (selectedServices.isEmpty()) {
            summary.append("None\n");
        } else {
            for (String service : selectedServices) {
                summary.append("- ").append(service).append("\n");
            }
        }

        summary.append("\nFinal Total: $").append(currentTotal);
        summaryTextView.setText(summary.toString());
    }
}
