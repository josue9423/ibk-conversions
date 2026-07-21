package com.ibk.moneyexchange.infrastructure.controller;


import com.ibk.moneyexchange.application.port.in.ConversionUseCase;
import com.ibk.moneyexchange.infrastructure.controller.dto.ConversionRequest;
import com.ibk.moneyexchange.infrastructure.controller.dto.ConversionResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/conversions")
@RequiredArgsConstructor
public class ConversionController {

    private final ConversionUseCase conversionUseCase;

    @PostMapping
    public ResponseEntity<ConversionResponse> convert(@Valid @RequestBody ConversionRequest request) {
        ConversionResponse conversion = conversionUseCase.convert(request);
        return ResponseEntity.ok(conversion);
    }
}