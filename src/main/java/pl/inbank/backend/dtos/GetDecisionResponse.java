package pl.inbank.backend.dtos;

import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ToString
@EqualsAndHashCode
public class GetDecisionResponse {
    private float maximumLoanAmount;
    private boolean approved;
    private int approvedPeriod;
}
