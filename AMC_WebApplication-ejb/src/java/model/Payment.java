package model;

import java.io.Serializable;
import java.util.Date;
import javax.persistence.*;

/** Stores a payment tied to an appointment. */
@Entity
@Table(name = "Payment")
public class Payment implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO) // keep as AUTO to match your setup
    private Long paymentId;

    @Column
    private Double amount;                 // e.g., 120.00

    @Column(length = 16)                   // "paid" / "pending"
    private String status;

    @Temporal(TemporalType.TIMESTAMP)
    private Date paymentDate;

    @ManyToOne(optional = false)
    @JoinColumn(name = "appointment_id")   // matches existing column name
    private MyAppointment appointment;

    public Payment() { }

    public Payment(MyAppointment appointment, Double amount, String status, Date paymentDate) {
        this.appointment = appointment;
        this.amount = amount;
        this.status = status;
        this.paymentDate = paymentDate;
    }

    // getters and setters

    public Long getPaymentId() {
        return paymentId;
    }

    public void setPaymentId(Long paymentId) {
        this.paymentId = paymentId;
    }

    public Double getAmount() {
        return amount;
    }

    public void setAmount(Double amount) {
        this.amount = amount;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Date getPaymentDate() {
        return paymentDate;
    }

    public void setPaymentDate(Date paymentDate) {
        this.paymentDate = paymentDate;
    }

    public MyAppointment getAppointment() {
        return appointment;
    }

    public void setAppointment(MyAppointment appointment) {
        this.appointment = appointment;
    }

    // equality based on primary key

    @Override
    public int hashCode() {
        return (paymentId != null) ? paymentId.hashCode() : 0;
    }

    @Override
    public boolean equals(Object obj) {
        if (!(obj instanceof Payment)) return false;
        Payment other = (Payment) obj;
        if (this.paymentId == null || other.paymentId == null) return false;
        return this.paymentId.equals(other.paymentId);
    }

    @Override
    public String toString() {
        return "model.Payment[paymentId=" + paymentId + "]";
    }
}
