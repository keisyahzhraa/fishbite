package com.example.coba;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.bottomnavigation.BottomNavigationView;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class Profile extends AppCompatActivity {

    // Deklarasi variabel untuk TextView dan BottomNavigationView
    private TextView tvUsername, tvAddress, tvPhone, editprofile, card, logout, history, emptyCartMessage, emptyHistoryMessage;
    private BottomNavigationView bottomNavigationView1;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        // Inisialisasi elemen UI
        tvUsername = findViewById(R.id.username);
        tvAddress = findViewById(R.id.userAdress);
        tvPhone = findViewById(R.id.userPhone);
        logout = findViewById(R.id.logout);
        card = findViewById(R.id.card);
        bottomNavigationView1 = findViewById(R.id.bottom_navigation);
        editprofile = findViewById(R.id.editprofile);
        history = findViewById(R.id.history);
        emptyCartMessage = findViewById(R.id.emptyCartMessage);
        emptyHistoryMessage = findViewById(R.id.emptyHistoryMessage);
//
////        / Panggil metode untuk mendapatkan data pengguna
//        fetchUserProfile();
//    }

//    private void fetchUserProfile() {
//        // Inisialisasi ApiService
//        APIService apiService = APIClient.getClient(this).create(APIService.class); // Sesuaikan dengan implementasi ApiService Anda
//
//        // Panggil API dengan Retrofit
//        apiService.getProfileByEmail(email).enqueue(new Callback<User>() {
//            @Override
//            public void onResponse(Call<User> call, Response<User> response) {
//                if (response.isSuccessful() && response.body() != null) {
//                    User user = response.body();
//
//                    // Tampilkan data pengguna di TextView
//                    tvUsername.setText(user.getName());
//                    tvAddress.setText(user.getAlamat());
//                    tvPhone.setText(user.getNo_telp());
//                } else {
//                    Toast.makeText(Profile.this, "Gagal memuat data pengguna.", Toast.LENGTH_SHORT).show();
//                }
//            }
//
//            @Override
//            public void onFailure(Call<User> call, Throwable t) {
//                Toast.makeText(Profile.this, "Kesalahan jaringan: " + t.getMessage(), Toast.LENGTH_SHORT).show();
//            }
//        });

        // Menampilkan keranjang jika ada data
        SharedPreferences cartPreferences = getSharedPreferences("UserProfile", MODE_PRIVATE);
        String cart = cartPreferences.getString("cart", "");

        if (cart.isEmpty()) {
            // Jika keranjang kosong, sembunyikan tombol dan tampilkan pesan "Keranjang Kosong"
            card.setVisibility(View.GONE);  // Sembunyikan tombol keranjang
            emptyCartMessage.setVisibility(View.VISIBLE);  // Tampilkan pesan kosong
            emptyCartMessage.setText("Keranjang Anda kosong.");
        } else {
            // Jika keranjang ada, tampilkan data dan tombol keranjang
            card.setVisibility(View.VISIBLE);  // Tampilkan tombol keranjang
            emptyCartMessage.setVisibility(View.GONE);  // Sembunyikan pesan kosong
        }

        // Menampilkan riwayat pemesanan jika ada data
        SharedPreferences orderPreferences = getSharedPreferences("UserProfile", MODE_PRIVATE);
        String orders = orderPreferences.getString("orders", "");

        if (orders.isEmpty()) {
            // Jika riwayat pesanan kosong, sembunyikan tombol dan tampilkan pesan "Riwayat Pesanan Kosong"
            history.setVisibility(View.GONE);  // Sembunyikan tombol riwayat
            emptyHistoryMessage.setVisibility(View.VISIBLE);  // Tampilkan pesan kosong
            emptyHistoryMessage.setText("Riwayat pemesanan Anda kosong.");
        } else {
            // Jika riwayat pesanan ada, tampilkan tombol riwayat
            history.setVisibility(View.VISIBLE);  // Tampilkan tombol riwayat
            emptyHistoryMessage.setVisibility(View.GONE);  // Sembunyikan pesan kosong
        }

        // Set the selected item to 'Profil' when Profile activity is opened
        bottomNavigationView1.setSelectedItemId(R.id.nav_profil);

        // Aksi untuk tombol Edit Profile
        editprofile.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                Intent intent = new Intent(Profile.this, EditProfile.class);
                startActivity(intent);
            }
        });

        // Aksi untuk tombol Card (Keranjang)
        card.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                Intent intent = new Intent(Profile.this, Keranjang.class);
                startActivity(intent);
            }
        });

        // Aksi untuk tombol History
        history.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                Intent intent = new Intent(Profile.this, RiwayatPembelian.class);
                startActivity(intent);
            }
        });

        // Aksi untuk tombol Logout
        logout.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                Intent intent = new Intent(Profile.this, Login.class);
                intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                startActivity(intent);
                finish();
            }
        });

        // Set listener untuk item bottom navigation
        bottomNavigationView1.setOnNavigationItemSelectedListener(new BottomNavigationView.OnNavigationItemSelectedListener() {
            public boolean onNavigationItemSelected(@NonNull MenuItem item) {
                if (item.getItemId() == R.id.nav_home) {
                    Intent homeIntent = new Intent(Profile.this, Home.class);
                    startActivity(homeIntent);
                    return true;
                } else if (item.getItemId() == R.id.nav_artikel) {
                    Intent artikelIntent = new Intent(Profile.this, DetailArtikel.class);
                    startActivity(artikelIntent);
                    return true;
                } else if (item.getItemId() == R.id.nav_profil) {
                    Toast.makeText(Profile.this, "You are already in Profile", Toast.LENGTH_SHORT).show();
                    return true;
                }
                return false;
            }
        });
    }
}
