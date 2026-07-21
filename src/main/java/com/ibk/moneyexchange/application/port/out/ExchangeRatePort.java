package com.ibk.moneyexchange.application.port.out;

import java.math.BigDecimal;

public interface ExchangeRatePort {
    BigDecimal getExchangeRate(String sourceCurrency, String targetCurrency);
}