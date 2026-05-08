package com.example.coba;

public class LoginResponse {
    private String token;
    //    private String message;
//    private boolean success;
    private Customer customer;

//    // Constructor default
//    public LoginResponse() {
//    }

//    // Constructor dengan parameter
//    public LoginResponse(String token, String message, User user) {
//        this.token = token;
//        this.message = message;
//    }

    // Getter dan Setter
    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

//    public String getMessage() {
//        return message;
//    }

//    public void setMessage(String message) {
//        this.message = message;
//    }
//
//    public boolean isSuccess() {
//        return success;
//    }
//
//    public void setSuccess(boolean success) {
//        this.success = success;
//    }

//    public String getEmail() {
//        return email;
//    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer= customer;
    }
}





//    public String getToken() {
//        return token;
//    }
//
//    public String getError() {
//        return token;
//    }
//
//    public void setToken(String token) {
//        this.token = token;
//    }



