package pl.inbank.backend.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import pl.inbank.backend.dtos.GetDecisionRequest;
import pl.inbank.backend.dtos.GetDecisionResponse;
import pl.inbank.backend.entities.User;
import pl.inbank.backend.service.api.DecisionService;
import pl.inbank.backend.service.api.UserService;

import java.util.Optional;

@Service
public class DecisionDefaultService implements DecisionService {
    private static final int MIN_AMOUNT = 2000;
    private static final int MAX_AMOUNT = 10000;
    private static final int MIN_PERIOD = 12;
    private static final int MAX_PERIOD = 60;

    private final UserService userService;

    @Autowired
    public DecisionDefaultService(UserService userService) {
        this.userService = userService;
    }

    @Override
    public Optional<GetDecisionResponse> calculateMaximumLoanAmount(GetDecisionRequest request) {
        // understanding this as -> approve or not request, also respond with max amount possible to loan
        User user = userService.getUserByPersonalCode(request.getPersonalCode());

        if (user.isHasDebt()) { // "If a person has debt then we do not approve any amount"
            return Optional.of(buildDecisionResponse(false, 0, 0));
        }

        int userCreditModifier = user.getCreditModifier();
        int userRequestedLoanPeriod = request.getLoanPeriod();
        float maxAmountForRequestedLoanPeriod = calculateMaxAmount(userCreditModifier, userRequestedLoanPeriod);
        boolean approved = isSumApproved(
                calculateCreditScore(
                        userCreditModifier,
                        request.getLoanAmount(),
                        userRequestedLoanPeriod)
        );

        if (maxAmountForRequestedLoanPeriod >= MIN_AMOUNT) {
            return Optional.of(buildDecisionResponse(
                    approved,
                    Math.min(maxAmountForRequestedLoanPeriod, MAX_AMOUNT),
                    userRequestedLoanPeriod));
        }

        for (int period = MIN_PERIOD; period <= MAX_PERIOD; period++) {
            float candidateAmount = calculateMaxAmount(userCreditModifier, period);
            if (candidateAmount >= MIN_AMOUNT) {
                return Optional.of(buildDecisionResponse(
                        approved,
                        Math.min(candidateAmount, MAX_AMOUNT),
                        period
                ));
            }
        }

        return Optional.of(buildDecisionResponse(false, 0, 0));
    }

    private float calculateMaxAmount(int creditModifier, int loanPeriod) {
        return creditModifier * loanPeriod;
    }

    private GetDecisionResponse buildDecisionResponse(boolean approved, float maximumLoanAmount, int approvedPeriod) {
        return GetDecisionResponse.builder()
                .approved(approved)
                .maximumLoanAmount(maximumLoanAmount)
                .approvedPeriod(approvedPeriod)
                .build();
    }

    private float calculateCreditScore(int creditModifier, float loanAmount, int loanPeriod) {
        if (loanAmount <= 0) {
            return 0;
        }
        return (creditModifier / loanAmount) * loanPeriod;
    }

    private boolean isSumApproved(float creditScore) {
        return !(creditScore < 1);
    }
}
