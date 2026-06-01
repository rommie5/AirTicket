package com.example.airticket.Activity;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.example.airticket.Adapter.FlightAdapter;
import com.example.airticket.Model.Flight;
import com.example.airticket.databinding.ActivitySearchBinding;
import com.google.gson.Gson;

import java.io.IOException;
import java.util.ArrayList;

import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;

public class Search extends AppCompatActivity {


    private ActivitySearchBinding binding;

    private String from;
    private String to;
    private String seatClass;

    private int numPassenger = 1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);

        EdgeToEdge.enable(this);


        binding = ActivitySearchBinding.inflate(
                        getLayoutInflater()
                );

        setContentView(binding.getRoot());

        getIntentExtra();

        setVariable();

        initList();
    }

    private void setVariable() {

        binding.backBtn.setOnClickListener(v -> finish());
    }

    private void getIntentExtra() {

        from = getIntent().getStringExtra("from");

        to = getIntent().getStringExtra("to");

        seatClass =
                getIntent().getStringExtra("classSeat");

        numPassenger =
                getIntent().getIntExtra(
                        "numPassenger",
                        1
                );

        Log.d(
                "SEARCH_VALUES",
                "FROM: " + from +
                        " TO: " + to +
                        " CLASS: " + seatClass
        );
    }

    private void initList() {

        binding.progressBar.setVisibility(View.VISIBLE);

        OkHttpClient client =
                SupabaseClient.getClient();

        Request request =
                SupabaseClient
                        .getBaseRequestBuilder("Flights")
                        .get()
                        .addHeader(
                                "Accept",
                                "application/json"
                        )
                        .build();

        client.newCall(request)
                .enqueue(new Callback() {

                    @Override
                    public void onFailure(
                            @NonNull Call call,
                            @NonNull IOException e
                    ) {

                        Log.e(
                                "SUPABASE_ERROR",
                                e.getMessage()
                        );

                        runOnUiThread(() -> {

                            binding.progressBar
                                    .setVisibility(View.GONE);

                            Toast.makeText(
                                    Search.this,
                                    "Network Error",
                                    Toast.LENGTH_LONG
                            ).show();
                        });
                    }

                    @Override
                    public void onResponse(
                            @NonNull Call call,
                            @NonNull Response response
                    ) throws IOException {

                        if (!response.isSuccessful()
                                || response.body() == null) {

                            runOnUiThread(() -> {

                                binding.progressBar
                                        .setVisibility(View.GONE);

                                Toast.makeText(
                                        Search.this,
                                        "Server Error",
                                        Toast.LENGTH_LONG
                                ).show();
                            });

                            return;
                        }

                        String json =
                                response.body().string();

                        Log.d("SUPABASE_RAW", json);

                        Gson gson = new Gson();

                        Flight[] flights;

                        try {

                            flights =
                                    gson.fromJson(
                                            json,
                                            Flight[].class
                                    );

                        } catch (Exception e) {

                            Log.e(
                                    "JSON_PARSE",
                                    e.getMessage()
                            );

                            runOnUiThread(() -> {

                                Toast.makeText(
                                        Search.this,
                                        "JSON Parse Error",
                                        Toast.LENGTH_LONG
                                ).show();
                            });

                            return;
                        }

                        ArrayList<Flight> filtered =
                                new ArrayList<>();

                        if (flights != null) {

                            for (Flight f : flights) {

                                if (f == null) continue;

                                boolean matchFrom =
                                        f.getFrom().equalsIgnoreCase(from)
                                                || f.getFromShort().equalsIgnoreCase(from);

                                boolean matchTo =
                                        f.getTo().equalsIgnoreCase(to)
                                                || f.getToShort().equalsIgnoreCase(to);

                                boolean matchClass = true;

                                if (seatClass != null && !seatClass.isEmpty()) {
                                    String fClass = f.getClassSeat().toLowerCase();
                                    String sClass = seatClass.toLowerCase();
                                    // Lenient matching: Economy matches Economy Class
                                    matchClass = fClass.contains(sClass) || sClass.contains(fClass);
                                }

                                if (matchFrom && matchTo && matchClass) {
                                    filtered.add(f);
                                }
                            }
                        }

                        runOnUiThread(() -> {

                            binding.progressBar
                                    .setVisibility(View.GONE);

                            binding.flightCount.setText(
                                    filtered.size()
                                            + " Flights Found"
                            );

                            binding.resultsRecyclerView
                                    .setLayoutManager(
                                            new LinearLayoutManager(
                                                    Search.this
                                            )
                                    );

                            FlightAdapter adapter =
                                    new FlightAdapter(
                                            filtered,
                                            numPassenger
                                    );

                            binding.resultsRecyclerView
                                    .setAdapter(adapter);

                            if (filtered.isEmpty()) {

                                Toast.makeText(
                                        Search.this,
                                        "No Flights Found",
                                        Toast.LENGTH_LONG
                                ).show();
                            }
                        });
                    }
                });
    }
}
