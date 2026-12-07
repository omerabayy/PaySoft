package com.omer.paysoft.repository;

import com.omer.paysoft.entity.Wallet;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface WalletRepository extends JpaRepository<Wallet, Long> {
    Optional<Wallet> findByWalletNumber(String walletNumber);
    List<Wallet> findByUserId(Long userId);
}