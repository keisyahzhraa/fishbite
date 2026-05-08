package com.example.coba;

import java.util.List;

public class KeranjangResponse {

    private boolean success; // Status apakah request berhasil
    private List<KeranjangItem> data; // List data produk yang ada di keranjang

    // Getter dan Setter
    public boolean isSuccess() {
        return success;
    }

    public void setSuccess(boolean success) {
        this.success = success;
    }

    public List<KeranjangItem> getData() {
        return data;
    }

    public void setData(List<KeranjangItem> data) {
        this.data = data;
    }
}
