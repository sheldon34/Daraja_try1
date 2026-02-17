package com.example.daraja.CallbackController;

import com.example.daraja.Dto.AccessTokenResponse;
import com.example.daraja.Dto.StkPushResponse;
import com.example.daraja.Service.MpesaService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("api/payments")
@Slf4j
public class MpesaController {
    private final MpesaService mpesaService;

    public MpesaController(MpesaService mpesaService) {
        this.mpesaService = mpesaService;
    }
    @GetMapping("/access-token")
    public ResponseEntity<?> getAccessToken() {
        try {
            return ResponseEntity.ok(mpesaService.generateAccessToken());
        } catch (Exception e) {
            log.error("Access token failed", e);
            return ResponseEntity
                    .status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(e.getMessage());
        }
    }

    @PostMapping("/stk-push")
    public ResponseEntity<?> stkPush(@RequestBody Map<String, String> payload) {
        try {
            return ResponseEntity.ok(
                    mpesaService.initiateSTKPush(
                            payload.get("phoneNumber"),
                            payload.get("amount")
                    )
            );
        } catch (Exception e) {
            log.error("STK Push failed", e);   // 👈 THIS IS THE KEY
            return ResponseEntity
                    .status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(e.getMessage());
        }
    }

}