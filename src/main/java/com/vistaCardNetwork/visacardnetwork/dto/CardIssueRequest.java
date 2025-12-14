package com.vistaCardNetwork.visacardnetwork.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CardIssueRequest {
    private String tracerId;
    private String bankCode;
    private String accountName;
    private String accountNumber;
    private String cardType;
}
