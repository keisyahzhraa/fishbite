package com.example.coba;

import com.google.gson.annotations.SerializedName;

public class TambahPesanan {
    @SerializedName("id_produk")
    private int idProduk;

    @SerializedName("id_customer")
    private int idCustomer;

    @SerializedName("jumlah")
    private int jumlah;

    @SerializedName("total_harga")
    private int totalHarga;

    @SerializedName("metode_pembayaran")
    private String metodePembayaran;

    @SerializedName("bukti")
    private String bukti;

    @SerializedName("status")
    private String status;

    // Getter dan Setter

    public int getIdProduk() { return idProduk; }
    public void setIdProduk(int idProduk) { this.idProduk = idProduk; }

    public int getIdCustomer() { return idCustomer; }
    public void setIdCustomer(int idCustomer) { this.idCustomer = idCustomer; }

    public int getJumlah() { return jumlah; }
    public void setJumlah(int jumlah) { this.jumlah = jumlah; }

    public int getTotalHarga() { return totalHarga; }
    public void setTotalHarga(int totalHarga) { this.totalHarga = totalHarga; }

    public String getMetodePembayaran() { return metodePembayaran; }
    public void setMetodePembayaran(String metodePembayaran) { this.metodePembayaran = metodePembayaran; }

    public String getBukti() { return bukti; }
    public void setBukti(String bukti) { this.bukti = bukti; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
