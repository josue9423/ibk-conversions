package com.ibk.moneyexchange.infrastructure.controller.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class ConversionRequest {

    @NotNull(message = "El monto es obligatorio")
    @Positive(message = "El monto debe ser mayor a cero")
    private BigDecimal amount;

    @NotNull(message = "La moneda de origen es obligatoria")
    @Size(min = 3, max = 3, message = "La moneda de origen debe tener 3 caracteres (ej. USD)")
    private String sourceCurrency;

    @NotNull(message = "La moneda de destino es obligatoria")
    @Size(min = 3, max = 3, message = "La moneda de destino debe tener 3 caracteres (ej. PEN)")
    private String targetCurrency;
}
