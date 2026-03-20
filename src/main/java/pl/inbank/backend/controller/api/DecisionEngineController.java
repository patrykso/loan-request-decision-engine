package pl.inbank.backend.controller.api;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import pl.inbank.backend.dtos.GetDecisionRequest;
import pl.inbank.backend.dtos.GetDecisionResponse;

public interface DecisionEngineController {
    @PostMapping("api/decision")
    @ResponseStatus(HttpStatus.OK)
    @ResponseBody
    GetDecisionResponse getDecision(@RequestBody GetDecisionRequest request);
}
