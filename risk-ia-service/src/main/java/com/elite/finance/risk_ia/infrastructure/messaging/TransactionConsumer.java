package com.elite.finance.risk_ia.infrastructure.messaging;

import com.elite.finance.common.event.TransactionEvent;
import com.elite.finance.risk_ia.application.service.RiskEngineService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class TransactionConsumer {

    private final RiskEngineService riskEngineService;

    @KafkaListener(topics = "transaction-events", groupId = "risk-analysis-group")
    public void consume(TransactionEvent event) {
        log.info("### EVENTO RECEBIDO ### Transação ID: {} | Valor: R$ {}",
                event.transactionId(), event.amount());

        try {
            riskEngineService.analyze(event);
        } catch (Exception e) {
            log.error("Erro crítico ao processar análise de risco para transação {}: {}",
                    event.transactionId(), e.getMessage());
            // Em produção bancária, aqui implementaríamos uma Dead Letter Topic (DLT)
        }
    }
}