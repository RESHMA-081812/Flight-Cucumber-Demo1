package model;

import java.time.LocalDate;

public class FlightSearch {

private String from;
    private String to;
    private LocalDate travelDate;

    public FlightSearch() {}

    public FlightSearch(String from, String to, LocalDate travelDate) {
        this.from = from;
        this.to = to;
        this.travelDate = travelDate;
    }

    public String getFrom() { return from; }
    public void setFrom(String from) { this.from = from; }

    public String getTo() { return to; }
    public void setTo(String to) { this.to = to; }

    public LocalDate getTravelDate() { return travelDate; }
    public void setTravelDate(LocalDate travelDate) { this.travelDate = travelDate; }

    public boolean isValidRoute() {
        return from != null && !from.isBlank()
            && to != null && !to.isBlank()
            && !from.equalsIgnoreCase(to)
            && travelDate != null
            && !travelDate.isBefore(LocalDate.now());
    }


}
