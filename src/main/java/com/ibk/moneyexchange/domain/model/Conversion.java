package com.ibk.moneyexchange.domain.model;

import com.ibk.moneyexchange.domain.exception.InvalidConversionException;
import lombok.Getter;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;

@Getter
public class Conversion {

    private Long id;
    private final BigDecimal amount;
    private final String sourceCurrency;
    private final String targetCurrency;
    private final BigDecimal exchangeRate;
    private final BigDecimal convertedAmount;
    private final LocalDateTime operationDate;

    public Conversion(
            BigDecimal amount,
            String sourceCurrency,
            String targetCurrency,
            BigDecimal exchangeRate
    ) {

        validate(amount, sourceCurrency, targetCurrency, exchangeRate);

        this.amount = amount;
        this.sourceCurrency = sourceCurrency;
        this.targetCurrency = targetCurrency;
        this.exchangeRate = exchangeRate;
        this.convertedAmount = amount.multiply(exchangeRate).setScale(2, RoundingMode.HALF_UP);
        this.operationDate = LocalDateTime.now();
    }

    private void validate(BigDecimal amount, String sourceCurrency, String targetCurrency, BigDecimal exchangeRate) {
        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new InvalidConversionException("El monto a convertir debe ser mayor que cero.");
        }
        if (sourceCurrency == null || sourceCurrency.isBlank() || targetCurrency == null || targetCurrency.isBlank()) {
            throw new InvalidConversionException("Las monedas de origen y destino son obligatorias.");
        }
        if (exchangeRate == null || exchangeRate.compareTo(BigDecimal.ZERO) <= 0) {
            throw new InvalidConversionException("La tasa de cambio debe ser un valor positivo.");
        }
    }

}