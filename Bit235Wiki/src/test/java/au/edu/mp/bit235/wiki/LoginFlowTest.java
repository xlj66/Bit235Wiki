/*
 * Student Name : XUELIJIE
 * Student ID   : 1580892
 * Subject      : BIT235
 * Assessment   : Assessment 2 - Part A - Wiki Administrator Login
 * File         : LoginFlowTest.java - automated tests for the login flow (MVC + service layer)
 */
package au.edu.mp.bit235.wiki;

import au.edu.mp.bit235.wiki.repository.CredentialRepository; // used to read the accepted username/password
import org.junit.jupiter.api.DisplayName;                    // gives each test a readable name
import org.junit.jupiter.api.Test;                           // marks a method as a JUnit 5 test
import org.springframework.beans.factory.annotation.Autowired; // asks Spring to inject the field
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc; // sets up MockMvc
import org.springframework.boot.test.context.SpringBootTest;   // starts the full application context
import org.springframework.test.web.servlet.MockMvc;          // simulates an HTTP client without a real server

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;  // build GET requests
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post; // build POST requests
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.model;  // assert on the Model
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl; // assert on redirects
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;        // assert on HTTP status
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.view;          // assert on view name

/**
 * Verifies the three requirements of Assessment 2 - Part A:
 *   a) the login page is served,
 *   b) hard-coded credentials are checked,
 *   c) a correct login reaches the welcome page and a wrong one returns the error message.
 */
@SpringBootTest                                   // boot the whole app (controller + service + repository)
@AutoConfigureMockMvc                             // provide a MockMvc instance for the tests
class LoginFlowTest {

    @Autowired
    private MockMvc mockMvc;                      // the fake browser used to call the controller

    /** a) The login page is reachable with a GET request and renders the two input fields. */
    @Test
    @DisplayName("GET /login returns the login view")
    void loginPageIsShown() throws Exception {
        mockMvc.perform(get("/login"))                       // simulate the visitor opening /login
                .andExpect(status().isOk())                  // HTTP 200
                .andExpect(view().name("login"))             // templates/login.html is used
                .andExpect(model().attributeExists("loginRequest")); // the Model carries the form object
    }

    /** c) Correct credentials must redirect to the protected welcome page. */
    @Test
    @DisplayName("Correct credentials redirect to /welcome")
    void correctCredentialsReachWelcomePage() throws Exception {
        mockMvc.perform(post("/login")                                        // submit the form
                        .param("username", CredentialRepository.ACCEPTED_USERNAME) // the hard-coded user
                        .param("password", CredentialRepository.ACCEPTED_PASSWORD)) // the hard-coded password
                .andExpect(status().is3xxRedirection())                       // Spring answers with a redirect
                .andExpect(redirectedUrl("/welcome"));                        // target of the redirect
    }

    /** c) A wrong password must keep the user on the login page and show the error message. */
    @Test
    @DisplayName("Wrong password shows the error message")
    void wrongPasswordShowsError() throws Exception {
        mockMvc.perform(post("/login")
                        .param("username", CredentialRepository.ACCEPTED_USERNAME)
                        .param("password", "definitely-wrong"))
                .andExpect(status().isOk())                                   // the form is re-rendered
                .andExpect(view().name("login"))                              // same view
                .andExpect(model().attributeExists("errorMessage"));          // the error banner is populated
    }

    /** Blank input must also be rejected by the service layer. */
    @Test
    @DisplayName("Empty credentials are rejected")
    void emptyCredentialsAreRejected() throws Exception {
        mockMvc.perform(post("/login").param("username", "").param("password", ""))
                .andExpect(status().isOk())
                .andExpect(model().attributeExists("errorMessage"));
    }

    /** The welcome page must not be reachable without a session. */
    @Test
    @DisplayName("GET /welcome without login redirects to /login")
    void welcomeRequiresAuthentication() throws Exception {
        mockMvc.perform(get("/welcome"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/login?requiresLogin=true"));
    }
}
