package com.example.coba;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.util.Log;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class Artikel extends AppCompatActivity {
    private RecyclerView recyclerView;
    private ArtikelAdapter artikelAdapter;
    private List<ArtikelModel> artikelList;  // Ganti dengan ArtikelModel

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_artikel);

        // Inisialisasi artikelList dengan array list
        artikelList = new ArrayList<>();

        // Inisialisasi RecyclerView dan set layout manager
        recyclerView = findViewById(R.id.recyclerViewArtikel);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        // Inisialisasi Adapter dan set ke RecyclerView
        artikelAdapter = new ArtikelAdapter(Artikel.this, artikelList); // Menambahkan context
        recyclerView.setAdapter(artikelAdapter);

        // Membuat API request untuk mengambil data artikel
        APIService apiService = APIClient.getClient(Artikel.this).create(APIService.class);
        apiService.getArtikel().enqueue(new Callback<List<ArtikelModel>>() {  // Pastikan menggunakan ArtikelModel
            @Override
            public void onResponse(Call<List<ArtikelModel>> call, Response<List<ArtikelModel>> response) {
                if (response.isSuccessful()) {
                    if (response.body() != null) {
                        artikelList.clear();
                        artikelList.addAll(response.body());
                        artikelAdapter.notifyDataSetChanged();
                        Log.d("Artikel", "Berhasil mengambil data artikel.");
                    } else {
                        Log.d("Artikel", "Data artikel kosong.");
                        Toast.makeText(Artikel.this, "Tidak ada data artikel.", Toast.LENGTH_SHORT).show();
                    }
                } else {
                    Log.d("Artikel", "Response gagal dengan kode: " + response.code());
                    Toast.makeText(Artikel.this, "Gagal mengambil data artikel. Kode respons: " + response.code(), Toast.LENGTH_SHORT).show();
                }
            }


            @Override
            public void onFailure(Call<List<ArtikelModel>> call, Throwable t) {
                Log.d("Artikel", "Gagal mengambil data artikel: " + t.getMessage());
                Toast.makeText(Artikel.this, "Gagal mengambil data artikel", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
