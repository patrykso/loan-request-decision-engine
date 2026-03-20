package pl.inbank.backend.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import pl.inbank.backend.entities.User;
import pl.inbank.backend.repository.UserRepository;
import pl.inbank.backend.service.api.UserService;

@Service
public class UserDefaultService implements UserService {
    private final UserRepository repository;

    @Autowired
    public UserDefaultService(UserRepository repository) {
        this.repository = repository;
    }

    public User getUserByPersonalCode(Long personalCode) {
        return repository.findByPersonalCode(personalCode)
                .orElse(null);
    }
}
