package com.ibk.moneyexchange.infrastructure.client;

import com.ibk.moneyexchange.domain.exception.InvalidConversionException;
import com.ibk.moneyexchange.application.port.out.ExchangeRatePort;
import com.ibk.moneyexchange.infrastructure.client.dto.ExchangeRateApiResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class ExchangeRateAdapter implements ExchangeRatePort {

    private final ExchangeRateFeignClient feignClient;
    private final String apiKey;

    public ExchangeRateAdapter(
            ExchangeRateFeignClient feignClient,
            @Value("${fastforex.api.key}") String apiKey) {
        this.feignClient = feignClient;
        this.apiKey = apiKey;
    }

    @Override
    public BigDecimal getExchangeRate(String sourceCurrency, String targetCurrency) {
        try {
            ExchangeRateApiResponse response = feignClient.getExchangeRate(
                    sourceCurrency,
                    targetCurrency,
                    apiKey
            );
            return response.getRateFor(targetCurrency);
        } catch (Exception ex) {
            throw new InvalidConversionException("Error al consultar la tasa de cambio externa: " + ex.getMessage());
        }
    }
}