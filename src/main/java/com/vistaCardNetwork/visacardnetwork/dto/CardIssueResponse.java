package com.vistaCardNetwork.visacardnetwork.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CardIssueResponse {

    private String responseCode;
    private String responseMessage;
    private IssueCardDetails issueCardDetails;

    @Override
    public String toString() {
        return "CARD_ISSUE_RESPONSE{" +
                "RESPONSE_CODE='" + responseCode + '\'' +
                ", RESPONSE_MESSAGE='" + responseMessage + '\'' +
                ", ISSUE_CARD_DETAILS=" + issueCardDetails +
                '}';
    }
}
