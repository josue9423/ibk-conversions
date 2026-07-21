package com.ibk.moneyexchange.infrastructure.controller.dto;

import com.ibk.moneyexchange.domain.model.Conversion;
import lombok.Builder;
import lombok.Getter;

import java.math.BigDecimal;

@Getter
@Builder
public class ConversionResponse {
    private BigDecimal amount;
    private String sourceCurrency;
    private String targetCurrency;
    private BigDecimal exchangeRate;
    private BigDecimal convertedAmount;
}
