package com.example.demo.Service;


import com.example.demo.BankingRepository.BankingRepository;
import com.example.demo.Model.Banking;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class BankingService {
    private final BankingRepository bankingRepository;

    public BankingService(BankingRepository bankingRepository) {
        this.bankingRepository = bankingRepository;
    }

    public void add(Banking banking) {
        bankingRepository.save(banking);
    }
    @Transactional
    public void withdrawAndDeposit(Long from, Long to) {

        Banking sender = bankingRepository.findById(from)
                .orElseThrow();
        Banking receiver = bankingRepository.findById(to)
                .orElseThrow();

        sender.setBalance(sender.getBalance() - 100);
        bankingRepository.save(sender);
        receiver.setBalance(receiver.getBalance()+100);
        bankingRepository.save(receiver);

    }
}
