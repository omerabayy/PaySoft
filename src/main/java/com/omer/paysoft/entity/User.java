package com.omer.paysoft.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "users") // SQL'de "user" özel kelime olduğu için tablo adını "users" yapıyoruz
@Data // Lombok: Getter, Setter ve toString metotlarını arka planda otomatik yazar
@NoArgsConstructor // Parametresiz boş constructor oluşturur (JPA için zorunlu)
@AllArgsConstructor // Tüm alanları içeren constructor oluşturur
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // SQL'deki IDENTITY(1,1) otomatik artan ID
    private Long id;

    @Column(nullable = false)
    private String fullName;

    @Column(nullable = false, unique = true) // Aynı e-posta ile ikinci kayıt açılamaz
    private String email;

    @Column(nullable = false)
    private String password;

    @Column(nullable = false)
    private String role; // Örn: "ROLE_USER"

    @Column(updatable = false)
    private LocalDateTime createdAt;

    @PrePersist // Veri veritabanına ilk kez kaydedilmeden hemen önce otomatik çalışır
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
    }
}