package com.elite.finance.risk_ia.infrastructure.persistence;

import com.elite.finance.risk_ia.domain.model.RiskAnalysis;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface RiskAnalysisRepository extends JpaRepository<RiskAnalysis, UUID> {

    // Permite buscar o histórico de uma transação específica no futuro
    java.util.Optional<RiskAnalysis> findByTransactionId(UUID transactionId);
}