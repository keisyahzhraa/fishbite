package com.example.coba;

public class RegisterRequest {
    private String nama_customer;
    private String email;
    private String password;
    private String alamat;
    private String no_telp;

    public RegisterRequest(String nama_customer, String email, String password, String no_telp, String alamat) {
        this.nama_customer = nama_customer;
        this.email = email;
        this.password = password;
        this.no_telp = no_telp;
        this.alamat = alamat;
    }

    // Getter dan Setter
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

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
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

