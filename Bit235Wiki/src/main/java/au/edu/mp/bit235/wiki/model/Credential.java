/*
 * Student Name : XUELIJIE
 * Student ID   : 1580892
 * Subject      : BIT235
 * Assessment   : Assessment 2 - Part A - Wiki Administrator Login
 * File         : Credential.java - immutable Model of one stored username/password pair
 */
package au.edu.mp.bit235.wiki.model;

/**
 * Represents a single administrator credential.
 *
 * In Part A the credential is hard-coded (no database yet), so this object is simply
 * created once by the repository. In Part B the very same class will be populated from
 * a database row, which keeps the rest of the application unchanged.
 *
 * The fields are "final" and there are no setters: a credential should never be modified
 * after it has been created (immutable object).
 */
public class Credential {

    /** The stored username, e.g. "barun". */
    private final String username;

    /** The stored password, e.g. "123". */
    private final String password;

    /**
     * Creates a credential.
     *
     * @param username the username that is allowed to log in
     * @param password the matching password
     */
    public Credential(String username, String password) {
        this.username = username;   // copy the argument into the field
        this.password = password;   // copy the argument into the field
    }

    /** @return the stored username */
    public String getUsername() {
        return username;
    }

    /** @return the stored password */
    public String getPassword() {
        return password;
    }

    /**
     * The password is intentionally left out of the string representation so it cannot
     * leak into a log file.
     */
    @Override
    public String toString() {
        return "Credential{username='" + username + "'}";
    }
}
