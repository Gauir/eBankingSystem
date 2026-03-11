package com.ebs.service;

import com.ebs.dto.TransactionRequestDTO;
import com.ebs.dto.TransactionResponseDTO;
import com.ebs.entity.TransactionEntity;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface TransactionService {

	TransactionEntity saveTransaction(TransactionRequestDTO dto);
	Page<TransactionResponseDTO> findByAccountId(Long accountId, Pageable pageable);
	Page<TransactionResponseDTO> getTransactionHistory(Long accountId, Pageable pageable);
	List<TransactionResponseDTO> getRecentTransactions(Long accountId);
	TransactionResponseDTO getTransactionById(Long transactionId);
}
