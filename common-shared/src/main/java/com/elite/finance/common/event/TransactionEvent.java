package com.elite.finance.common.event;

import java.math.BigDecimal;
import java.util.UUID;

/**
 * Contrato canônico para eventos de transação financeira.
 * Este record é imutável e compartilhado entre o Ledger e o Motor de IA.
 */
public record TransactionEvent(
        UUID transactionId,
        UUID sourceAccountId,
        UUID destinationAccountId,
        BigDecimal amount,
        String status
) {}