package com.example.coba;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.squareup.picasso.Picasso;

import java.io.IOException;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class DetailProduk extends AppCompatActivity {

    private ImageView imgProduk;
    private TextView txtNamaProduk, txtHargaProduk, txtStokProduk, txtDeskripsiProduk, txtcheckout, txtmasukkeranjang;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail_produk);

        // Inisialisasi view
        txtNamaProduk = findViewById(R.id.txtnamadetailproduk);
        txtDeskripsiProduk = findViewById(R.id.txtdeskripsidetailproduk);
        txtHargaProduk = findViewById(R.id.hargaproduk);
        txtStokProduk = findViewById(R.id.stokikan);
        imgProduk = findViewById(R.id.imgdetailproduk);
        txtcheckout = findViewById(R.id.txtcheckout);
        txtmasukkeranjang = findViewById(R.id.txtmasukkeranjang);


        // Ambil data dari Intent
        int produkId = getIntent().getIntExtra("produk_id", -1);
        String namaProduk = getIntent().getStringExtra("produk_nama");
        int hargaProduk = getIntent().getIntExtra("produk_harga", 0);
        int stokProduk = getIntent().getIntExtra("produk_stok", 0);
        String gambarProduk = getIntent().getStringExtra("produk_gambar");
        String deskripsiProduk = getIntent().getStringExtra("produk_deskripsi");

        // Pastikan data tidak null atau kosong
        if (namaProduk != null && !namaProduk.isEmpty()) {
            txtNamaProduk.setText(namaProduk);
        } else {
            txtNamaProduk.setText("Nama Produk Tidak Tersedia");
        }
        // Format harga dengan format yang lebih baik
        String formattedHarga = "Rp " + String.format("%,d", hargaProduk);
        txtHargaProduk.setText(formattedHarga);

        // Tampilkan stok produk
        txtStokProduk.setText("Stok: " + stokProduk);

        // Tampilkan deskripsi produk
        if (deskripsiProduk != null && !deskripsiProduk.isEmpty()) {
            txtDeskripsiProduk.setText(deskripsiProduk);
        } else {
            txtDeskripsiProduk.setText("Deskripsi tidak tersedia");
        }

        // Load gambar produk menggunakan Picasso
        if (gambarProduk != null && !gambarProduk.isEmpty()) {
            Picasso.get().load(gambarProduk).into(imgProduk);
        } else {
            imgProduk.setImageResource(R.drawable.ikan_gurame); // Gambar default jika tidak ada gambar
        }

        txtcheckout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(DetailProduk.this, DetailPemesananProduk.class);

                // Kirim data produk melalui intent
                intent.putExtra("produk_id", produkId);
                intent.putExtra("produk_nama", namaProduk);
                intent.putExtra("produk_harga", hargaProduk);
                intent.putExtra("produk_stok", stokProduk);
                intent.putExtra("produk_deskripsi", deskripsiProduk);
                intent.putExtra("produk_gambar", gambarProduk);
                intent.putExtra("produk_jumlah", 1);

                startActivity(intent);
            }
        });

        // Logika untuk menambahkan produk ke keranjang
        txtmasukkeranjang.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Menambahkan produk ke keranjang melalui API
                int jumlah = 1; // Misalnya, jumlah yang ditambahkan adalah 1
                addToCart(produkId, jumlah); // Memanggil method addToCart

                // Tampilkan Toast bahwa produk berhasil ditambahkan ke keranjang
                Toast.makeText(DetailProduk.this, "Produk berhasil ditambahkan ke keranjang", Toast.LENGTH_SHORT).show();

                // Redirect ke halaman Keranjang
                Intent intent = new Intent(DetailProduk.this, Keranjang.class);
                startActivity(intent);
            }
        });
    }

    private void addToCart(int produkId, int jumlah) {
        // Retrofit setup
        Retrofit retrofit = new Retrofit.Builder()
                .baseUrl("https://your-api-url.com/") // Ganti dengan URL API Anda
                .addConverterFactory(GsonConverterFactory.create())
                .build();

        APIService apiService = retrofit.create(APIService.class);

        // Misalnya, data yang akan dikirim ke API keranjang
        KeranjangItem request = new KeranjangItem();
        request.setProdukId(produkId);
        request.setNamaProduk(txtNamaProduk.getText().toString());
        request.setHarga(Integer.parseInt(txtHargaProduk.getText().toString().replace("Rp ", "").replace(",", "")));
        request.setGambar(request.getGambar()); // Ganti dengan URL gambar produk
        request.setJumlah(jumlah);

        // Mengirim request ke API untuk menambah produk ke keranjang
        Call<KeranjangResponse> call = apiService.addToCart(request);
        call.enqueue(new Callback<KeranjangResponse>() {
            @Override
            public void onResponse(Call<KeranjangResponse> call, Response<KeranjangResponse> response) {
                if (response.isSuccessful()) {
                    // Produk berhasil ditambahkan ke keranjang
                    Log.d("Keranjang", "Produk berhasil ditambahkan");
                } else {
                    // Tangani error jika response tidak sukses
                    Log.e("Keranjang", "Gagal menambahkan produk ke keranjang");
                }
            }

            @Override
            public void onFailure(Call<KeranjangResponse> call, Throwable t) {
                Log.e("Keranjang", "Terjadi kesalahan: " + t.getMessage());
            }
        });

    }
}
