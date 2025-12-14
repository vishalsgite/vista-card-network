package com.vistaCardNetwork.visacardnetwork.service;

import com.vistaCardNetwork.visacardnetwork.dto.CardIssueRequest;
import com.vistaCardNetwork.visacardnetwork.dto.CardIssueResponse;

public interface CardNetworkService {
    CardIssueResponse issueDebitCard(CardIssueRequest request);
}
