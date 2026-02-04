package com.payment.orchestrator.infrastructure.entity;

import com.payment.orchestrator.domain.model.TransactionStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "transactions")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TransactionEntity {

    @Id
    @Column(length = 36)
    private String transactionId;

    @Column(nullable = false, unique = true)
    private String clientTransactionId;

    @Column(nullable = false)
    private Long amount;

    @Column(nullable = false, length = 3)
    private String currency;

    @Column(nullable = false, length = 2)
    private String countryCode;

    @Column(nullable = false, length = 50)
    private String paymentMethodId;

    @Column(nullable = false)
    private String webhookUrl;

    @Column(nullable = false)
    private String redirectUrl;

    private String description;

    private LocalDateTime expirationTime;

    @Column(nullable = false)
    private LocalDateTime processingDate;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private TransactionStatus status;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "customer_id", referencedColumnName = "id")
    private CustomerEntity customer;
}
