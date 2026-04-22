package model;

import java.io.Serializable;
import javax.persistence.*;

/** Stores customer feedback for a completed appointment. */
@Entity
public class Rating implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long ratingId;

    /** One rating per appointment. */
    @OneToOne(optional = false)
    @JoinColumn(name = "appointment_id")
    private MyAppointment appointment;

    /** Score for the doctor (1–10). */
    private int doctorRating;

    /** Score for the counter staff (1–10). */
    private int staffRating;

    /** Optional free-text comment from the customer. */
    @Lob
    @Column(nullable = true)
    private String comment;

    /** Staff member being rated (if applicable). */
    @ManyToOne
    @JoinColumn(name = "staff_user_id")
    private MyUser staff;

    // Getters and setters
    public Long getRatingId() { return ratingId; }
    public void setRatingId(Long ratingId) { this.ratingId = ratingId; }

    public MyAppointment getAppointment() { return appointment; }
    public void setAppointment(MyAppointment appointment) { this.appointment = appointment; }

    public int getDoctorRating() { return doctorRating; }
    public void setDoctorRating(int doctorRating) { this.doctorRating = doctorRating; }

    public int getStaffRating() { return staffRating; }
    public void setStaffRating(int staffRating) { this.staffRating = staffRating; }

    public String getComment() { return comment; }
    public void setComment(String comment) { this.comment = comment; }

    public MyUser getStaff() { return staff; }
    public void setStaff(MyUser staff) { this.staff = staff; }

    // Equality based on identifier
    @Override
    public int hashCode() {
        return (ratingId != null ? ratingId.hashCode() : 0);
    }

    @Override
    public boolean equals(Object obj) {
        if (!(obj instanceof Rating)) return false;
        Rating other = (Rating) obj;
        if (this.ratingId == null && other.ratingId != null) return false;
        return this.ratingId != null && this.ratingId.equals(other.ratingId);
    }

    @Override
    public String toString() {
        return "model.Rating[ratingId=" + ratingId + "]";
    }
}
