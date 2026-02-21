package service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

import model.Booking;
import model.FlightOption;
import model.FlightSearch;
import model.Payment;
import model.User;

public class FlightService {

	 private final String websiteUrl;

	    public FlightService(String websiteUrl) {
	        this.websiteUrl = websiteUrl;
	    }

	    public boolean visitWebsite() {
	        return websiteUrl != null && websiteUrl.startsWith("https://");
	    }

	    public boolean isLoginVisible() { return true; }
	    public boolean isSignupVisible() { return true; }

	    public boolean showTrialForNewUser(User user) {
	        return user != null && user.isNewUser();
	    }

	    public String login(User user, String inputUser, String inputPass) {
	        if (user.getUsername().equals(inputUser) && user.getPassword().equals(inputPass)) {
	            user.setLoggedIn(true);
	            return "Welcome, " + user.getUsername() + "!";
	        } else {
	            user.setLoggedIn(false);
	            return "Invalid username or password";
	        }
	    }

	    public List<FlightOption> searchFlights(FlightSearch search) {
	        List<FlightOption> results = new ArrayList<>();
	        if (search != null && search.isValidRoute()) {
	            results.add(new FlightOption("6E101", "IndiGo",  LocalDate.now().atStartOfDay().toLocalTime().withHour(9).withMinute(25),  LocalTime.of(11, 45), new BigDecimal("5499")));
	            results.add(new FlightOption("AI302", "Air India", LocalTime.of(13, 15), LocalTime.of(15, 35), new BigDecimal("6299")));
	            results.add(new FlightOption("UK207", "Vistara",  LocalTime.of(18, 40), LocalTime.of(21,  0), new BigDecimal("6999")));
	        }
	        return results;
	    }

	    public Booking createBooking(User user, FlightSearch search, FlightOption selected) {
	        if (user == null || !user.isLoggedIn()) throw new IllegalStateException("User must be logged in");
	        if (selected == null) throw new IllegalArgumentException("No flight selected");
	        return new Booking(user, search, selected);
	    }

	    public Payment initiatePayment(Booking booking) {
	        if (booking == null) throw new IllegalArgumentException("Booking is null");
	        BigDecimal amount = booking.getSelectedFlight().getPrice();
	        return new Payment(booking.getBookingId(), amount);
	    }

	    public Payment processPayment(Payment payment, boolean simulateSuccess) {
	        if (simulateSuccess) {
	            payment.setStatus(Payment.Status.SUCCESS);
	            payment.setMessage("Payment successful. Confirmation email sent.");
	        } else {
	            payment.setStatus(Payment.Status.FAILED);
	            payment.setMessage("Payment failed. Try another method.");
	        }
	        return payment;
	    }

	    public boolean logout(User user) {
	        if (user == null) return false;
	        user.setLoggedIn(false);
	        return true;
	    }

	    public boolean cancelBooking(Booking booking) {
	        if (booking == null) return false;
	        booking.setCancelled(true);
	        return true;
	    }

	    public boolean isIncorrectDetails(FlightSearch search) {
	        if (search == null) return true;
	        if (search.getFrom() == null || search.getTo() == null) return true;
	        if (search.getFrom().equalsIgnoreCase(search.getTo())) return true;
	        LocalDate d = search.getTravelDate();
	        return d == null || d.isBefore(LocalDate.now());
	    }


}
