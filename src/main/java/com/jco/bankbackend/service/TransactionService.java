package com.jco.bankbackend.service;

import com.jco.bankbackend.dto.TransactionDTO;
import com.jco.bankbackend.entity.Transaction;

import java.util.List;

public interface TransactionService {
    public List<TransactionDTO> findAll();
    public TransactionDTO findById(Long idTransaction);
    public TransactionDTO save(Transaction transaction);
    public TransactionDTO update(Transaction transaction);
    public TransactionDTO delete(Transaction transaction);

    public TransactionDTO deleteById(Long idTransaction);
}
