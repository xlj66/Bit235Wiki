/*
 * Student Name : XUELIJIE
 * Student ID   : 1580892
 * Subject      : BIT235
 * Assessment   : Assessment 2 - Part A - Wiki Administrator Login
 * File         : LoginController.java - Controller layer (the "C" of MVC)
 */
package au.edu.mp.bit235.wiki.controller;

import au.edu.mp.bit235.wiki.model.LoginRequest;            // Model that receives the form data
import au.edu.mp.bit235.wiki.service.AuthenticationService; // Service that performs the credential check
import jakarta.servlet.http.HttpSession;                    // server-side session that remembers the logged-in user
import org.springframework.stereotype.Controller;           // marks this class as a Spring MVC controller
import org.springframework.ui.Model;                        // Model: data handed from the controller to the view
import org.springframework.web.bind.annotation.GetMapping;   // maps HTTP GET requests to a method
import org.springframework.web.bind.annotation.ModelAttribute; // binds form fields onto a Java object
import org.springframework.web.bind.annotation.PostMapping;  // maps HTTP POST requests to a method
import org.springframework.web.servlet.mvc.support.RedirectAttributes; // survives a redirect with flash data

/**
 * Controller for the wiki administrator login.
 *
 * Responsibilities of this class (and nothing more):
 *   - decide which URL shows which page (@GetMapping / @PostMapping),
 *   - collect the submitted form data (@ModelAttribute),
 *   - ask the service layer whether the credentials are valid,
 *   - choose the next view (welcome page or login page with an error message).
 *
 * The password comparison itself lives in the service layer, not here.
 */
@Controller
public class LoginController {

    /** Key used to store the logged-in administrator's name inside the HTTP session. */
    public static final String SESSION_USER_KEY = "authenticatedUser";

    /** The service is injected via the constructor so the controller stays easy to test. */
    private final AuthenticationService authenticationService;

    /**
     * @param authenticationService the service bean Spring injects when the controller is created
     */
    public LoginController(AuthenticationService authenticationService) {
        this.authenticationService = authenticationService;   // remember the dependency
    }

    /**
     * Home page. There is no content yet in Part A, so the root URL simply forwards the
     * visitor to the login screen.
     *
     * "redirect:" tells Spring to send a 302 response, so the browser address bar
     * changes to /login and a refresh does not re-submit anything.
     *
     * @return a redirect instruction to /login
     */
    @GetMapping("/")
    public String home() {
        return "redirect:/login";
    }

    /**
     * Shows the login form (HTTP GET /login).
     *
     * @param model  the Model used to pass values to login.html
     * @param session the current HTTP session, used to check whether the user is already logged in
     * @return the name of the Thymeleaf template to render ("login" -> templates/login.html)
     */
    @GetMapping("/login")
    public String showLoginForm(Model model, HttpSession session) {
        // If the administrator already logged in, there is no reason to show the form again
        if (session.getAttribute(SESSION_USER_KEY) != null) {
            return "redirect:/welcome";
        }

        // An empty object must be supplied because login.html uses th:object="${loginRequest}"
        model.addAttribute("loginRequest", new LoginRequest());

        return "login";                       // render templates/login.html
    }

    /**
     * Handles the form submission (HTTP POST /login) and performs the authentication.
     *
     * @param loginRequest the object Spring fills with the submitted "username" and "password" fields
     * @param model        the Model used to send an error message back to the login page
     * @param session      the session used to remember a successful login
     * @return a redirect to /welcome on success, or the login view again on failure
     */
    @PostMapping("/login")
    public String processLogin(@ModelAttribute LoginRequest loginRequest, Model model, HttpSession session) {
        // Ask the service layer to validate the credentials - the controller does not check them itself
        boolean valid = authenticationService.isValidUser(loginRequest.getUsername(), loginRequest.getPassword());

        if (valid) {
            // Success: store the user name in the session so later pages know who is logged in
            session.setAttribute(SESSION_USER_KEY, loginRequest.getUsername().trim());
            // Redirect (Post/Redirect/Get) so the browser does not resubmit the password on refresh
            return "redirect:/welcome";
        }

        // Failure: put an error message in the Model and re-display the login form
        model.addAttribute("errorMessage", "Invalid username or password. Please try again.");
        // Keep the typed username so the user does not have to retype it
        loginRequest.setPassword(null);        // never echo the password back to the page
        model.addAttribute("loginRequest", loginRequest);

        return "login";                        // same template, now with an error banner
    }

    /**
     * The protected welcome page, only reachable after a successful login.
     *
     * @param model   the Model used to pass the user name to welcome.html
     * @param session the session that holds the logged-in user name
     * @return the welcome view, or a redirect back to the login page when not authenticated
     */
    @GetMapping("/welcome")
    public String showWelcomePage(Model model, HttpSession session) {
        // Read the value stored at login time; null means the visitor never logged in
        Object username = session.getAttribute(SESSION_USER_KEY);

        if (username == null) {
            // Not authenticated: send the visitor to the login page with a friendly notice
            return "redirect:/login?requiresLogin=true";
        }

        // Make the user name available to the template as ${username}
        model.addAttribute("username", username.toString());

        return "welcome";                      // render templates/welcome.html
    }

    /**
     * Logs the administrator out by destroying the session, then returns to the login page.
     *
     * @param session           the session to invalidate
     * @param redirectAttributes carries a one-time "flash" message across the redirect
     * @return a redirect to the login page
     */
    @GetMapping("/logout")
    public String logout(HttpSession session, RedirectAttributes redirectAttributes) {
        session.invalidate();                  // discard every attribute, including the user name
        // Flash attributes are stored for exactly one redirect, so the message shows once
        redirectAttributes.addFlashAttribute("infoMessage", "You have been logged out successfully.");
        return "redirect:/login";
    }
}
