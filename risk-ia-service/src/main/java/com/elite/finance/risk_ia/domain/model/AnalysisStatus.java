package com.elite.finance.risk_ia.domain.model;

public enum AnalysisStatus {
    /**
     * Transação legítima, liberada para liquidação.
     */
    APPROVED,

    /**
     * Suspeita de fraude confirmada, transação deve ser bloqueada.
     */
    REJECTED,

    /**
     * Erro no processamento da IA; requer revisão manual ou reprocessamento.
     */
    UNDER_REVIEW,

    /**
     * Transação bloqueada por políticas de conformidade (Compliance).
     */
    BLOCKED
}