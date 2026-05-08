package com.example.coba;

import java.util.List;

public class KategoriResponse {
    private boolean success;  // Ubah status menjadi success karena respons menggunakan success
    private String message;   // Menambahkan message untuk menangani pesan dari respons
    private List<Kategori> data;  // Data kategori

    public boolean isSuccess() {
        return success;
    }

    public void setSuccess(boolean success) {
        this.success = success;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public List<Kategori> getData() {
        return data;
    }

    public void setData(List<Kategori> data) {
        this.data = data;
    }
}
