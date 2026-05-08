package com.example.coba;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.bumptech.glide.Glide;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class DetailArtikel extends AppCompatActivity {
    private TextView titleTextView, contentTextView, dateTextView;
    private ImageView imageView;
    private int artikelId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail_artikel);

        titleTextView = findViewById(R.id.txtsubjudulartikel);
        contentTextView = findViewById(R.id.textviewdeskartikel);
        imageView = findViewById(R.id.imgviewartikeldetail);
        dateTextView = findViewById(R.id.tgldibuat);

        // Ambil artikel ID dari Intent
        artikelId = getIntent().getIntExtra("id_artikel", -1);
        Log.d("DetailArtikel", "Menerima artikel ID: " + artikelId);

        if (artikelId != -1) {
            // Buat API call untuk mengambil detail artikel berdasarkan artikelId
            APIService apiService = APIClient.getClient(DetailArtikel.this).create(APIService.class);
            apiService.getArtikelDetail(artikelId).enqueue(new Callback<ArtikelModel>() {
                @Override
                public void onResponse(Call<ArtikelModel> call, Response<ArtikelModel> response) {
                    if (response.isSuccessful() && response.body() != null) {
                        ArtikelModel artikel = response.body();
                        Log.d("DetailArtikel", "Artikel diterima: " + artikel.toString());
                        titleTextView.setText(artikel.getJudul());
                        contentTextView.setText(artikel.getKonten());
                        dateTextView.setText(artikel.getTgl_upload());
                        // Memastikan tanggal ditampilkan dengan benar
                        if (artikel.getTgl_upload() != null) {
                            dateTextView.setText(artikel.getTgl_upload());
                        } else {
                            dateTextView.setText("Tanggal tidak tersedia");
                        }

                        Log.d("DetailArtikel", "Berhasil mengambil data detail artikel.");
                    } else {
                        Log.d("DetailArtikel", "Response tidak berhasil, data kosong. Response code: " + response.code());
                        Log.d("DetailArtikel", "Response message: " + response.message());
                        Log.d("DetailArtikel", "Response raw body: " + response.raw().toString());
                    }
                }

                @Override
                public void onFailure(Call<ArtikelModel> call, Throwable t) {
                    Log.d("DetailArtikel", "Gagal mengambil detail artikel: " + t.getMessage());
                    // Tampilkan toast atau pesan error
                }
            });
        } else {
            Log.d("DetailArtikel", "ID artikel tidak valid");
        }
    }
}
