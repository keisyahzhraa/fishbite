package com.example.coba;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.util.Log;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.gson.Gson;

import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class Keranjang extends AppCompatActivity {

    private RecyclerView recyclerView;
    private TextView texthargakeranjang;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_keranjang);

        recyclerView = findViewById(R.id.recyclerViewKeranjang);
        texthargakeranjang = findViewById(R.id.totalhargatxt);
        // Inisialisasi adapter dengan list kosong
        List<KeranjangItem> emptyList = new ArrayList<>();
        KeranjangAdapter adapter = new KeranjangAdapter(emptyList);
        recyclerView.setAdapter(adapter);

        // Inisialisasi RecyclerView dan set layout manager
        recyclerView = findViewById(R.id.recyclerViewKeranjang);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        // Ambil data keranjang dari API
        getKeranjangData();
    }

    private void getKeranjangData() {
        Retrofit retrofit = new Retrofit.Builder()
                .baseUrl("http://10.0.2.2:8000/api/") // Ganti dengan URL API Anda
                .addConverterFactory(GsonConverterFactory.create())
                .build();

        APIService apiService = retrofit.create(APIService.class);
        Call<KeranjangResponse> call = apiService.getKeranjang();

        call.enqueue(new Callback<KeranjangResponse>() {
            @Override
            public void onResponse(Call<KeranjangResponse> call, Response<KeranjangResponse> response) {
                if (response.isSuccessful() && response.body() != null) {
                    List<KeranjangItem> keranjangItems = response.body().getData();

                    if (keranjangItems != null && !keranjangItems.isEmpty()) {
                        // Set adapter dengan data keranjang
                        KeranjangAdapter adapter = new KeranjangAdapter(keranjangItems);
                        recyclerView.setAdapter(adapter);

                        // Hitung total harga
                        int totalHarga = 0;
                        for (KeranjangItem item : keranjangItems) {
                            totalHarga += item.getHarga() * item.getJumlah();
                        }

                        // Format total harga ke dalam format mata uang
                        NumberFormat formatRupiah = NumberFormat.getCurrencyInstance(new Locale("id", "ID"));
                        texthargakeranjang.setText("Total Harga: " + formatRupiah.format(totalHarga));
                    } else {
                        Log.e("Keranjang", "Data keranjang kosong");
                        texthargakeranjang.setText("Keranjang Anda kosong");
                    }
                } else {
                    Log.e("Keranjang", "Gagal mengambil data keranjang: " + response.errorBody());
                }
            }

            @Override
            public void onFailure(Call<KeranjangResponse> call, Throwable t) {
                Log.e("Keranjang", "Terjadi kesalahan: " + t.getMessage());
            }
        });
    }
}
