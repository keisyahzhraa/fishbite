package com.example.coba;

import android.content.Context;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import okhttp3.OkHttpClient;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

import java.util.concurrent.TimeUnit;

public class APIClient {
    private static Retrofit retrofit;
    private static final String BASE_URL = "https://fishbites.miauwlan.com/api/";

    public static Retrofit getClient(Context context ) {
        if (retrofit == null) {
            // Membuat OkHttpClient untuk mengatur timeout
            OkHttpClient okHttpClient = new OkHttpClient.Builder()
                    .connectTimeout(30, TimeUnit.SECONDS)  // Timeout koneksi
                    .writeTimeout(30, TimeUnit.SECONDS)    // Timeout saat menulis data
                    .readTimeout(30, TimeUnit.SECONDS)     // Timeout saat membaca data
                    .addInterceptor(new AuthInterceptor(context))
                    .build();

            retrofit = new Retrofit.Builder()
                    .baseUrl(BASE_URL)
                    .addConverterFactory(GsonConverterFactory.create())
                    .client(okHttpClient)  // Menggunakan OkHttpClient yang sudah dikonfigurasi
                    .build();
        }
        return retrofit;
    }
}
