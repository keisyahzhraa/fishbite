package com.example.coba;

import java.time.LocalDateTime;

public class ArtikelModel {
    private int id_artikel;
    private int id_admin;
    private String judul;
    private String konten;
    private String tgl_upload;
    private String created_at;
    private String updated_at;

    // Getter dan Setter untuk semua field
    public int getId_artikel() {
        return id_artikel;
    }

    public void setId_artikel(int id_artikel) {
        this.id_artikel = id_artikel;
    }

    public int getId_admin() {
        return id_admin;
    }

    public void setId_admin(int id_admin) {
        this.id_admin = id_admin;
    }

    public String getJudul() {
        return judul;
    }

    public void setJudul(String judul) {
        this.judul = judul;
    }

    public String getKonten() {
        return konten;
    }

    public void setKonten(String konten) {
        this.konten = konten;
    }

    public String getTgl_upload() {
        return tgl_upload;
    }

    public void setTgl_upload(String tgl_upload) {
        this.tgl_upload = tgl_upload;
    }

    public String getCreated_at() {
        return created_at;
    }

    public void setCreated_at(String created_at) {
        this.created_at = created_at;
    }

    public String getUpdated_at() {
        return updated_at;
    }

    public void setUpdated_at(String updated_at) {
        this.updated_at = updated_at;
    }

    @Override
    public String toString() {
        return "ArtikelModel{" +
                "id_artikel=" + id_artikel +
                ", judul='" + judul + '\'' +
                ", konten='" + konten + '\'' +
                ", tgl_upload='" + tgl_upload + '\'' +
                '}';
    }
}
