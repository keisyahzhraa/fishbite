package com.example.coba;

import static android.widget.Toast.makeText;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import android.widget.ViewFlipper;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.bottomnavigation.BottomNavigationView;

import org.json.JSONObject;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class Home extends AppCompatActivity {


    // Deklarasi variabel untuk ImageButton dan BottomNavigationView
    private ImageButton imgbtnkategoritawar, imgbtnkategorilaut, imgbtnkategoripakan, imgbtnkategoribibit;
    private BottomNavigationView bottomNavigationView1;
    private TextView tvHelloCasie, tvWelcomeCasie, tvKategoriTawar, tvKategoriLaut, tvKategoriPakan, tvKategoriBibit;
    private Button lihatSelengkapnya1, lihatSelengkapnya2, btnkirimfaq_home;
    private ImageView iconCart, iconProfile;
    private ViewFlipper viewFlipper;
    private APIService apiService;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        // Inisialisasi elemen-elemen ImageButton
        imgbtnkategoribibit = findViewById(R.id.imgbtnkategoribibit);
        imgbtnkategoripakan = findViewById(R.id.imgbtnkategoripakan);
        imgbtnkategorilaut = findViewById(R.id.imgbtnkategorilaut);
        imgbtnkategoritawar = findViewById(R.id.imgbtnkategoritawar);
        tvHelloCasie = findViewById(R.id.tvHelloCasie);
        tvWelcomeCasie = findViewById(R.id.tvWelcomeCasie);
        tvKategoriTawar = findViewById(R.id.textkategori_tawar);
        tvKategoriLaut = findViewById(R.id.textkategori_laut);
        tvKategoriBibit = findViewById(R.id.textkategori_bibit);
        tvKategoriPakan = findViewById(R.id.textkategori_pakan);
        lihatSelengkapnya1 = findViewById(R.id.lihatSelengkapnya1);
        lihatSelengkapnya2 = findViewById(R.id.lihatSelengkapnya2);
        btnkirimfaq_home = findViewById(R.id.btnkirimfaq_home);
        iconCart = findViewById(R.id.iconCart);
        iconProfile = findViewById(R.id.iconProfile);

//        APIService apiService = APIClient.getClient(Home.this).create(APIService.class);

        // Inisialisasi ViewFlipper
        viewFlipper = findViewById(R.id.viewFlipper);
        viewFlipper.setFlipInterval(3000); // Ganti gambar setiap 3 detik
        viewFlipper.startFlipping();

        Intent intent = getIntent();
        String userEmail = intent.getStringExtra("USER_EMAIL");

        apiService = APIClient.getClient(this).create(APIService.class);

        if ((userEmail != null && !userEmail.isEmpty())) {
            fetchUserName(userEmail);
        } else {
            tvHelloCasie.setText("Hallo, Pengguna");
        }

        getKategori(apiService);
    }

    private void fetchUserName(String email) {
        apiService.getProfileByEmail(email).enqueue(new Callback<User>() {
            @Override
            public void onResponse(Call<User> call, Response<User> response) {
                if (response.isSuccessful() && response.body() != null) {
                    String namaCustomer = response.body().getName();
                    tvHelloCasie.setText("Hallo, " + namaCustomer + "!");
                } else {
                    tvHelloCasie.setText("Hallo, Pengguna");
                    Toast.makeText(Home.this, "Gagal memuat data pengguna", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<User> call, Throwable t) {
                tvHelloCasie.setText("Hallo, Pengguna");
                Toast.makeText(Home.this, "Kesalahan jaringan: " + t.getMessage(), Toast.LENGTH_SHORT).show();

            }
        });
    }

//    private void fetchUserName(String email) {
//        APIService.getUserProfile(email).enqueue(new Callback<Customer>() {
//            @Override
//            public void onResponse(Call<Customer> call, Response<Customer> response) {
//                if (response.isSuccessful() && response.body() != null) {
//                    String namaCustomer = response.body().getNamaCustomer();
//                    tvHelloCasie.setText("Hallo, " + namaCustomer + "!");
//                } else {
//                    tvHelloCasie.setText("Hallo, Pengguna");
//                    Toast.makeText(Home.this, "Gagal memuat data pengguna", Toast.LENGTH_SHORT).show();
//                }
//            }
//
//            @Override
//            public void onFailure(Call<Customer> call, Throwable t) {
//                tvHelloCasie.setText("Hallo, Pengguna");
//                Toast.makeText(Home.this, "Kesalahan jaringan: " + t.getMessage(), Toast.LENGTH_SHORT).show();
//            }
//        });
//    }

    private void getKategori(APIService apiService) {
        // Call should return a KategoriResponse, not just List<Kategori>
        Call<KategoriResponse> call = apiService.getKategori();  // Use APIService instance directly
        call.enqueue(new Callback<KategoriResponse>() {
            @Override
            public void onResponse(Call<KategoriResponse> call, Response<KategoriResponse> response) {
                if (response.isSuccessful() && response.body() != null && response.body().isSuccess()) {
                    // Use response.body().getData() to get the list of categories
                    List<Kategori> kategoriList = response.body().getData();
                    // Memperbarui teks berdasarkan data kategori
                    for (Kategori kategori : kategoriList) {
                        switch (kategori.getId()) {
                            case 1: // ID kategori untuk "Tawar"
                                // Tambahkan OnClickListener untuk redirect ke aktivitas KategoriTawarActivity
                                imgbtnkategoritawar.setOnClickListener(v -> {
                                    Intent intent = new Intent(Home.this, KategoriTawar.class);
                                    startActivity(intent);
                                });
                                break;
                            case 2: // ID kategori untuk "Laut"
                                tvKategoriLaut.setText(kategori.getKategori());
                                break;
                            case 3: // ID kategori untuk "Pakan"
                                tvKategoriPakan.setText(kategori.getKategori());
                                break;
                            case 4: // ID kategori untuk "Bibit"
                                tvKategoriBibit.setText(kategori.getKategori());
                                break;
                        }
                    }
                } else {
                    Log.e("Home", "Gagal mengambil kategori: " + response.code());
                    Toast.makeText(Home.this, "Gagal mendapatkan kategori.", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<KategoriResponse> call, Throwable t) {
                Log.e("Home", "Kesalahan: " + t.getMessage());
                Toast.makeText(Home.this, "Kesalahan: " + t.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });

        // Set event listener untuk tombol "Lihat Selengkapnya" pertama
        lihatSelengkapnya1.setOnClickListener(v -> {
            Intent intent1 = new Intent(Home.this, DetailArtikel.class);
            intent1.putExtra("newsId", 1); // Kirim ID berita pertama
            intent1.putExtra("IMAGE_RESOURCE", R.drawable.berita1); // Kirim gambar untuk berita pertama
            startActivity(intent1);
        });

        // Set event listener untuk tombol "Lihat Selengkapnya" kedua
        lihatSelengkapnya2.setOnClickListener(v -> {
            Intent intent1 = new Intent(Home.this, DetailArtikel.class);
            intent1.putExtra("newsId", 2); // Kirim ID berita kedua
            intent1.putExtra("IMAGE_RESOURCE", R.drawable.berita2); // Kirim gambar untuk berita kedua
            startActivity(intent1);
        });

        // Event listener untuk ikon keranjang
        iconCart.setOnClickListener(v -> {
            Intent intent1 = new Intent(Home.this, Keranjang.class);
            startActivity(intent1);
        });

        // Event listener untuk ikon profil
        iconProfile.setOnClickListener(v -> {
            Intent intent1 = new Intent(Home.this, Profile.class);
            startActivity(intent1);
        });

        // Set event listener untuk kirim faq
        btnkirimfaq_home.setOnClickListener(v -> {
            Intent intent1 = new Intent(Home.this, FormFaq.class);
            startActivity(intent1);
        });

        BottomNavigationView bottomNavigationView = findViewById(R.id.bottom_navigation);

        bottomNavigationView.setOnNavigationItemSelectedListener(new BottomNavigationView.OnNavigationItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem item) {
                if (item.getItemId() == R.id.nav_home) {
                    makeText(Home.this, "", Toast.LENGTH_SHORT).show();makeText(Home.this, "Store selected", Toast.LENGTH_SHORT).show();
//                    bottomNavigationView.setSelectedItemId(R.id.menu_store);
                    return true;
                } else if (item.getItemId() == R.id.nav_artikel) {
                    Intent intent = new Intent(Home.this, Artikel.class);
                    startActivity(intent);
                    return true;
                } else if (item.getItemId() == R.id.nav_profil) {
                    Intent intent = new Intent(Home.this, Profile.class);
                    startActivity(intent);
//                    bottomNavigationView.setSelectedItemId(R.id.menu_profile);
                    return true;
                } else {
                    return false;
                }
            }
        });
    }
}


//        // Mengambil data dari Intent
//        Intent intent = getIntent();
//        String username = intent.getStringExtra("username"); // Mengambil nama pengguna dari Intent
//
//        // Debug log untuk memastikan bahwa username diterima
//        Log.d("HomeActivity", "Received username: " + username);
//
//        // Menampilkan nama pengguna di TextView jika tidak null
//        if (username != null && !username.isEmpty()) {
//            tvHelloCasie.setText("Hallo, " + username + "!");
//        } else {
//            // Jika username tidak ada atau kosong, tampilkan pesan default
//            tvHelloCasie.setText("Hallo, Pengguna!");
//        }

//        // Event listener untuk kategori
//        imgbtnkategoritawar.setOnClickListener(v -> {
//            Intent intent1 = new Intent(Home.this, KategoriTawar.class);
//            startActivity(intent1);
//        });
//
//        imgbtnkategorilaut.setOnClickListener(v -> {
//            Intent intent1 = new Intent(Home.this, KategoriLaut.class);
//            startActivity(intent1);
//        });
//
//        imgbtnkategoripakan.setOnClickListener(v -> {
//            Intent intent1 = new Intent(Home.this, PakanIkan.class);
//            startActivity(intent1);
//        });
//
//        imgbtnkategoribibit.setOnClickListener(v -> {
//            Intent intent1 = new Intent(Home.this, KategoriPembibitan.class);
//            startActivity(intent1);
//        });
