package com.example.coba;

public class LoginRequest {
    private String id_customer;
    private String nama_customer;
    private String email;
    private String password;

    public LoginRequest(String email, String password) {
        this.email = email;
        this.password=password;
    }

    // Getter dan Setter untuk id_customer
    public String getIdCustomer() {
        return id_customer;
    }

    public void setIdCustomer(String id_customer) {
        this.id_customer = id_customer;
    }

    // Getter dan Setter untuk nama_customer
    public String getNama_customer() {
        return nama_customer;
    }

    public void setNama_customer(String nama_customer) {
        this.nama_customer = nama_customer;
    }

    // Getter dan Setter untuk email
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
}


//    // Getter dan Setter
//    public String getEmail() {
//        return email;
//    }

//
//    public void setEmail(String email) {
//        this.email = email;
//    }
//
//    public String getPassword() {
//        return password;
//    }
//
//    public void setPassword(String password) {
//        this.password = password;
//    }

