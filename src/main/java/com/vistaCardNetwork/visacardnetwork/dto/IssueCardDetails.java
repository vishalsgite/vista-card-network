package com.vistaCardNetwork.visacardnetwork.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;


@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class IssueCardDetails {

    private String status;          // SUCCESS / FAILED
    private String cardNumber;      // Full PAN (masked in logs)
    private String expiryDate;      // MM/YY
    private String cvv;             // 3-digit
    private String cardNetwork;     // VISTA
    private LocalDateTime issuedAt;

    @Override
    public String toString() {
        return "ISSUE_CARD_DETAILS{" +
                "STATUS='" + status + '\'' +
                ", CARD_NUMBER='**** **** **** " +
                (cardNumber != null && cardNumber.length() >= 4
                        ? cardNumber.substring(cardNumber.length() - 4)
                        : "NA") + '\'' +
                ", EXPIRY_DATE='" + expiryDate + '\'' +
                ", CVV='***'" +
                ", CARD_NETWORK='" + cardNetwork + '\'' +
                ", ISSUED_AT=" + issuedAt +
                '}';
    }
}

