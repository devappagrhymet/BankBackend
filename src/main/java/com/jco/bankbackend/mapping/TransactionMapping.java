package com.jco.bankbackend.mapping;

import com.jco.bankbackend.dto.TransactionDTO;
import com.jco.bankbackend.entity.Transaction;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Component;

@Component
public class TransactionMapping {
    public TransactionDTO toTransactionDTO(Transaction transaction){
        if (transaction==null){
            return null;
        }
        TransactionDTO transactionDTO = new TransactionDTO();
        BeanUtils.copyProperties(transaction, transactionDTO);
        return transactionDTO;
    }
    public Transaction toTransaction(TransactionDTO transactionDTO){
        if(transactionDTO==null){
            return null;
        }
        Transaction transaction = new Transaction();
        BeanUtils.copyProperties(transactionDTO, transaction);
        return transaction;
    }
}
