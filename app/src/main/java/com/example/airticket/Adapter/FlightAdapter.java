package com.example.airticket.Adapter;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.airticket.Activity.SeatListActivity;
import com.example.airticket.Model.Flight;
import com.example.airticket.R;
import com.example.airticket.databinding.ViewholderFlighttBinding;

import java.util.ArrayList;

public class FlightAdapter extends RecyclerView.Adapter<FlightAdapter.Viewholder> {

    private final ArrayList<Flight> flights;
    private final int numPassenger;

    private Context context;

    public FlightAdapter(ArrayList<Flight> flights, int numPassenger) {

        this.flights = flights;
        this.numPassenger = numPassenger;
    }

    @NonNull
    @Override
    public Viewholder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        context = parent.getContext();

        ViewholderFlighttBinding binding =
                ViewholderFlighttBinding.inflate(
                        LayoutInflater.from(context),
                        parent,
                        false
                );

        return new Viewholder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull Viewholder holder, int position) {

        Flight flight = flights.get(position);

        Glide.with(context)
                .load(flight.getAirlineLogo())
                .placeholder(R.drawable.ic_launcher_background)
                .into(holder.binding.logo);

        holder.binding.fromTxt.setText(flight.getFrom());

        holder.binding.fromShortTxt.setText(flight.getFromShort());

        holder.binding.toTxt.setText(flight.getTo());

        holder.binding.toShortTxt.setText(flight.getToShort());

        holder.binding.classTxt.setText(flight.getClassSeat());

        holder.binding.arrivalTxt.setText(flight.getArriveTime());

        holder.binding.priceTxt1.setText(
                "UGX " + flight.getPrice()
        );
//
//        holder.binding.timeTxt.setText(flight.getTime());
//
//        holder.binding.airlineTxt.setText(
//                flight.getAirlineName()
//        );

        holder.itemView.setOnClickListener(v -> {

            Intent intent =
                    new Intent(context, SeatListActivity.class);

            intent.putExtra("flight", flight);

            intent.putExtra(
                    "numPassenger",
                    numPassenger
            );

            context.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {

        return flights != null ? flights.size() : 0;
    }

    public static class Viewholder
            extends RecyclerView.ViewHolder {

        ViewholderFlighttBinding binding;

        public Viewholder(
                ViewholderFlighttBinding binding
        ) {

            super(binding.getRoot());

            this.binding = binding;
        }
    }
}