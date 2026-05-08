package com.example.coba;

import android.content.Intent;
import android.os.Bundle;
import android.util.Patterns;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class Signup extends AppCompatActivity {

    private EditText edtNamaCustomer, edtEmail, edtPassword, edtphone, edtaddress;
    private Button signupButton;
    private APIService apiService;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sign_up);

        edtNamaCustomer = findViewById(R.id.username);
        edtEmail = findViewById(R.id.email);
        edtPassword = findViewById(R.id.password);
        edtphone = findViewById(R.id.notelp);
        edtaddress = findViewById(R.id.alamat);
        signupButton = findViewById(R.id.signupButton);

        apiService = APIClient.getClient(Signup.this).create(APIService.class);

        signupButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Ambil input dari EditText
                String namaCustomer = edtNamaCustomer.getText().toString().trim();
                String email = edtEmail.getText().toString().trim();
                String password = edtPassword.getText().toString().trim();
                String phone = edtphone.getText().toString().trim();
                String address = edtaddress.getText().toString().trim();

                // Validasi data
                if (!validateInputs(namaCustomer, email, password, phone, address)) {
                    return;
                }

                // Membuat objek RegisterRequest
                RegisterRequest registerRequest = new RegisterRequest(namaCustomer, email, password, phone, address);
                registerUser(registerRequest);
            }
        });
    }

    private void registerUser(RegisterRequest registerRequest) {
        Call<RegisterResponse> call = apiService.register(registerRequest);
        call.enqueue(new Callback<RegisterResponse>() {
            @Override
            public void onResponse(Call<RegisterResponse> call, Response<RegisterResponse> response) {
                if (response.isSuccessful() && response.body() != null) {
                    String token = response.body().getToken();
                    Toast.makeText(Signup.this, "Register Berhasil", Toast.LENGTH_SHORT).show();
                    saveToken(token);
                    Intent intent = new Intent(Signup.this, Login.class);
                    startActivity(intent);
                } else {
                    Toast.makeText(Signup.this, "Registrasi Gagal", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<RegisterResponse> call, Throwable t) {
                Toast.makeText(Signup.this, "Error" + t.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }

    private boolean validateInputs(String namaCustomer, String email, String password, String phone, String address) {
        if (namaCustomer.isEmpty() || email.isEmpty() || password.isEmpty() || phone.isEmpty() || address.isEmpty()) {
            Toast.makeText(Signup.this, "Please fill in all fields", Toast.LENGTH_SHORT).show();
            return false;
        }

        if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            Toast.makeText(Signup.this, "Invalid email format", Toast.LENGTH_SHORT).show();
            return false;
        }

        if (password.length() < 8) {
            Toast.makeText(Signup.this, "Password must be at least 6 characters", Toast.LENGTH_SHORT).show();
            return false;
        }

        if (!phone.matches("\\d+")) {
            Toast.makeText(Signup.this, "Phone number must be numeric", Toast.LENGTH_SHORT).show();
            return false;
        }

        return true;

    }

    private void saveToken(String token) {
        getSharedPreferences("AppPrefs", MODE_PRIVATE)
                .edit()
                .putString("AuthToken", token)
                .apply();
    }
}

//                // Mengirim permintaan registrasi menggunakan Retrofit
//                APIService apiService = ApiClient.getClient().create(APIService.class);
//                Call<RegisterResponse> call = apiService.register(registerRequest);
//
//                call.enqueue(new Callback<RegisterResponse>() {
//                    @Override
//                    public void onResponse(Call<RegisterResponse> call, Response<RegisterResponse> response) {
//                        if (response.isSuccessful() && response.body() != null) {
//                            String token =response.body().getToken();
//                            Toast.makeText(Signup.this, "Register Berhasil", Toast.LENGTH_SHORT).show();
//
//                            saveToken(token);
//                        } else {
//                            Toast.makeText(Signup.this, "Gagal Registrasi", Toast.LENGTH_SHORT).show();
//                        }
//                    }
//
//                    @Override
//                    public void onFailure(Call<RegisterResponse> call, Throwable t) {
//                        Toast.makeText(Signup.this, "Error: " + t.getMessage(), Toast.LENGTH_SHORT).show();
//                    }
//                });
//            }
//
//            private boolean validateInputs(String username, String email, String password, String phone, String address) {
//                if (username.isEmpty() || email.isEmpty() || password.isEmpty() || phone.isEmpty() || address.isEmpty()) {
//                    Toast.makeText(Signup.this, "Harap lengkapi semua kolom", Toast.LENGTH_SHORT).show();
//                    return false;
//                }
//
//                if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
//                    Toast.makeText(Signup.this, "Email tidak valid", Toast.LENGTH_SHORT).show();
//                    return false;
//                }
//
//                if (password.length() < 6) {
//                    Toast.makeText(Signup.this, "Password harus minimal 6 karakter", Toast.LENGTH_SHORT).show();
//                    return false;
//                }
//
//                if (!phone.matches("\\d+")) {
//                    Toast.makeText(Signup.this, "Nomor telepon harus berupa angka", Toast.LENGTH_SHORT).show();
//                    return false;
//                }
//
//                return true;
//
//            }
//            private void saveToken(String token) {
//                getSharedPreferences("AppPrefs", MODE_PRIVATE)
//                        .edit()
//                        .putString("AuthToken", token)
//                        .apply();
//            }
//        });
//    }
//}
//
//
//
//
//


//
//import android.content.Intent;
//import android.content.SharedPreferences;
//import android.os.Bundle;
//import android.view.View;
//import android.widget.Button;
//import android.widget.EditText;
//import android.widget.Toast;
//import androidx.appcompat.app.AppCompatActivity;
//
//public class Signup extends AppCompatActivity {
//    private EditText etUsername, etEmail, etPassword;
//    private Button btnSignup;
//
//    @Override
//    protected void onCreate(Bundle savedInstanceState) {
//        super.onCreate(savedInstanceState);
//        setContentView(R.layout.activity_sign_up);
//
//        // Menghubungkan ID dari layout ke variabel Java
//        etUsername = findViewById(R.id.username);
//        etEmail = findViewById(R.id.email);
//        etPassword = findViewById(R.id.password);
//        btnSignup = findViewById(R.id.signupButton);
//
//        btnSignup.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//                String username = etUsername.getText().toString().trim();
//                String email = etEmail.getText().toString().trim();
//                String password = etPassword.getText().toString().trim();
//
//                // Validasi input (opsional)
//                if (username.isEmpty() || email.isEmpty() || password.isEmpty()) {
//                    Toast.makeText(Signup.this, "Semua kolom harus diisi", Toast.LENGTH_SHORT).show();
//                } else {
//                    // Menyimpan nama pengguna di SharedPreferences
//                    SharedPreferences sharedPreferences = getSharedPreferences("UserProfile", MODE_PRIVATE);
//                    SharedPreferences.Editor editor = sharedPreferences.edit();
//                    editor.putString("username", username);
//                    editor.apply();
//
//                    // Menampilkan pesan sukses signup
//                    Toast.makeText(Signup.this, "Signup berhasil", Toast.LENGTH_SHORT).show();
//
//                    // Berpindah ke layar Login
//                    Intent intent = new Intent(Signup.this, Login.class);
//                    startActivity(intent);
//
//                    // Mengakhiri activity Signup jika tidak ingin kembali ke sini
//                    finish();
//                }
//            }
//        });
//    }
//}
