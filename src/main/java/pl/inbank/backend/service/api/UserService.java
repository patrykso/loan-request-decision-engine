package pl.inbank.backend.service.api;

import pl.inbank.backend.entities.User;

public interface UserService {
    User getUserByPersonalCode(Long personalCode);
}
