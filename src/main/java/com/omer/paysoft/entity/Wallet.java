package com.omer.paysoft.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "wallets")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Wallet {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Finansal işlemlerde virgülden sonraki kuruş hassasiyeti kaybolmasın diye double yerine BigDecimal kullanılır!
    @Column(nullable = false, precision = 19, scale = 4)
    private BigDecimal balance = BigDecimal.ZERO;

    @Column(nullable = false, length = 3)
    private String currency; // Örn: "TRY", "USD", "EUR"

    @Column(nullable = false, unique = true)
    private String walletNumber; // Örn: Benzersiz IBAN / Cüzdan numarası

    // Bir kullanıcının birden fazla cüzdanı olabilir (Many Wallets -> One User)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false) // SQL'deki Foreign Key sütunu
    private User user;

    @Column(updatable = false)
    private LocalDateTime createdAt;

    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
    }
}