package com.ibk.moneyexchange.infrastructure.persistence;

import com.ibk.moneyexchange.domain.model.Conversion;
import com.ibk.moneyexchange.application.port.out.ConversionRepositoryPort;
import org.springframework.stereotype.Component;

@Component
public class ConversionRepositoryAdapter implements ConversionRepositoryPort {

    private final SpringDataH2Repository repository;

    public ConversionRepositoryAdapter(SpringDataH2Repository repository) {
        this.repository = repository;
    }

    @Override
    public Conversion save(Conversion conversion) {
        ConversionEntity entity = mapToEntity(conversion);
        ConversionEntity saved = repository.save(entity);
        return mapToDomain(saved);
    }

    private ConversionEntity mapToEntity(Conversion domain) {
        return new ConversionEntity(
                domain.getId(),
                domain.getAmount(),
                domain.getConvertedAmount(),
                domain.getSourceCurrency(),
                domain.getTargetCurrency(),
                domain.getExchangeRate(),
                domain.getOperationDate()
        );
    }

    private Conversion mapToDomain(ConversionEntity entity) {
        return new Conversion(
                entity.getAmount(),
                entity.getSourceCurrency(),
                entity.getTargetCurrency(),
                entity.getExchangeRate()
        );
    }
}
