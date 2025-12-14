package com.vistaCardNetwork.visacardnetwork.service;

import com.vistaCardNetwork.visacardnetwork.dto.CardIssueRequest;
import com.vistaCardNetwork.visacardnetwork.dto.CardIssueResponse;
import com.vistaCardNetwork.visacardnetwork.dto.IssueCardDetails;
import com.vistaCardNetwork.visacardnetwork.entity.NetworkCardEntity;
import com.vistaCardNetwork.visacardnetwork.repository.NetworkCardRepository;
import com.vistaCardNetwork.visacardnetwork.util.CardNumberGenerator;
import com.vistaCardNetwork.visacardnetwork.util.NetworkConstants;
import com.vistaCardNetwork.visacardnetwork.util.NetworkResponseCodes;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Random;

@Service
@RequiredArgsConstructor
@Slf4j
public class CardNetworkServiceImpl implements CardNetworkService {

    private final NetworkCardRepository repository;
    private final CardNumberGenerator cardNumberGenerator;

    @Override
    public CardIssueResponse issueDebitCard(CardIssueRequest request) {

        log.info("{} CARD NETWORK RECEIVED REQUEST : {}", request.getTracerId(), request);

        try {

            String cardNumber = cardNumberGenerator.generateCardNumber(NetworkConstants.NETWORK_PREFIX,
                    request.getBankCode()
            );

            String cvv = String.format("%03d", new Random().nextInt(999));
            String expiryDate = LocalDate.now()
                    .plusYears(5)
                    .format(DateTimeFormatter.ofPattern("MM/yy"));

            NetworkCardEntity entity = NetworkCardEntity.builder()
                    .cardNetwork(NetworkConstants.CARD_NETWORK)
                    .bankCode(request.getBankCode())
                    .accountNumber(request.getAccountNumber())
                    .cardNumber(cardNumber)
                    .cardType(request.getCardType())
                    .expiryDate(expiryDate)
                    .cvv(cvv)
                    .status("ACTIVE")
                    .build();

            repository.save(entity);

            log.info("{} CARD GENERATED AND SAVED SUCCESSFULLY : {}", request.getTracerId(), entity);

            return CardIssueResponse.builder()
                    .responseCode(NetworkResponseCodes.SUCCESS)
                    .responseMessage("CARD ISSUED SUCCESSFULLY")
                    .issueCardDetails(
                            IssueCardDetails.builder()
                                    .status("SUCCESS")
                                    .cardNumber(cardNumber)
                                    .expiryDate(expiryDate)
                                    .cvv(cvv)
                                    .cardNetwork(NetworkConstants.CARD_NETWORK)
                                    .issuedAt(LocalDateTime.now())
                                    .build()
                    )
                    .build();

        } catch (Exception ex) {

            log.error(
                    "{} ERROR OCCURRED WHILE ISSUING CARD : {}",
                    request.getTracerId(),
                    ex.getMessage(),
                    ex
            );

            return CardIssueResponse.builder()
                    .responseCode(NetworkResponseCodes.INTERNAL_ERROR)
                    .responseMessage("FAILED TO ISSUE CARD")
                    .issueCardDetails(
                            IssueCardDetails.builder()
                                    .status("FAILED")
                                    .cardNetwork(NetworkConstants.CARD_NETWORK)
                                    .issuedAt(LocalDateTime.now())
                                    .build()
                    )
                    .build();
        }
    }
}
