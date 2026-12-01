package com.example.practice.controller;

import com.example.practice.model.request.PaymentRequestModel;
import com.example.practice.model.response.CheckAccountResponseModel;
import com.example.practice.model.response.PaymentResponseModel;
import com.example.practice.service.IntegrationService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Slf4j
@RestController
@RequiredArgsConstructor
@Tag(name = "Имитатор", description = "Имитирует процесс обработки и подтверждения платежей,")
public class IntegrationController {

    private final IntegrationService service;

    @GetMapping(path = "/v2/checkAccount", consumes = MediaType.APPLICATION_JSON_VALUE,
            produces = MediaType.APPLICATION_JSON_VALUE)
    @Operation(summary = "Проверяет информацию о задолженностях по карте клиента")
    public ResponseEntity<CheckAccountResponseModel> checkAccount(@RequestParam String acc,
                                                                  @RequestParam Integer days) {
        log.info("This is checkAccount method");
        CheckAccountResponseModel model = service.checkAccountData(acc, days);

        return ResponseEntity.status(HttpStatus.ACCEPTED)
                .body(model);
    }

    @PostMapping(path = "/v2/payment", consumes = MediaType.APPLICATION_JSON_VALUE,
            produces = MediaType.APPLICATION_JSON_VALUE)
    @Parameter(name = "BankCode", required = true, in = ParameterIn.HEADER)
    @Operation(summary = "Подтверждение платежей")
    public ResponseEntity<PaymentResponseModel> payment(@RequestBody PaymentRequestModel model,
                                                        @RequestHeader HttpHeaders requestHeaders) {
        log.info("This is payment method");
        int bankCode = Integer.parseInt(requestHeaders.get("BankCode").getFirst());

        HttpHeaders responseHeaders = new HttpHeaders();
        String dataCalling = LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss"));
        responseHeaders.add("ProcessingTime", dataCalling);

        PaymentResponseModel responseModel = service.getPaymentConfirmation(model, bankCode);

        return ResponseEntity.status(HttpStatus.OK)
                .headers(responseHeaders)
                .body(responseModel);
    }

    @DeleteMapping(path = "/v1/transactions/cleare/{id}", produces = MediaType.TEXT_PLAIN_VALUE)
    @Operation(summary = "Удаление транзакции процессинга")
    public ResponseEntity<String> cleanMethod(@PathVariable("id") Integer id) {
        log.info("This is cleanMethod method");
        service.timeout();

        return ResponseEntity.status(HttpStatus.CONTINUE)
                .body("deleted success");
    }
}
