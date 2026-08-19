package com.example.demo.BankingRepository;

import com.example.demo.Model.Banking;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BankingRepository extends JpaRepository<Banking,Long> {

}
