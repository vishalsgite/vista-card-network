package com.vistaCardNetwork.visacardnetwork.entity;


import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;
import java.time.LocalDateTime;


@Entity
@Table(name = "vista_network_cards")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class NetworkCardEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String cardNetwork;     // VISTA
    private String bankCode;
    private String accountNumber;
    private String cardNumber;
    private String cardType;
    private String expiryDate;
    private String cvv;
    private String status;

    @CreationTimestamp
    private LocalDateTime issuedAt;
}
