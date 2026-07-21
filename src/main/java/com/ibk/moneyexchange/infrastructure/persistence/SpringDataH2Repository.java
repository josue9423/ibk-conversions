package com.ibk.moneyexchange.infrastructure.persistence;

import org.springframework.data.jpa.repository.JpaRepository;

public interface SpringDataH2Repository extends JpaRepository<ConversionEntity, Long> {
}