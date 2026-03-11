package com.ebs.dto;

import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class TransactionResponseDTO {
    
    // This matches your database 'transaction_id'
    private Long transactionId;
    
    // These match the fields in your 'transactions' table
    private Long accountId;
    private String transactionType;
    private BigDecimal amount;
    private String description;
    private String referenceNumber;
    private BigDecimal balanceAfter;
    private LocalDateTime createdAt;
}