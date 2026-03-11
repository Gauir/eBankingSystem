package com.ebs.controller;

import lombok.RequiredArgsConstructor;

import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

import com.ebs.dto.TransactionRequestDTO;
import com.ebs.dto.TransactionResponseDTO;
import com.ebs.entity.TransactionEntity;
import com.ebs.service.TransactionService;

@RestController
@RequestMapping("/api/transactions")
@RequiredArgsConstructor
public class TransactionController {

    private final TransactionService transactionService;
    private final ModelMapper modelMapper;

    @PostMapping("/record")
    public ResponseEntity<TransactionResponseDTO> saveTransaction(@RequestBody TransactionRequestDTO requestDTO) {
        TransactionEntity savedEntity = transactionService.saveTransaction(requestDTO);
        TransactionResponseDTO responseDTO = modelMapper.map(savedEntity, TransactionResponseDTO.class);
        return ResponseEntity.ok(responseDTO);
    }
    
    @GetMapping("/{accountId}/history")
    public ResponseEntity<Page<TransactionResponseDTO>> getTransactionHistory(
            @PathVariable Long accountId,
//            @PageableDefault(size = 10, sort = "createdAt", direction = Sort.Direction.DESC) Pageable pageable)
    @RequestParam (defaultValue = "0") int page,
    @RequestParam(defaultValue = "50") int size,
    @RequestParam(defaultValue = "createdAt") String sortBy,
    @RequestParam(defaultValue = "DESC") String direction)
    {
    	Sort sort = direction.equalsIgnoreCase("ASC") ? Sort.by(sortBy).ascending() : Sort.by(sortBy).descending();
        Pageable pageable = PageRequest.of(page, size, sort);
        
        return ResponseEntity.ok(transactionService.getTransactionHistory(accountId, pageable));
    }

    
    @GetMapping("/{accountId}/recent")
    public ResponseEntity<List<TransactionResponseDTO>> getRecentTransactions(@PathVariable Long accountId) {
        return ResponseEntity.ok(transactionService.getRecentTransactions(accountId));
    }
    
    @GetMapping("/{transactionId}")
    public ResponseEntity<TransactionResponseDTO> getTransactionById(@PathVariable Long transactionId) {
        return ResponseEntity.ok(transactionService.getTransactionById(transactionId));
    }
}