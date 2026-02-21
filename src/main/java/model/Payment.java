package model;


import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

public class Payment 
{
    public enum Status { INITIATED, SUCCESS, FAILED }

    private String paymentId;
    private String bookingId;
    private BigDecimal amount;
    private Status status;
    private LocalDateTime timestamp;
    private String message;

    public Payment() {}

    public Payment(String bookingId, BigDecimal amount) {
        this.paymentId = UUID.randomUUID().toString();
        this.bookingId = bookingId;
        this.amount = amount;
        this.status = Status.INITIATED;
        this.timestamp = LocalDateTime.now();
        this.message = "Payment initiated";
    }

    public String getPaymentId() { return paymentId; }
    public void setPaymentId(String paymentId) { this.paymentId = paymentId; }

    public String getBookingId() { return bookingId; }
    public void setBookingId(String bookingId) { this.bookingId = bookingId; }

    public BigDecimal getAmount() { return amount; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }

    public Status getStatus() { return status; }
    public void setStatus(Status status) { this.status = status; }

    public LocalDateTime getTimestamp() { return timestamp; }
    public void setTimestamp(LocalDateTime timestamp) { this.timestamp = timestamp; }

    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }
}

