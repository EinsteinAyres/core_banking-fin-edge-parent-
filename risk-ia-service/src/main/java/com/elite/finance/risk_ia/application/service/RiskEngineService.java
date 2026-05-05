package com.elite.finance.risk_ia.application.service;

import com.elite.finance.common.event.TransactionEvent;
import com.elite.finance.risk_ia.domain.model.AnalysisStatus;
import com.elite.finance.risk_ia.domain.model.RiskAnalysis;
import com.elite.finance.risk_ia.infrastructure.persistence.RiskAnalysisRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Slf4j
@Service
@RequiredArgsConstructor
public class RiskEngineService {

    private final RiskAnalysisRepository repository;

    public void analyze(TransactionEvent event) {
        log.info("Processando análise de risco para transação: {}", event.transactionId());

        // Lógica de Negócio de Elite: Limite de Segurança
        AnalysisStatus status = AnalysisStatus.APPROVED;
        String reason = "Transação dentro dos parâmetros normais.";

        if (event.amount().compareTo(new BigDecimal("10000")) > 0) {
            status = AnalysisStatus.REJECTED;
            reason = "VALOR ALTO: Suspeita de lavagem de dinheiro ou fraude.";
            log.warn("### ALERTA DE RISCO ### Transação {} REJEITADA!", event.transactionId());
        }

        RiskAnalysis analysis = RiskAnalysis.builder()
                .transactionId(event.transactionId())
                .status(status)
                .reason(reason)
                .build();

        repository.save(analysis);
        log.info("Análise concluída e persistida com status: {}", status);
    }
}