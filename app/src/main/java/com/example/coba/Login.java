package com.example.coba;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.annotation.SuppressLint;
import android.content.Intent;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class Login extends AppCompatActivity {
    private EditText edtEmail, edtPassword;
    private Button loginButton, signupButton;
    private APIService apiService;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        // Initialize views
        edtEmail = findViewById(R.id.email);
        edtPassword = findViewById(R.id.password);
        loginButton = findViewById(R.id.loginButton);
        signupButton = findViewById(R.id.signupButton);

        apiService = APIClient.getClient(Login.this).create(APIService.class);

        // Handle Login Button Click
        loginButton.setOnClickListener(v -> {
            String email = edtEmail.getText().toString().trim();
            String password = edtPassword.getText().toString().trim();

            if (!validateInputs(email, password)) {
                return;
            }

            LoginRequest loginRequest = new LoginRequest(email, password);
            loginUser(loginRequest);
        });

        // Handle Sign Up Button Click
        signupButton.setOnClickListener(v -> {
            // Navigate to Sign Up Activity
            Intent intent = new Intent(Login.this, Signup.class);
            startActivity(intent);
        });
    }

    private void loginUser(LoginRequest loginRequest) {
        Toast.makeText(Login.this, "Memverifikasi login", Toast.LENGTH_SHORT).show();

        Call<LoginResponse> call = apiService.login(loginRequest);
        call.enqueue(new Callback<LoginResponse>() {
            @Override
            public void onResponse(Call<LoginResponse> call, Response<LoginResponse> response) {
                if (response.isSuccessful() && response.body() != null) {
                    String token = response.body().getToken();
                    Customer customer = response.body().getCustomer();

                    if (customer != null) {
                        String namaCustomer = customer.getNamaCustomer();
                        String email = customer.getEmail();

                        Toast.makeText(Login.this, "Login berhasil, Selamat datang " + namaCustomer, Toast.LENGTH_SHORT).show();
                        saveToken(token);
                        saveNamaCustomer(namaCustomer);

                        loginSuccess(customer);

//                        Intent intent = new Intent(Login.this, Home.class);
//                        intent.putExtra("nama_customer", namaCustomer);
//                        startActivity(intent);
//                        finish();
                    } else {
                        Toast.makeText(Login.this, "Login berhasil tetapi data customer kosong", Toast.LENGTH_SHORT).show();
                    }
                } else {
                    Toast.makeText(Login.this, "Login Gagal: " + response.message(), Toast.LENGTH_SHORT).show();
                }
            }

//                    Customer customer = response.body().getNama_customer();
//                    if (customer !=null){
//                    // Mengambil data dari respons
//                        String token = response.body().getToken();
//                        String nama_customer = response.body().getNama_customer().getNamaCustomer();
//
//                        Toast.makeText(Login.this, "Login Berhasil", Toast.LENGTH_SHORT).show();
//
//                        // Menyimpan token dan nama customer
//                        saveToken(token);
//                        saveNamaCustomer(nama_customer);
//
//                        // Mengirim data ke Home
//                        Intent intent = new Intent(Login.this, Home.class);
//                        intent.putExtra("nama_customer", nama_customer); // Mengirim nama_customer ke HomeActivity
//                        startActivity(intent);
//                        finish();
//                    } else {
//                        Toast.makeText(Login.this, "Login Berhasil tetapi data customer kosong", Toast.LENGTH_SHORT).show();
//                    }
//                } else {
//                    Log.e("LoginResponse", "Error: " + response.errorBody());
//                    Toast.makeText(Login.this, "Login Gagal", Toast.LENGTH_SHORT).show();
//                }
//            }

            @Override
            public void onFailure(Call<LoginResponse> call, Throwable t) {
                Toast.makeText(Login.this, "Terjadi kesalahan: " + t.getMessage(), Toast.LENGTH_SHORT).show();
                Log.e("Login", "onFailure: " + t.getMessage(), t);
            }
        });
    }

    private void loginSuccess(Customer customer) {
        Intent intent = new Intent(Login.this, Home.class);

        intent.putExtra("USER_EMAIL", customer.getEmail());
        intent.putExtra("USER_NAME", customer.getNamaCustomer());

        startActivity(intent);
        finish();
    }

    private boolean validateInputs(String email, String password) {
        if (email.isEmpty() || password.isEmpty()) {
            Toast.makeText(Login.this, "Harap isi semua kolom", Toast.LENGTH_SHORT).show();
            return false;
        }
        if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            Toast.makeText(Login.this, "Format email tidak valid", Toast.LENGTH_SHORT).show();
            return false;
        }

        if (password.length() < 8) {
            Toast.makeText(Login.this, "Password harus memiliki minimal 8 karakter", Toast.LENGTH_SHORT).show();
            return false;
        }
        return true;
    }

    private void saveToken(String token) {
        if (token != null && !token.isEmpty()) {
            // Mengecek apakah token valid sebelum menyimpannya
            SharedPreferences sharedPreferences = getSharedPreferences("app_prefs", MODE_PRIVATE);
            SharedPreferences.Editor editor = sharedPreferences.edit();
            editor.putString("token", token);
            editor.apply();
        }
    }

    private void saveNamaCustomer(String namaCustomer) {
        if (namaCustomer != null && !namaCustomer.isEmpty()) {
            // Menyimpan nama customer ke SharedPreferences
            SharedPreferences sharedPreferences = getSharedPreferences("app_prefs", MODE_PRIVATE);
            SharedPreferences.Editor editor = sharedPreferences.edit();
            editor.putString("nama_customer", namaCustomer);
            editor.apply();
        }
    }
//        Toast.makeText(Login.this, "Memverifikasi login", Toast.LENGTH_SHORT).show();
//
//            Call<LoginResponse> call = apiService.login(loginRequest);
//            call.enqueue(new Callback<LoginResponse>() {
//                @Override
//                public void onResponse(Call<LoginResponse> call, Response<LoginResponse> response) {
//                    if (response.isSuccessful() && response.body() != null) {
//                        String token = response.body().getToken();
//                        Toast.makeText(Login.this, "Login Berhasil", Toast.LENGTH_SHORT).show();
//                        saveToken(token);
//                        Intent intent = new Intent(Login.this, Home.class);
//                        startActivity(intent);
//                        finish();
//                    } else {
//                        Toast.makeText(Login.this, "Login Gagal", Toast.LENGTH_SHORT).show();
//                    }
//                }
//
//
//                @Override
//                public void onFailure(Call<LoginResponse> call, Throwable t) {
//                    Toast.makeText(Login.this, "Terjadi kesalahan: " + t.getMessage(), Toast.LENGTH_SHORT).show();
//                    Log.e("Login", "onFailure: " + t.getMessage(), t);
//                }
//            }); // Menutup call.enqueue dengan benar
//        }
//
//        private boolean validateInputs(String email, String password) {
//            if (email.isEmpty() || password.isEmpty()) {
//            Toast.makeText(Login.this, "Harap isi semua kolom", Toast.LENGTH_SHORT).show();
//            return false;
//        }
//        if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
//            Toast.makeText(Login.this, "Format email tidak valid", Toast.LENGTH_SHORT).show();
//            return false;
//        }
//
//        if (password.length() < 8) {
//            Toast.makeText(Login.this, "Password harus memiliki minimal 8 karakter", Toast.LENGTH_SHORT).show();
//            return false;
//        }
//        return true;
//    }
//
//    private void saveToken(String token) {
//        if (token != null && !token.isEmpty()) {
//            // Mengecek apakah token valid sebelum menyimpannya
//            SharedPreferences sharedPreferences = getSharedPreferences("app_prefs", MODE_PRIVATE);
//            SharedPreferences.Editor editor = sharedPreferences.edit();
//            editor.putString("token", token);
//            editor.apply();
//        }
}
