package com.example.coba;
public class RegisterResponse {
    private String token;
    private String message; // Pesan dari server, misalnya sukses atau error
    private boolean success; // Status apakah registrasi berhasil

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message =message;
    }

    public boolean isSuccess() {
        return success;
    }

    public void setSuccess(boolean success) {
        this.success = success;
    }

    //    private String message;
//    private User data;

//    public class User {
//        private int user_id;
//        private String username;
//        private String email;
//        private String no_telp;
//        private String alamat;
//        private String created_at;
//
//        // Getter dan Setter
//        public int getUser_id() {
//            return user_id;
//        }
//
//        public void setUser_id(int user_id) {
//            this.user_id = user_id;
//        }
//
//        public String getUsername() {
//            return username;
//        }
//
//        public void setUsername(String username) {
//            this.username = username;
//        }
//
//        public String getEmail() {
//            return email;
//        }
//
//        public void setEmail(String email) {
//            this.email = email;
//        }
//
//        public String getNo_telp() {
//            return no_telp;
//        }
//
//        public void setNo_telp(String no_telp) {
//            this.no_telp = no_telp;
//        }
//
//        public String getAlamat() {
//            return alamat;
//        }
//
//        public void setAlamat(String alamat) {
//            this.alamat = alamat;
//        }
//
//        public String getCreated_at() {
//            return created_at;
//        }
//
//        public void setCreated_at(String created_at) {
//            this.created_at = created_at;
//        }
//    }
//
//    // Getter dan Setter untuk RegisterResponse
//    public String getStatus() {
//        return status;
//    }
//
//    public void setStatus(String status) {
//        this.status = status;
//    }
//
//    public String getMessage() {
//        return message;
//    }
//
//    public void setMessage(String message) {
//        this.message = message;
//    }
//
//    public User getData() {
//        return data;
//    }
//
//    public void setData(User data) {
//        this.data = data;
//    }
}
