package com.example.coba;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.squareup.picasso.Picasso;

import java.util.List;

public class KeranjangAdapter extends RecyclerView.Adapter<KeranjangAdapter.KeranjangViewHolder> {

    private List<KeranjangItem> keranjangItemList;
    private Context context;

    public KeranjangAdapter(List<KeranjangItem> keranjangItemList) {
        this.context = context;
        this.keranjangItemList = keranjangItemList;
    }

    @NonNull
    @Override
    public KeranjangViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_keranjang, parent, false);
        return new KeranjangViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull KeranjangViewHolder holder, int position) {
        KeranjangItem item = keranjangItemList.get(position);

        // Set data to views
        holder.txtNamaProduk.setText(item.getNamaProduk());
        holder.txtHarga.setText("Rp " + String.format("%,d", item.getHarga()));
        holder.txtJumlah.setText(String.valueOf(item.getJumlah()));

        // Load image using Picasso
        Picasso.get().load(item.getGambar()).into(holder.imgProduk);
    }

    @Override
    public int getItemCount() {
        return keranjangItemList.size();
    }

    public static class KeranjangViewHolder extends RecyclerView.ViewHolder {
        TextView txtNamaProduk, txtHarga, txtJumlah;
        ImageView imgProduk;

        public KeranjangViewHolder(View itemView) {
            super(itemView);
            txtNamaProduk = itemView.findViewById(R.id.textproduk);
            txtHarga = itemView.findViewById(R.id.texthargakeranjang);
            txtJumlah = itemView.findViewById(R.id.txtquantity);
            imgProduk = itemView.findViewById(R.id.imgviewlautproduk);
        }
    }
}

