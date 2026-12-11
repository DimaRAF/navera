package com.navera.navera_backend.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.UuidGenerator;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "password_reset_token")
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class PasswordRestToken {

    @Id
    @GeneratedValue
    @UuidGenerator
    @Column(name = "password_reset_token_id")
    private UUID passwordResetTokenId;

    @Column(name = "token")
    private String token;

    @OneToOne
    @JoinColumn(name = "user_id")
    private Users user;

    @Column(name = "expiry_date")
    private LocalDateTime expiryDate;


}
