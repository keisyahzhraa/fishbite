package com.example.coba;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;

import java.util.List;

public class ArtikelAdapter extends RecyclerView.Adapter<ArtikelAdapter.ArtikelViewHolder> {
    private Context context;
    private List<ArtikelModel> artikelList;  // Ganti Artikel ke ArtikelModel

    // Konstruktor yang benar, pastikan context diteruskan
    public ArtikelAdapter(Context context, List<ArtikelModel> artikelList) {
        this.context = context;
        this.artikelList = artikelList;
    }

    @Override
    public ArtikelViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        // Gunakan parent.getContext() untuk mendapatkan context
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_artikel, parent, false);
        return new ArtikelViewHolder(view);
    }

    @Override
    public void onBindViewHolder(ArtikelViewHolder holder, int position) {
        ArtikelModel artikel = artikelList.get(position);  // Mendapatkan artikel berdasarkan posisi
        holder.titleTextView.setText(artikel.getJudul()); // Menampilkan judul artikel

        holder.lihatSelengkapnyaButton.setOnClickListener(v -> {
            Intent intent = new Intent(context, DetailArtikel.class);
            intent.putExtra("id_artikel", artikel.getId_artikel());  // Kirim ID artikel ke detail activity
            context.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return artikelList.size();
    }

    public static class ArtikelViewHolder extends RecyclerView.ViewHolder {
        TextView titleTextView, dateTextView;
        ImageView imageView;
        Button lihatSelengkapnyaButton;

        public ArtikelViewHolder(View itemView) {
            super(itemView);
            titleTextView = itemView.findViewById(R.id.txtartikel1);
            imageView = itemView.findViewById(R.id.imgartikel1);
            dateTextView = itemView.findViewById(R.id.tgldibuat);
            lihatSelengkapnyaButton = itemView.findViewById(R.id.lihatSelengkapnya1);
        }
    }
}
