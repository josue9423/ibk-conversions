package com.ibk.moneyexchange.application.mappers;

import com.ibk.moneyexchange.domain.model.Conversion;
import com.ibk.moneyexchange.infrastructure.controller.dto.ConversionResponse;

public final class ConversionMapper {

    private ConversionMapper() {}

    public static ConversionResponse toResponse(Conversion conversion) {
        return ConversionResponse.builder()
                .amount(conversion.getAmount())
                .convertedAmount(conversion.getConvertedAmount())
                .sourceCurrency(conversion.getSourceCurrency())
                .targetCurrency(conversion.getTargetCurrency())
                .exchangeRate(conversion.getExchangeRate())
                .build();
    }
}
