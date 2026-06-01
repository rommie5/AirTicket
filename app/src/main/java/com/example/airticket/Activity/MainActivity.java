package com.example.airticket.Activity;

import android.app.DatePickerDialog;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.example.airticket.Model.Location;
import com.example.airticket.Model.UserEntity;
import com.example.airticket.R;
import com.example.airticket.Repository.UserRepository;
import com.example.airticket.databinding.ActivityMainBinding;
import com.google.gson.Gson;

import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Locale;

import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;

public class MainActivity extends AppCompatActivity {
    private ActivityMainBinding binding;
    private int adultPasenger = 1, childPassenger = 1;

    private SimpleDateFormat dataFormat = new SimpleDateFormat("d MMM, yyyy", Locale.ENGLISH);
    private Calendar calendar = Calendar.getInstance();
    private UserRepository userRepository;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        userRepository = new UserRepository(this);

        fetchUserInfo();
        initLocations();
        initPassengers();
        initClassSeat();
        initDatePicker();
        setVariable();
    }

    private void fetchUserInfo() {
        userRepository.getLoggedInUser(new UserRepository.AuthCallback() {
            @Override
            public void onSuccess(UserEntity user) {
                if (user != null && user.getName() != null) {
                    binding.textView5.setText(user.getName());
                }
            }

            @Override
            public void onError(String message) {
                Log.e("MainActivity", "User not found: " + message);
                // Keep default text or handle as needed
            }
        });
    }

    private void setVariable() {
        binding.buttonSearch.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Location fromLocation = (Location) binding.fromSpinner.getSelectedItem();
                Location toLocation = (Location) binding.toSpinner.getSelectedItem();
                String selectedClass = binding.seatSpinner.getSelectedItem().toString();

                if (fromLocation == null || toLocation == null) {
                    Toast.makeText(MainActivity.this, "Please wait for locations to load", Toast.LENGTH_SHORT).show();
                    return;
                }

                Intent intent = new Intent(MainActivity.this, Search.class);
                intent.putExtra("from", fromLocation.getName());
                intent.putExtra("to", toLocation.getName());
                intent.putExtra("date", binding.departureDatetxt.getText().toString());
                intent.putExtra("numPassenger", adultPasenger + childPassenger);
                intent.putExtra("classSeat", selectedClass);
                startActivity(intent);
            }
        });
    }

    private void initDatePicker() {
        Calendar calendar1 = Calendar.getInstance();
        String currentDate = dataFormat.format(calendar1.getTime());
        binding.departureDatetxt.setText(currentDate);

        Calendar calendar2 = Calendar.getInstance();
        calendar2.add(Calendar.DAY_OF_YEAR, 1);
        String tommorowDate = dataFormat.format(calendar2.getTime());
        binding.returnDateTxt.setText(tommorowDate);

        binding.departureDatetxt.setOnClickListener(v -> showDatePickerDialog(binding.departureDatetxt));
        binding.returnDateTxt.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showDatePickerDialog(binding.returnDateTxt);
            }
        });
    }

    private void showDatePickerDialog(android.widget.TextView textview) {
        int year = calendar.get(Calendar.YEAR);
        int month = calendar.get(Calendar.MONTH);
        int day = calendar.get(Calendar.DAY_OF_MONTH);

        DatePickerDialog datePickerDialog = new DatePickerDialog(this, (view, selectedYear, selectedMonth, selectedDay) -> {
            calendar.set(selectedYear, selectedMonth, selectedDay);
            String formattedDate = dataFormat.format(calendar.getTime());
            textview.setText(formattedDate);
        }, year, month, day);
        datePickerDialog.show();
    }

    private void initClassSeat() {
        binding.progressBarclass.setVisibility(View.VISIBLE);
        ArrayList<String> list = new ArrayList<>();
        list.add("Economy");
        list.add("Business");
        list.add("First");
        ArrayAdapter<String> adapter = new ArrayAdapter<>(MainActivity.this, R.layout.sp_item, list);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        binding.seatSpinner.setAdapter(adapter);
        binding.progressBarclass.setVisibility(View.GONE);
    }

    private void initPassengers() {
        binding.plusAdultBtn.setOnClickListener(v -> {
            adultPasenger++;
            binding.AdultTxt.setText(adultPasenger + " Adult");
        });

        binding.minusAdultBtn.setOnClickListener(v -> {
            if (adultPasenger > 1) {
                adultPasenger--;
                binding.AdultTxt.setText(adultPasenger + " Adult");
            }
        });

        binding.plusChildBtn.setOnClickListener(v -> {
            childPassenger++;
            binding.childTxt.setText(childPassenger + " Child");
        });

        binding.minusChildBtn.setOnClickListener(v -> {
            if (childPassenger > 1) {
                childPassenger--;
                binding.childTxt.setText(childPassenger + " Child");
            }
        });
    }

    private void initLocations() {
        binding.progressBarFrom.setVisibility(View.VISIBLE);
        binding.progressBarTo.setVisibility(View.VISIBLE);

        OkHttpClient client = SupabaseClient.getClient();
        Request request = SupabaseClient.getBaseRequestBuilder("Locations")
                .get()
                .build();

        client.newCall(request).enqueue(new Callback() {
            @Override
            public void onFailure(@NonNull Call call, @NonNull IOException e) {
                Log.e("SupabaseError", "Failed to load locations: " + e.getMessage());
                runOnUiThread(() -> {
                    binding.progressBarFrom.setVisibility(View.GONE);
                    binding.progressBarTo.setVisibility(View.GONE);
                    Toast.makeText(MainActivity.this, "Failed to load locations", Toast.LENGTH_SHORT).show();
                });
            }

            @Override
            public void onResponse(@NonNull Call call, @NonNull Response response) throws IOException {
                if (response.isSuccessful() && response.body() != null) {
                    String jsonResponse = response.body().string();
                    Log.d("SupabaseResponse", "Locations: " + jsonResponse);

                    Gson gson = new Gson();
                    Location[] locationsArray = gson.fromJson(jsonResponse, Location[].class);
                    
                    if (locationsArray == null || locationsArray.length == 0) {
                        Log.w("SupabaseResponse", "No locations found or parsing failed");
                        runOnUiThread(() -> {
                            binding.progressBarFrom.setVisibility(View.GONE);
                            binding.progressBarTo.setVisibility(View.GONE);
                        });
                        return;
                    }

                    ArrayList<Location> list = new ArrayList<>(Arrays.asList(locationsArray));

                    runOnUiThread(() -> {
                        ArrayAdapter<Location> adapter = new ArrayAdapter<>(MainActivity.this, R.layout.sp_item, list);
                        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);

                        binding.fromSpinner.setAdapter(adapter);
                        binding.toSpinner.setAdapter(adapter);

                        if (list.size() > 2) {
                            binding.fromSpinner.setSelection(1);
                            binding.toSpinner.setSelection(2);
                        }

                        binding.progressBarFrom.setVisibility(View.GONE);
                        binding.progressBarTo.setVisibility(View.GONE);
                    });
                } else {
                    Log.e("SupabaseError", "Response not successful: " + response.code());
                    runOnUiThread(() -> {
                        binding.progressBarFrom.setVisibility(View.GONE);
                        binding.progressBarTo.setVisibility(View.GONE);
                    });
                }
            }
        });
    }
}
