package com.ebs.service;
import com.ebs.dto.TransactionRequestDTO;
import com.ebs.dto.TransactionResponseDTO;
import com.ebs.entity.TransactionEntity;
import com.ebs.repository.TransactionRepository;

import lombok.RequiredArgsConstructor;

import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class TransactionServiceImpl implements TransactionService {
    private final TransactionRepository repository;
    private final ModelMapper modelMapper; 

    @Override
    @Transactional
    public TransactionEntity saveTransaction(TransactionRequestDTO dto) {
        TransactionEntity entity = modelMapper.map(dto, TransactionEntity.class);
        entity.setTransactionId(null);
        entity.setReferenceNumber(java.util.UUID.randomUUID().toString());
        entity.setCreatedAt(java.time.LocalDateTime.now());
        
        return repository.save(entity);
    }

    @Override
    public Page<TransactionResponseDTO> findByAccountId(Long accountId, Pageable pageable) {
        // 1. Get the Page of Entities from the database
        Page<TransactionEntity> entityPage = repository.findByAccountId(accountId, pageable);
        
        // 2. Convert each Entity in the Page to a TransactionResponseDTO
        return entityPage.map(entity -> modelMapper.map(entity, TransactionResponseDTO.class));
    }
	
	@Override
	public Page<TransactionResponseDTO> getTransactionHistory(Long accountId, Pageable pageable) {
	    // Fetch from Repository
	    Page<TransactionEntity> entityPage = repository.findByAccountId(accountId, pageable);
	    
	    // Convert Entity to DTO
	    return entityPage.map(entity -> modelMapper.map(entity, TransactionResponseDTO.class));
	}

	@Override
	public List<TransactionResponseDTO> getRecentTransactions(Long accountId) {
		return repository.findTop10ByAccountIdOrderByCreatedAtDesc(accountId)
	            .stream()
	            .map(entity -> modelMapper.map(entity, TransactionResponseDTO.class))
	            .collect(Collectors.toList());
	}
	
	@Override
	public TransactionResponseDTO getTransactionById(Long transactionId) {
	    // 1. Fetch from repository, throw exception if not found
	    TransactionEntity entity = repository.findById(transactionId)
	            .orElseThrow(() -> new RuntimeException("Transaction not found with ID: " + transactionId));
	    
	    // 2. Map to DTO
	    return modelMapper.map(entity, TransactionResponseDTO.class);
	}
}