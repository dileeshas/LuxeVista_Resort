package com.example.luxevista_resort;

import android.app.DatePickerDialog;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.luxevista_resort.fragment.Services;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.Calendar;

public class BookingActivity extends AppCompatActivity {

    EditText checkInDate, checkOutDate;
    TextView roomTypeText, totalPriceText;
    Button confirmButton;

    int pricePerNight;
    String roomType;
    long daysBetween = 0;
    LocalDate checkInLocal, checkOutLocal;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_booking);

        roomTypeText = findViewById(R.id.roomTypeText);
        checkInDate = findViewById(R.id.checkInDate);
        checkOutDate = findViewById(R.id.checkOutDate);
        totalPriceText = findViewById(R.id.totalPriceText);
        confirmButton = findViewById(R.id.confirmButton);

        //Back button
        ImageButton backButton = findViewById(R.id.backButton);
        backButton.setOnClickListener(v -> BookingActivity.this.onBackPressed());

        // Receive and parse room data
        roomType = getIntent().getStringExtra("roomType");
        String priceStr = getIntent().getStringExtra("roomPrice");
        priceStr = priceStr.replaceAll("[^0-9]", "");
        pricePerNight = Integer.parseInt(priceStr);

        roomTypeText.setText("Room: " + roomType);
        totalPriceText.setText("Total Price: $0");

        checkInDate.setOnClickListener(v -> showDatePicker(checkInDate, true));
        checkOutDate.setOnClickListener(v -> showDatePicker(checkOutDate, false));

        //Confirm button code
        confirmButton.setOnClickListener(v -> {if (!NetworkUtil.isConnected(this)) {
            Toast.makeText(this, "No Internet Connection. Please connect to proceed with booking.", Toast.LENGTH_LONG).show();
            return;
        }
            if (daysBetween > 0) {
                int totalPrice = pricePerNight * (int) daysBetween;

                // Pass both basePrice and roomType to fragment
                Bundle bundle = new Bundle();
                bundle.putInt("basePrice", totalPrice);
                bundle.putString("roomType", roomType);
                bundle.putString("checkInDate", checkInDate.getText().toString());
                bundle.putString("checkOutDate", checkOutDate.getText().toString()); // Pass check-out

                Services servicesFragment = new Services();
                servicesFragment.setArguments(bundle);

                // Replace current view with Services Fragment
                getSupportFragmentManager()
                        .beginTransaction()
                        .replace(android.R.id.content, servicesFragment)
                        .addToBackStack(null)
                        .commit();

            } else {
                Toast.makeText(this, "Select valid check-in and check-out dates", Toast.LENGTH_SHORT).show();
            }
        });
    }

    //Select the dates
    private void showDatePicker(EditText target, boolean isCheckIn) {
        Calendar calendar = Calendar.getInstance();
        new DatePickerDialog(this, (view, year, month, dayOfMonth) -> {
            String dateStr = year + "-" + (month + 1) + "-" + dayOfMonth;
            target.setText(dateStr);
            LocalDate selected = LocalDate.of(year, month + 1, dayOfMonth);

            if (isCheckIn) checkInLocal = selected;
            else checkOutLocal = selected;

            if (checkInLocal != null && checkOutLocal != null && !checkOutLocal.isBefore(checkInLocal)) {
                daysBetween = ChronoUnit.DAYS.between(checkInLocal, checkOutLocal);
                int total = (int) daysBetween * pricePerNight;
                totalPriceText.setText("Total Price: $" + total);
            }
        }, calendar.get(Calendar.YEAR), calendar.get(Calendar.MONTH), calendar.get(Calendar.DAY_OF_MONTH)).show();
    }
}
