//package com.example.daraja.Service;
//
//import com.example.daraja.Config.MpesaProperties;
//import com.example.daraja.Utils.DarajaUtils;
//import com.example.daraja.Dto.StkPushRequest;
//import lombok.RequiredArgsConstructor;
//import org.springframework.http.HttpEntity;
//import org.springframework.http.HttpHeaders;
//import org.springframework.http.MediaType;
//import org.springframework.stereotype.Service;
//import org.springframework.web.client.RestTemplate;
//
//@Service
//@RequiredArgsConstructor
//public class StkPushService {
//    private final MpesaProperties props;
//    private final DarajaAuthService authService;
//    private final RestTemplate restTemplate;
//    public Object initiateStkPush(String phone, int amount){
//        String timestamp = DarajaUtils.timestamp();
//        StkPushRequest request = new StkPushRequest();
//        request.setBusinessShortCode(props.getShortcode());
//        request.setPassword(
//          DarajaUtils.password(props.getShortcode(),props.getPassKey(),timestamp)
//        );
//        request.setTimestamp(timestamp);
//        request.setAmount(amount);
//        request.setPartyA(phone);
//        request.setPartyB(props.getShortcode());
//        request.setPhoneNumber(phone);
//        request.setCallbackURL(props.getCallbackUrl());
//        request.setAccountReference("ORDER001");
//        request.setTransactionDesc("Payment");
//
//        HttpHeaders headers = new HttpHeaders();
//        headers.setContentType(MediaType.APPLICATION_JSON);
//        headers.setBearerAuth(authService.getAccessToken());
//
//        HttpEntity<StkPushRequest> requestEntity = new HttpEntity<>(request, headers);
//        return restTemplate.postForObject(props.getStkPushUrl(), requestEntity, Object.class);
//    }
//}
