package com.elite.finance.risk_ia;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.kafka.annotation.EnableKafka;

@EnableKafka
@SpringBootApplication
@EntityScan(basePackages = {"com.elite.finance.risk_ia.domain.model"})
@EnableJpaRepositories(basePackages = {"com.elite.finance.risk_ia.infrastructure.persistence"})
public class RiskIaApplication {
    public static void main(String[] args) {
        SpringApplication.run(RiskIaApplication.class, args);
    }
}