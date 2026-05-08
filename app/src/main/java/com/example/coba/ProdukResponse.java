package com.example.coba;

import com.google.gson.annotations.SerializedName;
import java.util.List;

public class ProdukResponse {
    // Use boolean for success as it's a true/false value
    @SerializedName("success")
    private boolean success;

    @SerializedName("data")
    private List<Produk> data;

    @SerializedName("message")
    private String message;

    // Getter and Setter for 'success'
    public boolean isSuccess() {
        return success;
    }

    public void setSuccess(boolean success) {
        this.success = success;
    }

    // Getter and Setter for 'data'
    public List<Produk> getData() {
        return data;
    }

    public void setData(List<Produk> data) {
        this.data = data;
    }

    // Getter and Setter for 'message'
    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    // Override toString for debugging
    @Override
    public String toString() {
        return "ProdukResponse{" +
                "success=" + success +
                ", data=" + data +
                ", message='" + message + '\'' +
                '}';
    }
}
