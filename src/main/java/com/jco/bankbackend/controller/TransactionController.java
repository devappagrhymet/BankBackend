package com.jco.bankbackend.controller;

import com.jco.bankbackend.dto.TransactionDTO;
import com.jco.bankbackend.entity.Transaction;
import com.jco.bankbackend.service.serviceImpl.TransactionServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/transaction")
@CrossOrigin("*")
public class TransactionController {
    TransactionServiceImpl transactionServiceImpl;
    @Autowired
    public TransactionController(TransactionServiceImpl transactionServiceImpl){
        this.transactionServiceImpl = transactionServiceImpl;
    }

    @GetMapping("/all")
    public List<TransactionDTO> getAll(){
        return transactionServiceImpl.findAll();
    }

    @PostMapping("/save")
    public TransactionDTO save(@RequestBody Transaction transaction){
        return transactionServiceImpl.save(transaction);
    }

    @PostMapping("/update")
    public TransactionDTO update(@RequestBody Transaction transaction){
        return transactionServiceImpl.update(transaction);
    }

    @PostMapping("/delete")
    public TransactionDTO delete(@RequestBody Transaction transaction){
        return transactionServiceImpl.delete(transaction);
    }

    @GetMapping("/delete/{idTransaction}")
    public TransactionDTO deleteById(@PathVariable Long idTransaction){
        return transactionServiceImpl.deleteById(idTransaction);
    }

    @GetMapping("/find/{idTransaction}")
    public TransactionDTO findById(@PathVariable Long idTransaction){
        return transactionServiceImpl.findById(idTransaction);
    }
}
