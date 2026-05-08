package com.example.coba;

import com.google.gson.annotations.SerializedName;
import java.util.List;

public class PesananResponse {
    @SerializedName("success")
    private boolean success;

    @SerializedName("message")
    private String message;

    @SerializedName("redirect_url")
    private String redirectUrl;

    @SerializedName("data")
    private List<Pesanan> data;

    // Getter dan Setter

    public boolean isSuccess() { return success; }
    public void setSuccess(boolean success) { this.success = success; }

    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }

    public String getRedirectUrl() { return redirectUrl; }
    public void setRedirectUrl(String redirectUrl) { this.redirectUrl = redirectUrl; }

    public List<Pesanan> getData() { return data; }
    public void setData(List<Pesanan> data) { this.data = data; }
}
