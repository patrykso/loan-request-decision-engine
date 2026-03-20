package pl.inbank.backend.controller.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;
import pl.inbank.backend.controller.api.DecisionEngineController;
import pl.inbank.backend.dtos.GetDecisionRequest;
import pl.inbank.backend.dtos.GetDecisionResponse;
import pl.inbank.backend.service.api.DecisionService;

@RestController
public class DecisionEngineDefaultController implements DecisionEngineController {

    private static final int MIN_AMOUNT = 2000;
    private static final int MAX_AMOUNT = 10000;
    private static final int MIN_PERIOD = 12;
    private static final int MAX_PERIOD = 60;

    private final DecisionService decisionService;

    @Autowired
    public DecisionEngineDefaultController(DecisionService service) {
        this.decisionService = service;
    }
    @Override
    public GetDecisionResponse getDecision(GetDecisionRequest request) {
        validateDecisionRequest(request);

        return decisionService.calculateMaximumLoanAmount(request)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid request"));
    }

    public void validateDecisionRequest(GetDecisionRequest request) {
        if (request == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Request cannot be null");
        }

        if (request.getPersonalCode() <= 0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Personal code cannot be null or negative");
        }

        if (request.getLoanAmount() < MIN_AMOUNT || request.getLoanAmount() > MAX_AMOUNT) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Loan amount must be between " + MIN_AMOUNT + " and " + MAX_AMOUNT);
        }

        if (request.getLoanPeriod() < MIN_PERIOD || request.getLoanPeriod() > MAX_PERIOD) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Loan period must be between " + MIN_PERIOD + " and " + MAX_PERIOD);
        }
    }
}
