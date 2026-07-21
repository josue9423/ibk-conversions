package com.ibk.moneyexchange.application.port.out;

import com.ibk.moneyexchange.domain.model.Conversion;

public interface ConversionRepositoryPort {
    Conversion save(Conversion conversion);
}
