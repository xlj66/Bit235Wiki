/*
 * Student Name : XUELIJIE
 * Student ID   : 1580892
 * Subject      : BIT235
 * Assessment   : Assessment 2 - Part A - Wiki Administrator Login
 * File         : AuthenticationServiceImpl.java - Service layer implementation (business rules)
 */
package au.edu.mp.bit235.wiki.service.impl;

import au.edu.mp.bit235.wiki.model.Credential;          // Model returned by the repository
import au.edu.mp.bit235.wiki.repository.CredentialRepository; // Repository this service delegates the lookup to
import au.edu.mp.bit235.wiki.service.AuthenticationService;   // the contract being implemented
import org.slf4j.Logger;                                // logging facade used by Spring Boot
import org.slf4j.LoggerFactory;                         // factory that creates the logger
import org.springframework.stereotype.Service;          // marks this class as a Spring service bean

import java.util.Optional;                              // Optional result of the repository lookup

/**
 * Service layer: holds the authentication rules.
 *
 * The controller never compares passwords itself. It only asks this class
 * "is this username/password combination valid?". That separation keeps the
 * controller thin (request/response handling) and puts the decision logic in
 * one reusable, testable place.
 */
@Service
public class AuthenticationServiceImpl implements AuthenticationService {

    /** Logger used to record successful and failed login attempts on the server console. */
    private static final Logger LOGGER = LoggerFactory.getLogger(AuthenticationServiceImpl.class);

    /** The repository is injected through the constructor (dependency injection). */
    private final CredentialRepository credentialRepository;

    /**
     * Constructor injection: Spring passes in the CredentialRepository bean when it
     * creates this service. Constructor injection is preferred over field injection
     * because the dependency cannot be null and the class stays easy to unit test.
     *
     * @param credentialRepository the repository that stores the administrator credential
     */
    public AuthenticationServiceImpl(CredentialRepository credentialRepository) {
        this.credentialRepository = credentialRepository;   // keep the reference for later use
    }

    /**
     * Validates the submitted form data.
     *
     * The three rules of Part A:
     *   1. both fields must be present (blank input is rejected before hitting the repository),
     *   2. the username must exist in the repository,
     *   3. the password must match the stored password exactly (case-sensitive).
     *
     * @param username the username typed into the form
     * @param password the password typed into the form
     * @return true only when all three rules pass
     */
    @Override
    public boolean isValidUser(String username, String password) {
        // Rule 1 - input validation. isBlank() also catches strings made of spaces only.
        if (username == null || username.isBlank() || password == null || password.isEmpty()) {
            LOGGER.warn("Login rejected: username or password was blank");
            return false;                                   // stop here, nothing to compare
        }

        // Rule 2 - ask the repository for the stored credential belonging to this username
        Optional<Credential> found = credentialRepository.findByUsername(username);

        // If the Optional is empty the username does not exist, so the login must fail
        if (found.isEmpty()) {
            LOGGER.warn("Login rejected: unknown username '{}'", username);
            return false;
        }

        // Rule 3 - compare the submitted password with the stored one.
        // equals() (not ==) is used because == would compare object references, not the text.
        Credential stored = found.get();                    // safe: the Optional is present
        boolean passwordMatches = stored.getPassword().equals(password);

        if (passwordMatches) {
            LOGGER.info("Login accepted for user '{}'", stored.getUsername());
        } else {
            LOGGER.warn("Login rejected: wrong password for user '{}'", username);
        }

        return passwordMatches;                             // true = correct credentials
    }
}
