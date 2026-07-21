package com.ibk.moneyexchange.infrastructure.client;

import com.ibk.moneyexchange.infrastructure.client.dto.ExchangeRateApiResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(name = "fastForexClient", url = "https://api.fastforex.io")
public interface ExchangeRateFeignClient {

    @GetMapping("/fetch-one")
    ExchangeRateApiResponse getExchangeRate(
            @RequestParam("from") String from,
            @RequestParam("to") String to,
            @RequestParam("api_key") String apiKey
    );
}