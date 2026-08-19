package com.example.demo.Controller;
import com.example.demo.Model.Banking;
import com.example.demo.Service.BankingService;

import org.springframework.web.bind.annotation.*;

@RequestMapping("/api/bank")
@RestController
public class BankingController {
    private final BankingService bankingService;
    public BankingController(BankingService bankingService) {
        this.bankingService = bankingService;
    }

   @PostMapping("/addUsers")
    void addUsers(@RequestBody Banking banking){
        bankingService.add(banking);
   }
   @PostMapping("/deposit")
    void deposit(@RequestParam Long from,@RequestParam Long to){
        bankingService.withdrawAndDeposit(from,to);
   }

}
