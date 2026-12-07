package com.omer.paysoft.repository;

import com.omer.paysoft.entity.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {
    // Bir cüzdana ait gelen veya giden tüm işlemleri tarihe göre yeniden eskiye sıralar
    List<Transaction> findBySenderWalletIdOrReceiverWalletIdOrderByCreatedAtDesc(Long senderWalletId, Long receiverWalletId);
}