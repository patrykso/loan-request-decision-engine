# Decision Engine
Simple decision engine made in Java Spring Boot to approve or reject a loan. After submitting a form, the decision is made: whether the request was approved and what is the max loan a user can get.

## Usage
- copy the repository and run the project with maven
- go to http://localhost:8080/index.html
- submit the form
- decision endpoint: http://localhost:8080/api/decision

## Example users
- 49002010965 - debt
- 49002010976 - segment 1 (credit_modifier = 100)
- 49002010987 - segment 2 (credit_modifier = 300)
- 49002010998 - segment 3 (credit_modifier = 1000)

## Constraints
- Minimum input and output sum can be 2000 €
- Maximum input and output sum can be 10000 €
- Minimum loan period can be 12 months
- Maximum loan period can be 60 months

## Approval of loan request
`credit score = (credit modifier / loan amount) * loan period`
- If the result is less than 1, then we would not approve such a sum.