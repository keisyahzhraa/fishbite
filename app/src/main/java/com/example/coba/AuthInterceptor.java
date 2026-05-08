package com.example.coba;

import static android.content.Context.MODE_PRIVATE;

import android.content.Context;
import android.content.SharedPreferences;

import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import java.io.IOException;

public class AuthInterceptor implements Interceptor {

    private Context context;

    // Constructor menerima Context
    public AuthInterceptor(Context context) {
        this.context = context;
    }

    @Override
    public Response intercept(Chain chain) throws IOException {
        // Ambil token dari SharedPreferences
        SharedPreferences preferences = context.getSharedPreferences("AppPrefs", Context.MODE_PRIVATE);
        String token = preferences.getString("token", null);

        if (token != null) {
            // Menambahkan header Authorization dengan token Bearer
            Request newRequest = chain.request().newBuilder()
                    .addHeader("Authorization", "Bearer " + token)  // Menambahkan token ke header
                    .build();
            return chain.proceed(newRequest);
        }
        return chain.proceed(chain.request());
    }
}
