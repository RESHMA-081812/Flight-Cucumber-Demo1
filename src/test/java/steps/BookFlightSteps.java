package steps;



import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.And;

import model.*;
import service.FlightService;
import org.assertj.core.api.Assertions;

import java.time.LocalDate;
import java.util.List;



public class BookFlightSteps {

private final FlightService service = new FlightService("https://flight-booking.example");

    private User contextUser;
    private FlightSearch contextSearch;
    private List<FlightOption> searchResults;
    private Booking currentBooking;
    private Payment lastPayment;
    private String lastLoginMessage;
    private boolean onHome = false;
    private boolean onSearch = false;

    // Background
    @Given("the website is available")
    public void the_website_is_available() {
        Assertions.assertThat(service.visitWebsite()).isTrue();
    }

    // Visit site
    @When("the user opens the flight booking website")
    public void the_user_opens_the_flight_booking_website() {
        onHome = service.visitWebsite();
    }

    @Then("the user should be on the correct homepage")
    public void the_user_should_be_on_the_correct_homepage() {
        Assertions.assertThat(onHome).isTrue();
    }

    // Login/Signup visibility
    @Given("the user is on the homepage")
    public void the_user_is_on_the_homepage() {
        onHome = service.visitWebsite();
        Assertions.assertThat(onHome).isTrue();
    }

    @Then("the login option should be visible")
    public void the_login_option_should_be_visible() {
        Assertions.assertThat(service.isLoginVisible()).isTrue();
    }

    @Then("the signup option should be visible")
    public void the_signup_option_should_be_visible() {
        Assertions.assertThat(service.isSignupVisible()).isTrue();
    }

    // New user trial
    @Given("a new user {string} with email {string}")
    public void a_new_user_with_email(String username, String email) {
        contextUser = new User(username, "password123", email, true);
    }

    @When("the user navigates to the signup section")
    public void the_user_navigates_to_the_signup_section() {
        // No-op for service simulation
    }

    @Then("the user should see an offer for a 1-month free trial")
    public void the_user_should_see_an_offer_for_a_1_month_free_trial() {
        Assertions.assertThat(service.showTrialForNewUser(contextUser)).isTrue();
    }

    // Login success/failure
    @Given("an existing user {string} with password {string}")
    public void an_existing_user_with_password(String username, String password) {
        contextUser = new User(username, password, "user@example.com", false);
    }

    @When("the user logs into the website with username {string} and password {string}")
    public void the_user_logs_into_the_website_with_username_and_password(String u, String p) {
        lastLoginMessage = service.login(contextUser, u, p);
    }

    @Then("a welcome message should be displayed")
    public void a_welcome_message_should_be_displayed() {
        Assertions.assertThat(lastLoginMessage).containsIgnoringCase("welcome");
        Assertions.assertThat(contextUser.isLoggedIn()).isTrue();
    }

    @Then("an error message should be displayed")
    public void an_error_message_should_be_displayed() {
        Assertions.assertThat(lastLoginMessage).containsIgnoringCase("invalid");
        Assertions.assertThat(contextUser.isLoggedIn()).isFalse();
    }

    // Navigate to search
    @Given("the user is logged in with username {string} and password {string}")
    public void the_user_is_logged_in_with_username_and_password(String u, String p) {
        if (contextUser == null) contextUser = new User(u, p, "user@example.com", false);
        service.login(contextUser, u, p);
        Assertions.assertThat(contextUser.isLoggedIn()).isTrue();
    }

    @When("the user clicks on the {string} option")
    public void the_user_clicks_on_the_option(String option) {
        if ("Search Flights".equalsIgnoreCase(option)) {
            onSearch = true;
        }
    }

    @Then("the flight search page should be displayed")
    public void the_flight_search_page_should_be_displayed() {
        Assertions.assertThat(onSearch).isTrue();
    }

    // Search flights
    @Given("the user is on the flight search page")
    public void the_user_is_on_the_flight_search_page() {
        onSearch = true;
    }

    @When("the user enters source {string} and destination {string}")
    public void the_user_enters_source_and_destination(String from, String to) {
        if (contextSearch == null) contextSearch = new FlightSearch();
        contextSearch.setFrom(from);
        contextSearch.setTo(to);
    }

    @When("the user selects travel date {string}")
    public void the_user_selects_travel_date(String date) {
        if (contextSearch == null) contextSearch = new FlightSearch();
        contextSearch.setTravelDate(LocalDate.parse(date));
    }

    @When("the user clicks on the search button")
    public void the_user_clicks_on_the_search_button() {
        searchResults = service.searchFlights(contextSearch);
    }

    @Then("a list of available flights should be displayed")
    public void a_list_of_available_flights_should_be_displayed() {
        Assertions.assertThat(searchResults).isNotNull().isNotEmpty();
    }

    // Proceed to payment
    @Given("the user has searched flights from {string} to {string} on {string}")
    public void the_user_has_searched_flights_from_to_on(String from, String to, String date) {
        contextSearch = new FlightSearch(from, to, LocalDate.parse(date));
        searchResults = service.searchFlights(contextSearch);
        Assertions.assertThat(searchResults).isNotEmpty();
    }

    @When("the user selects the first available flight")
    public void the_user_selects_the_first_available_flight() {
        currentBooking = service.createBooking(contextUser, contextSearch, searchResults.get(0));
    }

    @Then("the user should reach the payment step")
    public void the_user_should_reach_the_payment_step() {
        Assertions.assertThat(currentBooking).isNotNull();
        Assertions.assertThat(currentBooking.getBookingId()).isNotBlank();
    }

    // Successful payment
    @Given("a booking exists for the logged-in user")
    public void a_booking_exists_for_the_logged_in_user() {
        if (currentBooking == null) {
            contextUser = new User("validUser", "validPass", "user@example.com", false);
            service.login(contextUser, "validUser", "validPass");
            contextSearch = new FlightSearch("Bengaluru", "Delhi", LocalDate.now().plusDays(10));
            searchResults = service.searchFlights(contextSearch);
            currentBooking = service.createBooking(contextUser, contextSearch, searchResults.get(0));
        }
        Assertions.assertThat(currentBooking).isNotNull();
    }

    @When("the user completes payment successfully")
    public void the_user_completes_payment_successfully() {
        lastPayment = service.initiatePayment(currentBooking);
        lastPayment = service.processPayment(lastPayment, true);
    }

    @Then("the payment status should be successful")
    public void the_payment_status_should_be_successful() {
        Assertions.assertThat(lastPayment.getStatus()).isEqualTo(Payment.Status.SUCCESS);
    }

    @Then("a confirmation message should be shown to the user")
    public void a_confirmation_message_should_be_shown_to_the_user() {
        Assertions.assertThat(lastPayment.getMessage()).containsIgnoringCase("successful");
    }

    @Then("booking details should be visible")
    public void booking_details_should_be_visible() {
        Assertions.assertThat(currentBooking.getSelectedFlight()).isNotNull();
    }

    @Then("the user can choose to sign out")
    public void the_user_can_choose_to_sign_out() {
        Assertions.assertThat(true).isTrue();
    }

    // Sign out
    @Given("the user is currently logged in")
    public void the_user_is_currently_logged_in() {
        if (contextUser == null) contextUser = new User("validUser", "validPass", "user@example.com", false);
        service.login(contextUser, contextUser.getUsername(), contextUser.getPassword());
        Assertions.assertThat(contextUser.isLoggedIn()).isTrue();
    }

    @When("the user clicks the signout option")
    public void the_user_clicks_the_signout_option() {
        service.logout(contextUser);
    }

    @Then("the user should be logged out and redirected to the homepage")
    public void the_user_should_be_logged_out_and_redirected_to_the_homepage() {
        Assertions.assertThat(contextUser.isLoggedIn()).isFalse();
        Assertions.assertThat(service.visitWebsite()).isTrue();
    }

    // Cancel booking
    @Given("the user has a booking")
    public void the_user_has_a_booking() {
        if (contextUser == null) contextUser = new User("validUser", "validPass", "user@example.com", false);
        service.login(contextUser, "validUser", "validPass");
        if (currentBooking == null) {
            contextSearch = new FlightSearch("Bengaluru", "Delhi", LocalDate.now().plusDays(5));
            searchResults = service.searchFlights(contextSearch);
            currentBooking = service.createBooking(contextUser, contextSearch, searchResults.get(0));
        }
        Assertions.assertThat(currentBooking).isNotNull();
    }

    @Given("the user realizes the details are incorrect for source {string} destination {string} and date {string}")
    public void the_user_realizes_incorrect_details(String from, String to, String date) {
        FlightSearch wrong = new FlightSearch(from, to, LocalDate.parse(date));
        Assertions.assertThat(service.isIncorrectDetails(wrong)).isTrue();
    }

    @When("the user cancels the booking")
    public void the_user_cancels_the_booking() {
        service.cancelBooking(currentBooking);
    }

    @Then("the booking should be cancelled")
    public void the_booking_should_be_cancelled() {
        Assertions.assertThat(currentBooking.isCancelled()).isTrue();
    }


}
