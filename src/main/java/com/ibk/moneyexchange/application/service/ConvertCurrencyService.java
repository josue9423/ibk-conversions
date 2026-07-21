package com.ibk.moneyexchange.application.service;

import com.ibk.moneyexchange.application.mappers.ConversionMapper;
import com.ibk.moneyexchange.domain.model.Conversion;
import com.ibk.moneyexchange.application.port.in.ConversionUseCase;
import com.ibk.moneyexchange.application.port.out.ConversionRepositoryPort;
import com.ibk.moneyexchange.application.port.out.ExchangeRatePort;
import com.ibk.moneyexchange.infrastructure.controller.dto.ConversionRequest;
import com.ibk.moneyexchange.infrastructure.controller.dto.ConversionResponse;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

@Service
public class ConvertCurrencyService implements ConversionUseCase {

    private final ExchangeRatePort exchangeRatePort;
    private final ConversionRepositoryPort repositoryPort;

    public ConvertCurrencyService(ExchangeRatePort exchangeRatePort, ConversionRepositoryPort repositoryPort) {
        this.exchangeRatePort = exchangeRatePort;
        this.repositoryPort = repositoryPort;
    }

    @Override
    @Transactional
    public ConversionResponse convert(ConversionRequest request) {
        //Obtiene tipo de cambio de API
        BigDecimal rate = exchangeRatePort.getExchangeRate(request.getSourceCurrency(), request.getTargetCurrency());
        //Logica de negocio de conversion
        Conversion conversion = new Conversion(request.getAmount(), request.getSourceCurrency(), request.getTargetCurrency(), rate);
        //Guarda BD
        Conversion conversionSaved = repositoryPort.save(conversion);
        //Mapea y retorna
        return ConversionMapper.toResponse(conversionSaved);
    }
}