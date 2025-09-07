package com.fastcampus.cryptodashboard.service;


import com.fastcampus.cryptodashboard.model.currency.CurrencyResponse;
import com.fastcampus.cryptodashboard.model.price.PriceResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

@Service
public class CurrencyMonitorService {

    private static final RestClient restClient = RestClient.create();

    private final String apiUri;

    public CurrencyMonitorService(@Value("${currency-monitor.api-uri}") String apiUri) {
        this.apiUri = apiUri;
    }

    public CurrencyResponse getCurrency(String currency) {
       return restClient
                .get()
                .uri(apiUri,currency)
                .retrieve()
                .body(CurrencyResponse.class);
    }
}
