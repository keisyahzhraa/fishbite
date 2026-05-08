package com.example.coba;

public class Customer {
    private int id_customer;
    private String nama_customer;
    private String email;
    private String alamat;
    private String no_telp;

    // Getter and Setter
    public int getIdCustomer() {
        return id_customer;
    }

    public void setIdCustomer(int id_customer) {
        this.id_customer = id_customer;
    }

    public String getNamaCustomer() {
        return nama_customer;
    }

    public void setNamaCustomer(String nama_customer) {
        this.nama_customer = nama_customer;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getAlamat() {
        return alamat;
    }

    public void setAlamat(String alamat) {
        this.alamat = alamat;
    }

    public String getNoTelp() {
        return no_telp;
    }

    public void setNoTelp(String no_telp) {
        this.no_telp = no_telp;
    }
}
