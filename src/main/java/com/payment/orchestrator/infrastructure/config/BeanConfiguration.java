package com.payment.orchestrator.infrastructure.config;

import com.payment.orchestrator.application.port.in.CreateTransactionUseCase;
import com.payment.orchestrator.application.port.in.FindTransactionUseCase;
import com.payment.orchestrator.application.port.out.PaymentGatewayPort;
import com.payment.orchestrator.application.port.out.TransactionRepositoryPort;
import com.payment.orchestrator.application.service.TransactionService;
import com.payment.orchestrator.domain.model.PaymentGatewayResponse;
import com.payment.orchestrator.domain.model.Transaction;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@Configuration
public class BeanConfiguration {

    @Bean
    public TransactionService transactionService(
            TransactionRepositoryPort transactionRepositoryPort,
            PaymentGatewayPort paymentGatewayPort) {
        return new TransactionService(transactionRepositoryPort, paymentGatewayPort);
    }
    

}
