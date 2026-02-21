package model;


import java.math.BigDecimal;
import java.time.LocalTime;

public class FlightOption 
{
    private String flightNumber;
    private String carrier;
    private LocalTime departureTime;
    private LocalTime arrivalTime;
    private BigDecimal price;

    public FlightOption() {}

    public FlightOption(String flightNumber, String carrier,
                        LocalTime departureTime, LocalTime arrivalTime,
                        BigDecimal price) {
        this.flightNumber = flightNumber;
        this.carrier = carrier;
        this.departureTime = departureTime;
        this.arrivalTime = arrivalTime;
        this.price = price;
    }

    public String getFlightNumber() { return flightNumber; }
    public void setFlightNumber(String flightNumber) { this.flightNumber = flightNumber; }

    public String getCarrier() { return carrier; }
    public void setCarrier(String carrier) { this.carrier = carrier; }

    public LocalTime getDepartureTime() { return departureTime; }
    public void setDepartureTime(LocalTime departureTime) { this.departureTime = departureTime; }

    public LocalTime getArrivalTime() { return arrivalTime; }
    public void setArrivalTime(LocalTime arrivalTime) { this.arrivalTime = arrivalTime; }

    public BigDecimal getPrice() { return price; }
    public void setPrice(BigDecimal price) { this.price = price; }

    @Override
    public String toString() {
        return carrier + " " + flightNumber + " " + departureTime + "→" + arrivalTime + " ₹" + price;
    }
}

