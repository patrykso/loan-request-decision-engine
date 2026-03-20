package pl.inbank.backend.dtos;

import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ToString
@EqualsAndHashCode
public class GetDecisionRequest {
    private long personalCode;
    private float loanAmount;
    private int loanPeriod;
}