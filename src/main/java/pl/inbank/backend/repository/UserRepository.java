package pl.inbank.backend.repository;

import org.springframework.stereotype.Repository;
import pl.inbank.backend.entities.User;

import java.util.Optional;

@Repository
public class UserRepository {

    private static final User user1 = User.builder()
            .personalCode(49002010965L)
            .hasDebt(true)
            .build();

    private static final User user2 = User.builder()
            .personalCode(49002010976L)
            .creditModifier(100)
            .build();

    private static final User user3 = User.builder()
            .personalCode(49002010987L)
            .creditModifier(300)
            .build();

    private static final User user4 = User.builder()
            .personalCode(49002010998L)
            .creditModifier(1000)
            .build();

    public Optional<User> findByPersonalCode(Long personalCode) {
        if (personalCode == 49002010965L) {
            return Optional.of(user1);
        } else if (personalCode == 49002010976L) {
            return Optional.of(user2);
        } else if (personalCode == 49002010987L) {
            return Optional.of(user3);
        } else if (personalCode == 49002010998L) {
            return Optional.of(user4);
        } else {
            return Optional.empty();
        }
    }
}