package com.fastcampus.cryptodashboard.controller;

import com.fastcampus.cryptodashboard.model.crypto.CryptoPriceResponse;
import com.fastcampus.cryptodashboard.model.currency.CurrencyResponse;
import com.fastcampus.cryptodashboard.model.price.PriceResponse;
import com.fastcampus.cryptodashboard.service.CurrencyMonitorService;
import com.fastcampus.cryptodashboard.service.PriceMonitorService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/crypto-prices")
@RequiredArgsConstructor
public class CryptoPriceController {

    private final PriceMonitorService priceMonitorService;
    private final CurrencyMonitorService currencyMonitorService;

    @GetMapping("/{cryptoUnit}")
    public ResponseEntity<CryptoPriceResponse> getCryptoPrice(@PathVariable String cryptoUnit) {
        PriceResponse priceResponse = priceMonitorService.getPrice(cryptoUnit);
        CurrencyResponse currencyResponse = currencyMonitorService.getCurrency("USD");
        CryptoPriceResponse cryptoPriceResponse = new CryptoPriceResponse(cryptoUnit, priceResponse.amount() * currencyResponse.rate());
        return ResponseEntity.ok(cryptoPriceResponse);
    }
}
