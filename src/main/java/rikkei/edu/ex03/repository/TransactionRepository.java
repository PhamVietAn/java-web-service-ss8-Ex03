package rikkei.edu.ex03.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import rikkei.edu.ex03.model.entity.Transaction;

import java.util.Optional;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {

    Optional<Transaction> findByTransactionCode(String transactionCode);
}