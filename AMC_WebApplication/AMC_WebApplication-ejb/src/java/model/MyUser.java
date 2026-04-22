package model;

import java.io.Serializable;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;

/**
 * Core user record used by all roles (manager, staff, doctor, customer).
 */
@Entity
public class MyUser implements Serializable {

    private static final long serialVersionUID = 1L;

    // Primary key
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long userId;

    // Basic profile and auth fields
    private String username;
    private String password;
    private String name;
    private String email;
    private String phone;

    // Role and additional info
    private String role;   // manager, staff, doctor, customer
    private String gender;
    private String ic;
    private String address;

    public MyUser() {
    }

    public MyUser(Long userId, String username, String password, String name,
                  String email, String phone, String role, String gender,
                  String ic, String address) {
        this.userId = userId;
        this.username = username;
        this.password = password;
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.role = role;
        this.gender = gender;
        this.ic = ic;
        this.address = address;
    }

    // Getters / Setters
    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }

    public String getGender() { return gender; }
    public void setGender(String gender) { this.gender = gender; }

    public String getIc() { return ic; }
    public void setIc(String ic) { this.ic = ic; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    // Equality by identifier
    @Override
    public int hashCode() {
        int hash = 0;
        hash += (userId != null ? userId.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object obj) {
        if (!(obj instanceof MyUser)) return false;
        MyUser other = (MyUser) obj;
        if ((this.userId == null && other.userId != null) ||
            (this.userId != null && !this.userId.equals(other.userId))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "model.MyUser[ userId=" + userId + " ]";
    }
}
