package com.example.airticket.Adapter;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;

import com.example.airticket.Model.Seat;
import com.example.airticket.R;
import com.example.airticket.databinding.SeatItemBinding;

import java.util.ArrayList;
import java.util.List;

public class SeatAdapter extends RecyclerView.Adapter<SeatAdapter.SeatViewHolder> {
    private final List<Seat> seatList;
    private final Context context;
    private final ArrayList<String> selectedSeatName = new ArrayList<>();
    private final SelectedSeat selectedSeat;

    public SeatAdapter(List<Seat> seatList, Context context, SelectedSeat selectedSeat) {
        this.seatList = seatList;
        this.context = context;
        this.selectedSeat = selectedSeat;
    }

    @NonNull
    @Override
    public SeatViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        SeatItemBinding binding = SeatItemBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        return new SeatViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull SeatViewHolder holder, int position) {
        Seat seat = seatList.get(position);
        holder.binding.seatImageView.setText(seat.getName());

        switch (seat.getStatus()) {
            case AVAILABLE:
                holder.binding.seatImageView.setBackgroundResource(R.drawable.ic_seat_available);
                holder.binding.seatImageView.setTextColor(ContextCompat.getColor(context, R.color.white));
                break;

            case SELECTED:
                holder.binding.seatImageView.setBackgroundResource(R.drawable.ic_seat_selected);
                holder.binding.seatImageView.setTextColor(ContextCompat.getColor(context, R.color.white));
                break;

            case UNAVAILABLE:
                holder.binding.seatImageView.setBackgroundResource(R.drawable.ic_seat_unavailable);
                holder.binding.seatImageView.setTextColor(ContextCompat.getColor(context, R.color.grey));
                break;

            case EMPTY:
                holder.binding.seatImageView.setBackgroundResource(R.drawable.ic_seat_empty);
                holder.binding.seatImageView.setTextColor(Color.parseColor("#000000"));
                break;
        }

        holder.binding.seatImageView.setOnClickListener(v -> {
            int currentPosition = holder.getAdapterPosition();
            if (currentPosition != RecyclerView.NO_POSITION) {
                Seat currentSeat = seatList.get(currentPosition);
                if (currentSeat.getStatus() == Seat.SeatStatus.AVAILABLE) {
                    currentSeat.setStatus(Seat.SeatStatus.SELECTED);
                    selectedSeatName.add(currentSeat.getName());
                    notifyItemChanged(currentPosition);

                } else if (currentSeat.getStatus() == Seat.SeatStatus.SELECTED) {
                    currentSeat.setStatus(Seat.SeatStatus.AVAILABLE);
                    selectedSeatName.remove(currentSeat.getName());
                    notifyItemChanged(currentPosition);
                }

                String selected = selectedSeatName.toString()
                        .replace("[", "")
                        .replace("]", "")
                        .replace(" ", "");

                selectedSeat.Return(selected, selectedSeatName.size());
            }
        });
    }

    @Override
    public int getItemCount() {
        return seatList.size();
    }

    public static class SeatViewHolder extends RecyclerView.ViewHolder {
        final SeatItemBinding binding;

        public SeatViewHolder(@NonNull SeatItemBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }
    }

    public interface SelectedSeat {
        void Return(String selectedName, int num);
    }
}