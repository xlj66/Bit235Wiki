/*
 * Student Name : XUELIJIE
 * Student ID   : 1580892
 * Subject      : BIT235
 * Assessment   : Assessment 2 - Part A - Wiki Administrator Login
 * File         : AuthenticationService.java - Service layer contract
 */
package au.edu.mp.bit235.wiki.service;

/**
 * Service-layer interface for authenticating a wiki administrator.
 *
 * The controller depends on this interface, not on the implementation. That is the
 * "program to an interface" principle: the implementation can be replaced (e.g. a
 * database-backed one in Part B, or a mock one in the tests) without touching the
 * controller.
 */
public interface AuthenticationService {

    /**
     * Checks whether the supplied username and password identify an administrator.
     *
     * @param username the username typed into the login form
     * @param password the password typed into the login form
     * @return true when the credential is valid, false for every other case
     *         (blank fields, unknown user, wrong password)
     */
    boolean isValidUser(String username, String password);
}
