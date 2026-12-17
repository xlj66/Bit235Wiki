/*
 * Student Name : XUELIJIE
 * Student ID   : 1580892
 * Subject      : BIT235
 * Assessment   : Assessment 2 - Part A - Wiki Administrator Login
 * File         : CredentialRepository.java - Repository layer (the "data access" part of MVC)
 */
package au.edu.mp.bit235.wiki.repository;

import au.edu.mp.bit235.wiki.model.Credential;   // the Model object this repository hands back
import org.springframework.stereotype.Repository; // marks the class as a Spring-managed data-access bean

import java.util.Optional;                       // Optional avoids returning a "null" credential

/**
 * Repository = the only class that knows WHERE the credentials are stored.
 *
 * Part A requirement: the authentication does not use a database, so the single
 * acceptable username and password are hard-coded here as constants.
 *
 * In Part B this class is the only place that has to change: instead of returning the
 * hard-coded constant it will query the database. The Service and Controller layers do
 * not need to be modified, which is the whole point of the layered (MVC) design.
 */
@Repository
public class CredentialRepository {

    /**
     * The one username that is allowed to log in.
     * Requirement (b): first name in lower case, e.g. "barun".
     */
    public static final String ACCEPTED_USERNAME = "xuelijie";

    /**
     * The one password that is allowed to log in.
     * Requirement (b): the password is 123.
     */
    public static final String ACCEPTED_PASSWORD = "123";

    /** The single credential record kept in memory for the lifetime of the application. */
    private final Credential storedCredential = new Credential(ACCEPTED_USERNAME, ACCEPTED_PASSWORD);

    /**
     * Looks up a credential by username - the in-memory equivalent of
     * "SELECT * FROM users WHERE username = ?".
     *
     * @param username the username typed into the login form
     * @return an Optional containing the credential when the username exists,
     *         or an empty Optional when it does not
     */
    public Optional<Credential> findByUsername(String username) {
        // Guard clause: never touch equals() with a null reference, it would throw a NullPointerException
        if (username == null) {
            return Optional.empty();                       // nothing can match a null username
        }

        // Usernames are compared ignoring case so "Barun" and "barun" both work,
        // while the password (checked in the service) stays case-sensitive.
        if (username.trim().equalsIgnoreCase(storedCredential.getUsername())) {
            return Optional.of(storedCredential);         // username found -> wrap the record
        }

        return Optional.empty();                          // username not found
    }

    /**
     * Exposes the number of administrator accounts. Useful for the Part B dashboard and
     * for the unit tests, and it keeps "how many records exist" logic inside the repository.
     *
     * @return the number of stored credentials (always 1 in Part A)
     */
    public long count() {
        return 1L;                                        // one hard-coded administrator
    }
}
