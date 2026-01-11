package com.jco.bankbackend.service.serviceImpl;

import com.jco.bankbackend.dto.TransactionDTO;
import com.jco.bankbackend.entity.Transaction;
import com.jco.bankbackend.mapping.TransactionMapping;
import com.jco.bankbackend.repository.TransactionRepository;
import com.jco.bankbackend.service.TransactionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class TransactionServiceImpl implements TransactionService {
    TransactionRepository transactionRepository;
    TransactionMapping transactionMapping;
    @Autowired
    public TransactionServiceImpl(TransactionRepository transactionRepository, TransactionMapping transactionMapping){
        this.transactionRepository = transactionRepository;
        this.transactionMapping = transactionMapping;
    }

    @Override
    public List<TransactionDTO> findAll(){
        List<Transaction> transactions = transactionRepository.findAll();
        return transactions.stream().map(t->transactionMapping.toTransactionDTO(t)).collect(Collectors.toList());
    }
    @Override
    public TransactionDTO findById(Long idTransaction){
        Transaction transaction = transactionRepository.findById(idTransaction).orElse(null);
        return transactionMapping.toTransactionDTO(transaction);
    }
    @Override
    public TransactionDTO save(Transaction transaction){
        Transaction transaction1 = transactionRepository.save(transaction);
        return transactionMapping.toTransactionDTO(transaction1);
    }
    @Override
    public TransactionDTO update(Transaction transaction){
        Transaction transaction1 = transactionRepository.save(transaction);
        return transactionMapping.toTransactionDTO(transaction1);
    }
    @Override
    public TransactionDTO delete(Transaction transaction){
        transactionRepository.delete(transaction);
        return transactionMapping.toTransactionDTO(transaction);
    }
    @Override
    public TransactionDTO deleteById(Long idTransaction){
        Transaction transaction = transactionRepository.findById(idTransaction).orElse(null);
        transactionRepository.deleteById(idTransaction);
        return transactionMapping.toTransactionDTO(transaction);
    }
}
