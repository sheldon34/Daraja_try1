package com.example.daraja.Service;

import com.example.daraja.Dto.AccessTokenResponse;
import com.example.daraja.Dto.StkPushRequest;
import com.example.daraja.Dto.StkPushResponse;
import com.example.daraja.Utils.DarajaUtils;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import lombok.experimental.Helper;
import okhttp3.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.io.IOException;
@Service
@NoArgsConstructor(force = true)
@AllArgsConstructor
@Data
public class MpesaService {


    private final OkHttpClient okHttpClient;
    private final ObjectMapper objectMapper;

    @Value("${mpesa.daraja.consumer-key}")
    private String consumerKey;
    @Value("${mpesa.daraja.consumer-secret}")
    private String consumerSecret;
    @Value("${mpesa.daraja.business-shortcode}")
    private String businessShortCode;
    @Value("${mpesa.daraja.consumer-secret}")
    private String passkey;
    @Value("${mpesa.daraja.stk-push-callback-url}")
    private String stkPushCallbackUrl;
    @Value("${mpesa.daraja.stk-push-url}")
    private String stkPushUrl;



    public AccessTokenResponse generateAccessToken() throws IOException {
        String credentials = Credentials.basic(consumerKey, consumerSecret);
        Request request = new Request.Builder()
                .url("https://sandbox.safaricom.co.ke/oauth/v1/generate?grant_type=client_credentials")
                .get()
                .addHeader("Authorization", credentials)
                .build();
        try (Response response = okHttpClient.newCall(request).execute()) {
            if (!response.isSuccessful()) {
                throw new IOException("Failed to generate access token");
            }
            return objectMapper.readValue(response.body().string(), AccessTokenResponse.class);
        }
    }



    public StkPushResponse initiateSTKPush(String phoneNumber, String amount) throws IOException {
        phoneNumber = phoneNumber.startsWith("0") ? phoneNumber.replaceFirst("0", "254") : phoneNumber;
        AccessTokenResponse accessTokenResponse = generateAccessToken();
        String timestamp = DarajaUtils.timestamp();
        String password = DarajaUtils.toBase64(businessShortCode + passkey + timestamp);

        StkPushRequest stkPushRequest = new StkPushRequest(
                businessShortCode,
                password,
                timestamp,
                "CustomerPayBillOnline",
                amount,
                phoneNumber,
                businessShortCode,
                phoneNumber,
                stkPushCallbackUrl,
                "Test",
                "Test"
        );

        String jsonRequest = objectMapper.writeValueAsString(stkPushRequest);
        RequestBody requestBody = RequestBody.create(jsonRequest, MediaType.parse("application/json"));
        Request request = new Request.Builder()
                .url(stkPushUrl)
                .post(requestBody)
                .addHeader("Authorization", "Bearer " + accessTokenResponse.getAccessToken())
                .addHeader("Content-Type", "application/json")
                .build();

        try (Response response = okHttpClient.newCall(request).execute()) {
            if (!response.isSuccessful()) {
                throw new IOException("Failed to initiate STK push");
            }
            return objectMapper.readValue(response.body().string(), StkPushResponse.class);
        }
    }
}
