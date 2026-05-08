package com.example.coba;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class DetailPemesananProduk extends AppCompatActivity {

    private TextView txtSubHarga, txtHargaProduk;
    private TextView txtBiayaLayanan;
    private TextView txtTotalHarga;
    private TextView txtNamaDetailPesanan;
    private TextView txtBanyakPesanan;
    private Spinner spinnerPembayaran;
    private Button btnUploadBukti, btnCheckout;
    private int idProduk, idCustomer, jumlah;
    private double subHarga, biayaLayanan = 2000; // Biaya layanan default
    private String metodePembayaran = "BCA"; // Metode pembayaran default
    private String buktiPembayaran = ""; // Variabel untuk bukti pembayaran
    private int hargaProduk;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail_pemesanan_produk);

        // Inisialisasi komponen UI
        txtNamaDetailPesanan = findViewById(R.id.txtnamadetailpesanan);
        txtSubHarga = findViewById(R.id.subharga); // Ganti dengan txtSubHarga
        txtBiayaLayanan = findViewById(R.id.biayalayanan); // Ganti dengan txtBiayaLayanan
        txtTotalHarga = findViewById(R.id.totalhargatxt); // Ganti dengan txtTotalHarga
        txtHargaProduk = findViewById(R.id.txthargadetailpesanan);
        txtBanyakPesanan = findViewById(R.id.txtbanyakpesanan);
        Button btnCheckout = findViewById(R.id.btnCheckout);

        // Ambil data dari Intent
        idProduk = getIntent().getIntExtra("produk_id", -1);
        String namaProduk = getIntent().getStringExtra("produk_nama");
        hargaProduk = getIntent().getIntExtra("produk_harga", 0);
        String deskripsiProduk = getIntent().getStringExtra("produk_deskripsi");

        // Log data yang diterima dari Intent
        Log.d("DetailPemesananProduk", "Produk ID: " + idProduk + ", Nama Produk: " + namaProduk);

        // Set data ke UI
        txtNamaDetailPesanan.setText(namaProduk);
        txtHargaProduk.setText(String.format("Rp %d", hargaProduk));

        // Ambil detail produk berdasarkan idProduk
        getProductDetails(idProduk);  // Pastikan memanggil getProductDetails

        btnCheckout.setOnClickListener(v -> {
            // Ambil data customer dan jumlah pesanan
            idCustomer = getIdCustomer();  // Pastikan Anda mendapatkan idCustomer dengan benar
            jumlah = Integer.parseInt(txtBanyakPesanan.getText().toString());  // Ambil jumlah dari input

            // Kirim data pesanan ke API
            checkoutPesanan(idProduk, idCustomer, jumlah, hargaProduk, "Transfer", "Bukti Pembayaran");
        });
    }

    private int getIdCustomer() {
        SharedPreferences preferences = getSharedPreferences("token", MODE_PRIVATE);
        return preferences.getInt("id_customer", 1); // Mengembalikan nilai id_customer yang benar
    }

    // Fungsi untuk mendapatkan detail produk dan menghitung harga
    private void getProductDetails(int idProduk) {
        Retrofit retrofit = new Retrofit.Builder()
                .baseUrl("http://10.0.2.2:8000/api/") // Ganti dengan base URL API
                .addConverterFactory(GsonConverterFactory.create())
                .build();

        APIService apiService = retrofit.create(APIService.class);

        Log.d("API", "Memanggil API untuk mendapatkan detail produk dengan ID: " + idProduk);

        apiService.getProdukById(idProduk).enqueue(new Callback<Produk>() {
            @Override
            public void onResponse(Call<Produk> call, Response<Produk> response) {
                if (response.isSuccessful() && response.body() != null) {
                    Produk produk = response.body();
                    Log.d("API", "Data produk berhasil diambil: " + produk.getNamaProduk());

                    // Mengambil harga produk dan mengalikan dengan jumlah
                    subHarga = produk.getHarga() * jumlah; // Jumlah yang dimasukkan oleh pengguna
                    if (txtSubHarga != null) {
                        txtSubHarga.setText(String.format("Rp %.2f", subHarga)); // Format angka untuk Subharga
                    } else {
                        Log.e("DetailPemesananProduk", "txtSubHarga tidak ditemukan");
                    }

                    // Hitung harga total
                    hitungHarga();  // Perbarui perhitungan harga
                } else {
                    Log.d("API", "Gagal mengambil data produk, response kosong atau tidak sukses");
                    Toast.makeText(DetailPemesananProduk.this, "Gagal memuat data produk", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<Produk> call, Throwable t) {
                Log.e("API", "Error: " + t.getMessage());
                Toast.makeText(DetailPemesananProduk.this, "Error: " + t.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }

    // Hitung total harga berdasarkan subharga dan biaya layanan
    private void hitungHarga() {
        double totalHarga = subHarga + biayaLayanan;
        txtTotalHarga.setText(String.format("Total Harga: Rp %.2f", totalHarga)); // Format total harga
    }

    private void checkoutPesanan(int idProduk, int idCustomer, int jumlah, int hargaProduk, String metodePembayaran, String buktiPembayaran) {
        Log.d("Pesanan", "idProduk: " + idProduk + ", idCustomer: " + idCustomer + ", jumlah: " + jumlah);

        // Hitung total harga
        int totalHarga = jumlah * hargaProduk;

        // Kirim data pesanan ke API
        TambahPesanan pesanan = new TambahPesanan();
        pesanan.setIdProduk(idProduk);
        pesanan.setIdCustomer(idCustomer);
        pesanan.setJumlah(jumlah);
        pesanan.setTotalHarga(totalHarga);
        pesanan.setMetodePembayaran(metodePembayaran);
        pesanan.setBukti(buktiPembayaran);
        pesanan.setStatus("Pending");

        Retrofit retrofit = new Retrofit.Builder()
                .baseUrl("http://10.0.2.2:8000/api/") // Base URL API Anda
                .addConverterFactory(GsonConverterFactory.create())
                .build();

        APIService apiService = retrofit.create(APIService.class);

        // Log sebelum mengirim request
        Log.d("Pesanan", "Mengirim data pesanan ke API: " + pesanan.toString());

        apiService.tambahPesanan(pesanan).enqueue(new Callback<PesananResponse>() {
            @Override
            public void onResponse(Call<PesananResponse> call, Response<PesananResponse> response) {
                if (response.isSuccessful() && response.body() != null) {
                    PesananResponse pesananResponse = response.body();
                    Log.d("Pesanan", "Response berhasil: " + pesananResponse.getMessage());
                    Toast.makeText(DetailPemesananProduk.this, "Pesanan Berhasil: " + pesananResponse.getMessage(), Toast.LENGTH_SHORT).show();
                    Intent intent = new Intent(DetailPemesananProduk.this, PembayaranSelesai.class);
                    startActivity(intent);
                } else {
                    Log.d("Pesanan", "Gagal membuat pesanan");
                    Toast.makeText(DetailPemesananProduk.this, "Gagal membuat pesanan", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<PesananResponse> call, Throwable t) {
                Log.e("Pesanan", "Terjadi kesalahan: " + t.getMessage());
                Toast.makeText(DetailPemesananProduk.this, "Terjadi kesalahan: " + t.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }

}
