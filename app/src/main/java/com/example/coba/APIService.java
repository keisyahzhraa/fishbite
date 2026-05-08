package com.example.coba;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.DELETE;
import retrofit2.http.POST;
import retrofit2.http.GET;
import retrofit2.http.Path;
import retrofit2.http.Query;

public interface APIService {

      @GET("customer")
      Call<UserResponse> getUser(@Query("email") String email);

      @POST("cust/login")  // Ganti dengan endpoint yang sesuai
      Call<LoginResponse> login(@Body LoginRequest loginRequest);

      // Endpoint untuk Register
      @POST("cust/add")
      Call<RegisterResponse> register(@Body RegisterRequest registerRequest);

      @GET("profile")
      Call<User> getProfileByEmail(@Query("email") String email);

      @GET("kategoriid") // Adjust the URL to match the correct API endpoint
      Call<KategoriResponse> getKategori();

      // Endpoint untuk mengambil produk berdasarkan kategori
      @GET("produk/{id_kategori}")
      Call<ProdukResponse> getProdukByKategori(@Path("id_kategori") int id_kategori);

      @GET("produk/{id_produk}")
      Call<Produk> getProdukById(@Path("id_produk") int id_produk);

      // Mendapatkan data customer
      @GET("customer")
      Call<List<Customer>> getCustomer();

      @GET("artikel")
      Call<List<ArtikelModel>> getArtikel();

      @GET("artikel/{id_artikel}")
      Call<ArtikelModel> getArtikelDetail(@Path("id_artikel") int id_artikel);

      @POST("pesanan/add")
      Call<PesananResponse> tambahPesanan(@Body TambahPesanan pesanan);

      // Mengambil data keranjang (untuk menampilkan semua produk yang ada di keranjang)
      @GET("keranjang")
      Call<KeranjangResponse> getKeranjang();

      // Menambahkan produk ke keranjang
      @POST("keranjang/add")
      Call<KeranjangResponse> addToCart(@Body KeranjangItem request);


      // Menghapus produk dari keranjang berdasarkan id_keranjang
      @DELETE("keranjang/hapus/{id_keranjang}")
      Call<KeranjangResponse> removeFromCart(@Path("id_keranjang") int idKeranjang);




}
