package com.example.kelompok6;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class PembahasanAdapter extends RecyclerView.Adapter<PembahasanAdapter.ViewHolder> {

    private final ArrayList<Soal> listSoal;

    public PembahasanAdapter(ArrayList<Soal> listSoal) {
        this.listSoal = listSoal;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_pembahasan, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Soal soal = listSoal.get(position);
        holder.tvPertanyaan.setText((position + 1) + ". " + soal.getPertanyaan());
        
        String jawabanText = "";
        switch (soal.getJawaban()) {
            case "A": jawabanText = "A. " + soal.getOpsiA(); break;
            case "B": jawabanText = "B. " + soal.getOpsiB(); break;
            case "C": jawabanText = "C. " + soal.getOpsiC(); break;
            case "D": jawabanText = "D. " + soal.getOpsiD(); break;
        }
        
        holder.tvJawabanBenar.setText("Jawaban Benar: " + jawabanText);
        holder.tvPenjelasan.setText(soal.getPenjelasan());
    }

    @Override
    public int getItemCount() {
        return listSoal.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvPertanyaan, tvJawabanBenar, tvPenjelasan;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvPertanyaan = itemView.findViewById(R.id.tvPertanyaan);
            tvJawabanBenar = itemView.findViewById(R.id.tvJawabanBenar);
            tvPenjelasan = itemView.findViewById(R.id.tvPenjelasan);
        }
    }
}
