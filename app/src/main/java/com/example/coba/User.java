package com.example.coba;

public class User {
    private String nama_customer;
    private String no_telp;
    private String alamat;

    public String getName()
    {
        return nama_customer;
    }

    public void setName(String name)
    {
        this.nama_customer = nama_customer;
    }

    public String getNo_telp() {
        return no_telp;
    }

    public void setNo_telp(String no_telp) {
        this.no_telp = no_telp;
    }

    public String getAlamat() {
        return alamat;
    }

    public void setAlamat(String alamat) {
        this.alamat = alamat;
    }
}

