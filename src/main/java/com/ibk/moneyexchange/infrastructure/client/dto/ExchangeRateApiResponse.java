package com.ibk.moneyexchange.infrastructure.client.dto;

import lombok.Getter;

import java.math.BigDecimal;
import java.util.Map;

@Getter
public class ExchangeRateApiResponse {

    private String base;
    private Map<String, BigDecimal> result;

    public ExchangeRateApiResponse() {
    }

    public ExchangeRateApiResponse(String base, Map<String, BigDecimal> result) {
        this.base = base;
        this.result = result;
    }

    public void setBase(String base) {
        this.base = base;
    }

    public void setResult(Map<String, BigDecimal> result) {
        this.result = result;
    }

    public BigDecimal getRateFor(String targetCurrency) {
        if (result == null || !result.containsKey(targetCurrency)) {
            throw new IllegalArgumentException("No se encontró tipo de cambio para: " + targetCurrency);
        }
        return result.get(targetCurrency);
    }
}