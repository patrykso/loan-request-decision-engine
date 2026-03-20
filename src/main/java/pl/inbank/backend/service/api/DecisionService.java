package pl.inbank.backend.service.api;

import pl.inbank.backend.dtos.GetDecisionRequest;
import pl.inbank.backend.dtos.GetDecisionResponse;

import java.util.Optional;

public interface DecisionService {
    Optional<GetDecisionResponse> calculateMaximumLoanAmount(GetDecisionRequest request);
}
