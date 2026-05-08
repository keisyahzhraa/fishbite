package com.example.coba;

import android.content.Context;
import android.content.Intent;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.squareup.picasso.Picasso;

import java.util.ArrayList;
import java.util.List;

public class ProdukAdapter extends RecyclerView.Adapter<ProdukAdapter.ProdukViewHolder> {
    private List<Produk> produkList;
    private Context context;

    // Konstruktor untuk menerima context dan produkList
    public ProdukAdapter(Context context, List<Produk> produkList) {
        this.context = context;
        this.produkList = produkList != null ? produkList : new ArrayList<>(); // Pastikan list tidak null
    }

    // Menentukan jenis tampilan berdasarkan id_kategori
    @Override
    public int getItemViewType(int position) {
        Produk produk = produkList.get(position);
        return produk.getIdKategori(); // Menggunakan id_kategori sebagai viewType
    }

    @NonNull
    @Override
    public ProdukViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;
        switch (viewType) {
            case 1: // Kategori tawar
                view = LayoutInflater.from(context).inflate(R.layout.item_produk, parent, false);
                break;
            case 2: // Kategori laut
                view = LayoutInflater.from(context).inflate(R.layout.item_laut, parent, false);
                break;
            case 3: // Kategori pakan ikan
                view = LayoutInflater.from(context).inflate(R.layout.item_pakan, parent, false);
                break;
            case 4: // Kategori bibit ikan
                view = LayoutInflater.from(context).inflate(R.layout.item_bibit, parent, false);
                break;
            default: // Default layout
                view = LayoutInflater.from(context).inflate(R.layout.item_produk, parent, false);
                break;
        }
        return new ProdukViewHolder(view);
    }

    // Fungsi untuk memfilter produk berdasarkan kategori
    public void filterByCategory(int idKategori) {
        List<Produk> filteredList = new ArrayList<>();
        for (Produk produk : produkList) {
            if (produk.getIdKategori() == idKategori) {
                filteredList.add(produk);
            }
        }
        this.produkList = filteredList; // Perbarui daftar produk
        notifyDataSetChanged(); // Perbarui tampilan RecyclerView
    }

    @Override
    public void onBindViewHolder(@NonNull ProdukViewHolder holder, int position) {
        Produk produk = produkList.get(position);  // Mendapatkan data produk berdasarkan posisi

        // Set data ke TextView dan ImageView
        holder.namaProduk.setText(produk.getNamaProduk());
        holder.hargaProduk.setText(String.valueOf(produk.getHarga()));
        holder.stokProduk.setText(String.valueOf(produk.getStok()));

        // Load gambar produk menggunakan Picasso
        if (produk.getGambar() != null && !produk.getGambar().isEmpty()) {
            Picasso.get().load(produk.getGambar()).into(holder.imgProduk);
        } else {
            holder.imgProduk.setImageResource(R.drawable.ikan_gurame); // Gambar default
        }

        // Tambahkan listener untuk item klik
        holder.imgbuttontawarproduk.setOnClickListener(v -> {
            // Log untuk debugging klik produk
            Log.d("ProdukAdapter", "Produk diklik: " + produk.getNamaProduk());

            // Membuat intent dan mengirim data ke DetailProduk
            Intent intent = new Intent(context, DetailProduk.class);
            intent.putExtra("produk_id", produk.getIdProduk());
            intent.putExtra("produk_nama", produk.getNamaProduk());
            intent.putExtra("produk_harga", produk.getHarga());
            intent.putExtra("produk_stok", produk.getStok());
            intent.putExtra("produk_gambar", produk.getGambar());
            intent.putExtra("produk_deskripsi", produk.getDeskripsi());

            // Log data yang dikirim ke DetailProduk
            Log.d("ProdukAdapter", "Data dikirim ke DetailProduk:");
            Log.d("ProdukAdapter", "ID Produk: " + produk.getIdProduk());
            Log.d("ProdukAdapter", "Nama Produk: " + produk.getNamaProduk());
            Log.d("ProdukAdapter", "Harga: " + produk.getHarga());
            Log.d("ProdukAdapter", "Stok: " + produk.getStok());
            Log.d("ProdukAdapter", "Deskripsi: " + produk.getDeskripsi());

            // Mulai aktivitas detail
            context.startActivity(intent);

        });
    }


    @Override
    public int getItemCount() {
        return produkList != null ? produkList.size() : 0;  // Menghindari NullPointerException
    }

    public static class ProdukViewHolder extends RecyclerView.ViewHolder {
        ImageButton imgbuttontawarproduk;
        ImageView imgProduk;
        TextView namaProduk, hargaProduk, stokProduk;

        public ProdukViewHolder(View itemView) {
            super(itemView);
            imgProduk = itemView.findViewById(R.id.imgviewtawarproduk);
            namaProduk = itemView.findViewById(R.id.textnamaproduktawar);
            hargaProduk = itemView.findViewById(R.id.texthargaproduktawar);
            stokProduk = itemView.findViewById(R.id.txtstokkategoritawar);
            imgbuttontawarproduk = itemView.findViewById(R.id.imgbuttontawarproduk);

//            Log untuk memastikan view ditemukan
            Log.d("ProdukAdapter", "ProdukViewHolder: imgProduk: " + imgProduk);
            Log.d("ProdukAdapter", "ProdukViewHolder: namaProduk: " + namaProduk);
            Log.d("ProdukAdapter", "ProdukViewHolder: hargaProduk: " + hargaProduk);
            Log.d("ProdukAdapter", "ProdukViewHolder: stokProduk: " + stokProduk);
        }
    }
}

