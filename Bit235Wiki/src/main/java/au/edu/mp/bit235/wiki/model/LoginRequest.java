/*
 * Student Name : XUELIJIE
 * Student ID   : 1580892
 * Subject      : BIT235
 * Assessment   : Assessment 2 - Part A - Wiki Administrator Login
 * File         : LoginRequest.java - the Model object that carries the submitted form data
 */
package au.edu.mp.bit235.wiki.model;

/**
 * Model class (a simple JavaBean) that holds the two values typed into the login form.
 *
 * Why does this class exist?
 *   Spring MVC can bind the HTML form fields directly onto a Java object by matching the
 *   field names ("username", "password") to the setter names (setUsername, setPassword).
 *   The controller receives one tidy object instead of two loose String parameters, and the
 *   same object is put back into the Model so the view can re-display what the user typed
 *   after a failed login attempt.
 *
 * A no-argument constructor is required by Spring so that it can create the object before
 * filling in the fields.
 */
public class LoginRequest {

    /** The username typed by the visitor - bound from the form input named "username". */
    private String username;

    /** The password typed by the visitor - bound from the form input named "password". */
    private String password;

    /**
     * No-argument constructor: used by Spring MVC when it instantiates this object
     * to hold the incoming form data, and by Thymeleaf when the object is bound with th:object.
     */
    public LoginRequest() {
        // Nothing to initialise - the fields stay null until the form is submitted.
    }

    /**
     * Convenience constructor used by the unit tests.
     *
     * @param username the username to pre-fill
     * @param password the password to pre-fill
     */
    public LoginRequest(String username, String password) {
        this.username = username;   // store the supplied username
        this.password = password;   // store the supplied password
    }

    /** @return the username typed into the form (may be null when the form is first shown) */
    public String getUsername() {
        return username;
    }

    /** @param username the username from the "Username" input box */
    public void setUsername(String username) {
        this.username = username;
    }

    /** @return the password typed into the form (may be null when the form is first shown) */
    public String getPassword() {
        return password;
    }

    /** @param password the password from the "Password" input box */
    public void setPassword(String password) {
        this.password = password;
    }

    /**
     * Never log or print the real password in production; the override only shows the
     * username so that accidental logging cannot leak credentials.
     */
    @Override
    public String toString() {
        return "LoginRequest{username='" + username + "'}";
    }
}
