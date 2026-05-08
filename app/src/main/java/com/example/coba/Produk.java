package com.example.coba;

import com.google.gson.annotations.SerializedName;

public class Produk {
    @SerializedName("id_produk")
    private int idProduk;

    @SerializedName("id_admin")
    private int idAdmin;

    @SerializedName("id_produsen")
    private int idProdusen;

    @SerializedName("id_kategori")
    private int idKategori;

    @SerializedName("nama_produk")
    private String namaProduk;

    @SerializedName("gambar")
    private String gambar;

    @SerializedName("deskripsi")
    private String deskripsi;

    @SerializedName("harga")
    private int harga;

    @SerializedName("stok")
    private int stok;

    // Getter dan Setter
    public int getIdProduk() {
        return idProduk;
    }

    public void setIdProduk(int idProduk) {
        this.idProduk = idProduk;
    }

    public int getIdAdmin() {
        return idAdmin;
    }

    public void setIdAdmin(int idAdmin) {
        this.idAdmin = idAdmin;
    }

    public int getIdProdusen() {
        return idProdusen;
    }

    public void setIdProdusen(int idProdusen) {
        this.idProdusen = idProdusen;
    }

    public int getIdKategori() {
        return idKategori;
    }

    public void setIdKategori(int idKategori) {
        this.idKategori = idKategori;
    }

    public String getNamaProduk() {
        return namaProduk;
    }

    public void setNamaProduk(String namaProduk) {
        this.namaProduk = namaProduk;
    }

    public String getGambar() {
        return gambar;
    }

    public void setGambar(String gambar) {
        this.gambar = gambar;
    }

    public String getDeskripsi() {
        return deskripsi;
    }

    public void setDeskripsi(String deskripsi) {
        this.deskripsi = deskripsi;
    }

    public int getHarga() {
        return harga;
    }

    public void setHarga(int harga) {
        this.harga = harga;
    }

    public int getStok() {
        return stok;
    }

    public void setStok(int stok) {
        this.stok = stok;
    }
}
