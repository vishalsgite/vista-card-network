package com.vistaCardNetwork.visacardnetwork.controller;

import com.vistaCardNetwork.visacardnetwork.dto.CardIssueRequest;
import com.vistaCardNetwork.visacardnetwork.dto.CardIssueResponse;
import com.vistaCardNetwork.visacardnetwork.service.CardNetworkService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/cards")
@RequiredArgsConstructor
@Slf4j
public class CardNetworkController {

    private final CardNetworkService cardNetworkService;

    @PostMapping("/issueDebitCard")
    public ResponseEntity<CardIssueResponse> issueDebitCard(@RequestBody CardIssueRequest request) {
        log.info("{} CARD ISSUE API HIT", request.getTracerId());
        CardIssueResponse response = cardNetworkService.issueDebitCard(request);
        return ResponseEntity.ok(response);
    }
}
