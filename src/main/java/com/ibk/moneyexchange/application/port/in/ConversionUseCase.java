package com.ibk.moneyexchange.application.port.in;

import com.ibk.moneyexchange.domain.model.Conversion;
import com.ibk.moneyexchange.infrastructure.controller.dto.ConversionRequest;
import com.ibk.moneyexchange.infrastructure.controller.dto.ConversionResponse;

import java.math.BigDecimal;

public interface ConversionUseCase {
    ConversionResponse convert(ConversionRequest request);
}