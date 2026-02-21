package model;

import java.time.LocalDateTime;
import java.util.UUID;

public class Booking {

private String bookingId;
    private User user;
    private FlightSearch search;
    private FlightOption selectedFlight;
    private LocalDateTime createdAt;
    private boolean cancelled;

    public Booking() {}

    public Booking(User user, FlightSearch search, FlightOption selectedFlight) {
        this.bookingId = UUID.randomUUID().toString();
        this.user = user;
        this.search = search;
        this.selectedFlight = selectedFlight;
        this.createdAt = LocalDateTime.now();
        this.cancelled = false;
    }

    public String getBookingId() { return bookingId; }
    public void setBookingId(String bookingId) { this.bookingId = bookingId; }

    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }

    public FlightSearch getSearch() { return search; }
    public void setSearch(FlightSearch search) { this.search = search; }

    public FlightOption getSelectedFlight() { return selectedFlight; }
    public void setSelectedFlight(FlightOption selectedFlight) { this.selectedFlight = selectedFlight; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public boolean isCancelled() { return cancelled; }
    public void setCancelled(boolean cancelled) { this.cancelled = cancelled; }
}



