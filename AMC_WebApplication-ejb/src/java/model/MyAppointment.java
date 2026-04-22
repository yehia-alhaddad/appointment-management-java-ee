package model;

import java.io.Serializable;
import java.util.Date;
import java.util.Objects;
import javax.persistence.*;

/**
 * Appointment entity linking a customer and a doctor on a specific date/time.
 * Stores a simple lifecycle status and optional feedback text.
 */
@Entity
@Table(name = "MY_APPOINTMENT")
@NamedQueries({
    @NamedQuery(name = "MyAppointment.findByUser",
            query = "SELECT a FROM MyAppointment a WHERE a.customer = :user OR a.doctor = :user"),
    @NamedQuery(name = "MyAppointment.findBookedByDoctor",
            query = "SELECT a FROM MyAppointment a WHERE a.doctor = :doctor AND a.status = 'booked'"),
    @NamedQuery(name = "MyAppointment.findCompletedByDoctor",
            query = "SELECT a FROM MyAppointment a WHERE a.doctor = :doctor AND a.status = 'completed'")
})
public class MyAppointment implements Serializable {

    private static final long serialVersionUID = 1L;

    // Common status strings used across the app
    public static final String STATUS_BOOKED    = "booked";
    public static final String STATUS_COMPLETED = "completed";

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name = "APPOINTMENT_ID")
    private Long appointmentId;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "APPT_DATETIME", nullable = false)
    private Date appointmentDateTime;

    @Column(name = "STATUS", length = 20, nullable = false)
    private String status; // e.g. "booked", "completed"

    @Lob
    @Column(name = "FEEDBACK")
    private String feedback;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "DOCTOR_ID", referencedColumnName = "userId")
    private MyUser doctor;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "CUSTOMER_ID", referencedColumnName = "userId")
    private MyUser customer;

    /** JPA requires a no-args constructor. */
    public MyAppointment() {
    }

    // Getters and setters

    public Long getAppointmentId() {
        return appointmentId;
    }

    public void setAppointmentId(Long appointmentId) {
        this.appointmentId = appointmentId;
    }

    public Date getAppointmentDateTime() {
        return appointmentDateTime;
    }

    public void setAppointmentDateTime(Date appointmentDateTime) {
        this.appointmentDateTime = appointmentDateTime;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public MyUser getDoctor() {
        return doctor;
    }

    public void setDoctor(MyUser doctor) {
        this.doctor = doctor;
    }

    public MyUser getCustomer() {
        return customer;
    }

    public void setCustomer(MyUser customer) {
        this.customer = customer;
    }

    public String getFeedback() {
        return feedback;
    }

    public void setFeedback(String feedback) {
        this.feedback = feedback;
    }

    // Convenience helpers

    /** True if the record is in the "booked" state. */
    @Transient
    public boolean isBooked() {
        return STATUS_BOOKED.equalsIgnoreCase(status);
    }

    /** True if the record is in the "completed" state. */
    @Transient
    public boolean isCompleted() {
        return STATUS_COMPLETED.equalsIgnoreCase(status);
    }

    // Equality and diagnostics

    @Override
    public int hashCode() {
        return Objects.hashCode(appointmentId);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof MyAppointment)) return false;
        MyAppointment other = (MyAppointment) obj;
        return Objects.equals(this.appointmentId, other.appointmentId);
    }

    @Override
    public String toString() {
        return "MyAppointment{id=" + appointmentId + ", status=" + status + "}";
    }
}
