//package com.example.daraja.Service;
//
//import com.example.daraja.Config.MpesaProperties;
//import com.example.daraja.Dto.AccessTokenResponse;
//import lombok.RequiredArgsConstructor;
//import lombok.extern.slf4j.Slf4j;
//import org.springframework.http.HttpEntity;
//import org.springframework.http.HttpHeaders;
//import org.springframework.http.HttpMethod;
//import org.springframework.http.ResponseEntity;
//import org.springframework.stereotype.Service;
//import org.springframework.web.client.RestTemplate;
//
//import java.util.Base64;
//@Slf4j
//@Service
//@RequiredArgsConstructor
//public class DarajaAuthService {
//    private final MpesaProperties props;
//    private final RestTemplate restTemplate;
//
//    public String getAccessToken() {
//
//        String credentials =
//                props.getConsumerKey() + ":" + props.getConsumerSecret();
//
//        String encoded =
//                Base64.getEncoder().encodeToString(credentials.getBytes());
//
//        HttpHeaders headers = new HttpHeaders();
//        headers.set("Authorization", "Basic " + encoded);
//
//        HttpEntity<Void> request = new HttpEntity<>(headers);
//
//        ResponseEntity<AccessTokenResponse> response =
//                restTemplate.exchange(
//                        props.getOauthUrl(),
//                        HttpMethod.GET,
//                        request,
//                        AccessTokenResponse.class
//                );
//
//        return response.getBody().getAccessToken();
//    }
//}
