package com.example.coba;

import static android.widget.Toast.makeText;

import static com.example.coba.R.id.nav_artikel;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.MenuItem;
import android.view.View;
import android.widget.ImageButton;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.coba.R;

import com.google.android.material.bottomnavigation.BottomNavigationView;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

import java.util.ArrayList;
import java.util.List;

public class KategoriTawar extends AppCompatActivity {
    private RecyclerView recycler_view_produk;
    private ProdukAdapter productAdapter;
    private List<Produk> produkList;
    private List<Produk> filteredProdukList;
    private int id_kategori = 1;
    private ImageButton kategoritawar, kategorilaut, kategoripakan, kategoribibit;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_kategori_tawar);

        kategoribibit = findViewById(R.id.bgbibitkategori);
        kategoribibit = findViewById(R.id.buttonbibitkategori);
        kategoripakan = findViewById(R.id.bgpakankategori);
        kategoripakan = findViewById(R.id.buttonpakankategori);
        kategorilaut = findViewById(R.id.bglautkategori);
        kategorilaut = findViewById(R.id.buttonlautkategori);
        kategoritawar = findViewById(R.id.buttontawarkategori);
        kategoritawar = findViewById(R.id.bgtawarkategori);

        // Inisialisasi RecyclerView
        recycler_view_produk = findViewById(R.id.recycler_view_produk);
        produkList = new ArrayList<>(); // Pastikan list tidak null

        // Inisialisasi adapter
        productAdapter = new ProdukAdapter(this, produkList);
        recycler_view_produk.setLayoutManager(new GridLayoutManager(this, 2));
        recycler_view_produk.setAdapter(productAdapter);

        // Ambil data produk dari API
        id_kategori = 1;
        getProduk(id_kategori);


        kategoritawar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(KategoriTawar.this, KategoriTawar.class);
                startActivity(intent);
            }
        });

        kategorilaut.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(KategoriTawar.this, KategoriLaut.class);
                startActivity(intent);
            }
        });

        kategoripakan.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(KategoriTawar.this, PakanIkan.class);
                startActivity(intent);
            }
        });

        kategoribibit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(KategoriTawar.this, KategoriPembibitan.class);
                startActivity(intent);
            }
        });

        BottomNavigationView bottomNavigationView = findViewById(R.id.bottom_navigation);

        bottomNavigationView.setOnNavigationItemSelectedListener(new BottomNavigationView.OnNavigationItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem item) {
                int itemId = item.getItemId();
                if (itemId == R.id.nav_home) {
                    // Kembali ke halaman utama
                    Intent intent = new Intent(KategoriTawar.this, Home.class); // Halaman utama Anda
                    startActivity(intent);
                    finish(); // Mengakhiri KategoriTawar agar tidak ada di stack
                    return true;
                } else if (item.getItemId() == R.id.nav_artikel) {
                    Intent intentArtikel = new Intent(KategoriTawar.this, Artikel.class);
                    startActivity(intentArtikel);
                    return true;
                } else if (item.getItemId() == R.id.nav_profil) {
                    Intent intentProfil = new Intent(KategoriTawar.this, Profile.class);
                    startActivity(intentProfil);
                    return true;
                }
                return false;
            }
        });
    }


    private void getProduk(int id_kategori) {
        APIService apiService = APIClient.getClient(KategoriTawar.this).create(APIService.class);
        Call<ProdukResponse> call = apiService.getProdukByKategori(id_kategori);

        call.enqueue(new Callback<ProdukResponse>() {
            @Override
            public void onResponse(Call<ProdukResponse> call, Response<ProdukResponse> response) {
                if (response.isSuccessful() && response.body() != null) {
                    Log.d("KategoriTampil", "Data produk diterima: " + response.body().getData().size() + " item");
                    produkList.clear(); // Kosongkan list sebelum menambahkan data baru
                    produkList.addAll(response.body().getData()); // Menambahkan data baru ke produkList
                    productAdapter.notifyDataSetChanged(); // Beri tahu adapter untuk memperbarui data
                } else {
                    Log.e("KategoriTampil", "Gagal mendapatkan produk atau respons kosong");
                    makeText(KategoriTawar.this, "Gagal mengambil data produk", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<ProdukResponse> call, Throwable t) {
                Log.e("KategoriTampil", "Error: " + t.getMessage());
                Toast.makeText(KategoriTawar.this, "Error: " + t.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }
}


//    // Method untuk mengambil kategori dari API
//    private void getKategori() {
//        APIService apiService = APIClient.getClient("http://10.0.2.2:8000/api/kategori").create(APIService.class);
//        Call<KategoriResponse> call = apiService.getKategori();
//
//        call.enqueue(new Callback<KategoriResponse>() {
//            @Override
//            public void onResponse(Call<KategoriResponse> call, Response<KategoriResponse> response) {
//                if (response.isSuccessful() && response.body() != null) {
//                    KategoriResponse kategoriResponse = response.body();
//                    if (kategoriResponse.isSuccess() && kategoriResponse.getData() != null && !kategoriResponse.getData().isEmpty()) {
//                        kategoriList = kategoriResponse.getData();  // Ambil data kategori dari respons
//                        kategoriAdapter.notifyDataSetChanged();  // Menyegarkan adapter kategori
//                    } else {
//                        Log.e("KategoriTampil", "Data kategori kosong");
//                        Toast.makeText(KategoriTawar.this, "Data kategori kosong", Toast.LENGTH_SHORT).show();
//                    }
//                } else {
//                    Log.e("KategoriTampil", "Gagal mendapatkan kategori");
//                    Toast.makeText(KategoriTawar.this, "Gagal mengambil data kategori", Toast.LENGTH_SHORT).show();
//                }
//            }
//
//            @Override
//            public void onFailure(Call<KategoriResponse> call, Throwable t) {
//                Log.e("KategoriTampil", "Error: " + t.getMessage());
//                Toast.makeText(KategoriTawar.this, "Error: " + t.getMessage(), Toast.LENGTH_SHORT).show();
//            }
//        });
//    }


