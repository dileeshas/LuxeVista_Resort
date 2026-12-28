package com.example.luxevista_resort.fragment;

import android.app.DatePickerDialog;
import android.content.Context;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.luxevista_resort.R;
import com.example.luxevista_resort.DBHelper;

public class Profile extends Fragment {

    private TextView bookingDetailsTextView;
    private TextView bookingHistoryTextView;
    private TextView profileNameTextView;
    private DBHelper DBHelper;
    private TextView selectedTravelDates;
    private String travelStartDate = "", travelEndDate = "";

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_profile, container, false);

        //Notification
        RelativeLayout notificationBanner = view.findViewById(R.id.notificationBanner);
        ImageView closeBtn = view.findViewById(R.id.closeBtn);

        // Show the notification when the profile page is loaded
        notificationBanner.setVisibility(View.VISIBLE);

        // Handle close button click
        closeBtn.setOnClickListener(v -> notificationBanner.setVisibility(View.GONE));

        return view;
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        // Initialize views
        bookingDetailsTextView = view.findViewById(R.id.current_booking);
        bookingHistoryTextView = view.findViewById(R.id.booking_history_list);
        profileNameTextView = view.findViewById(R.id.profile_name);
        selectedTravelDates = view.findViewById(R.id.selected_travel_dates);
        Button btnSetTravelDates = view.findViewById(R.id.btn_set_travel_dates);
        Button btnLogout = view.findViewById(R.id.logout);
        Button btnEditPreferences = view.findViewById(R.id.btn_edit_preferences);

        // Initialize DB helper
        DBHelper = new DBHelper(requireContext());

        // Load data
        loadLatestBooking();
        loadBookingHistory();
        loadUserName();

        // travel dates button
        btnSetTravelDates.setOnClickListener(v -> openDateRangePicker());

        // logout button
        btnLogout.setOnClickListener(v -> logout());

        // Edit Preferences button
        btnEditPreferences.setOnClickListener(v -> {
            Toast.makeText(requireContext(), "Preferences saved.", Toast.LENGTH_SHORT).show();
        });
    }

    private void loadLatestBooking() {
        Cursor cursor = DBHelper.getLatestBooking();

        if (cursor != null && cursor.moveToFirst()) {
            String roomType = cursor.getString(cursor.getColumnIndexOrThrow("RoomType"));
            String checkIn = cursor.getString(cursor.getColumnIndexOrThrow("CheckIn"));
            String checkOut = cursor.getString(cursor.getColumnIndexOrThrow("CheckOut"));
            String services = cursor.getString(cursor.getColumnIndexOrThrow("Services"));
            String totalPrice = cursor.getString(cursor.getColumnIndexOrThrow("TotalPrice"));

            String bookingDetails = "Room Type: " + roomType + "\n"
                    + "Check-In: " + checkIn + "\n"
                    + "Check-Out: " + checkOut + "\n"
                    + "Services: " + services + "\n"
                    + "Total Price: $" + totalPrice;

            bookingDetailsTextView.setText(bookingDetails);
        } else {
            bookingDetailsTextView.setText("No current bookings found.");
        }

        if (cursor != null) {
            cursor.close();
        }
    }

    private void loadUserName() {
        SharedPreferences sharedPreferences = requireContext().getSharedPreferences("user_session", Context.MODE_PRIVATE);
        String name = sharedPreferences.getString("name", "Guest Name");
        profileNameTextView.setText(name);
    }

    //Selecting preference travel dates
    private void openDateRangePicker() {
        DatePickerDialog startPicker = new DatePickerDialog(getContext());
        startPicker.setOnDateSetListener((view, year, month, day) -> {
            travelStartDate = (month + 1) + "/" + day + "/" + year;
            DatePickerDialog endPicker = new DatePickerDialog(getContext());
            endPicker.setOnDateSetListener((view2, year2, month2, day2) -> {
                travelEndDate = (month2 + 1) + "/" + day2 + "/" + year2;
                selectedTravelDates.setText("Travel Dates: " + travelStartDate + " - " + travelEndDate);
            });
            endPicker.setTitle("Select End Date");
            endPicker.show();
        });
        startPicker.setTitle("Select Start Date");
        startPicker.show();
    }

    private void loadBookingHistory() {
        StringBuilder bookingHistory = new StringBuilder("Booking History:\n\n");
        Cursor cursor = DBHelper.getBookingHistory();

        if (cursor != null && cursor.moveToFirst()) {
            do {
                String roomType = cursor.getString(cursor.getColumnIndexOrThrow("RoomType"));
                String services = cursor.getString(cursor.getColumnIndexOrThrow("Services"));

                bookingHistory.append("Room: ").append(roomType).append("\n")
                        .append("Services: ").append(services).append("\n\n");
            } while (cursor.moveToNext());
            cursor.close();
        } else {
            bookingHistory.append("No previous bookings found.");
        }

        bookingHistoryTextView.setText(bookingHistory.toString());
    }

    //logout button code
    private void logout() {
        SharedPreferences.Editor editor = requireContext()
                .getSharedPreferences("user_session", Context.MODE_PRIVATE)
                .edit();
        editor.clear();
        editor.apply();

        profileNameTextView.setText("Guest Name");
        bookingDetailsTextView.setText(" - ");
        bookingHistoryTextView.setText(" - ");
        selectedTravelDates.setText("");

        Toast.makeText(requireContext(), "Logged out successfully", Toast.LENGTH_SHORT).show();
    }
}
