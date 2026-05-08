package com.example.coba;

public class KeranjangRequest {

    private int idKeranjang;  // ID unik untuk keranjang (opsional, digunakan untuk update atau delete)
    private int produkId;     // ID produk
    private String namaProduk; // Nama produk
    private int harga;        // Harga produk
    private String gambar;    // URL gambar produk
    private int jumlah;       // Jumlah produk yang ada di keranjang

    // Getter dan Setter
    public int getIdKeranjang() {
        return idKeranjang;
    }

    public void setIdKeranjang(int idKeranjang) {
        this.idKeranjang = idKeranjang;
    }

    public int getProdukId() {
        return produkId;
    }

    public void setProdukId(int produkId) {
        this.produkId = produkId;
    }

    public String getNamaProduk() {
        return namaProduk;
    }

    public void setNamaProduk(String namaProduk) {
        this.namaProduk = namaProduk;
    }

    public int getHarga() {
        return harga;
    }

    public void setHarga(int harga) {
        this.harga = harga;
    }

    public String getGambar() {
        return gambar;
    }

    public void setGambar(String gambar) {
        this.gambar = gambar;
    }

    public int getJumlah() {
        return jumlah;
    }

    public void setJumlah(int jumlah) {
        this.jumlah = jumlah;
    }
}
