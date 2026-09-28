package cput.ac.za.domain;

import jakarta.persistence.*;

@Entity
@Table(name = "admin")
public class Admin {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long adminID;
    private String fullname;
    private String email;
    private String phoneNumber;
    @OneToOne
    @JoinColumn(name = "userID")
    private User user;

    public Admin() {
    }

    public Admin(Builder builder) {
        this.adminID = builder.adminID;
        this.fullname = builder.fullname;
        this.email = builder.email;
        this.phoneNumber = builder.phoneNumber;
        this.user = builder.user;
    }

    public Long getAdminID() {
        return adminID;
    }

    public String getFullname() {
        return fullname;
    }

    public String getEmail() {
        return email;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public User getUser() {
        return user;
    }

    @Override
    public String toString() {
        return "Admin{" +
                "adminID=" + adminID +
                ", fullname='" + fullname + '\'' +
                ", email='" + email + '\'' +
                ", phoneNumber='" + phoneNumber + '\'' +
                ", user=" + user +
                '}';
    }

    public static class Builder {

        private Long adminID;
        private String fullname;
        private String email;
        private String phoneNumber;
        private User user;

        public Builder setAdminID(Long adminID) {
            this.adminID = adminID;
            return this;
        }

        public Builder setFullname(String fullname) {
            this.fullname = fullname;
            return this;
        }

        public Builder setEmail(String email) {
            this.email = email;
            return this;
        }

        public Builder setPhoneNumber(String phoneNumber) {
            this.phoneNumber = phoneNumber;
            return this;
        }

        public Builder setUser(User user) {
            this.user = user;
            return this;
        }

        public Builder copy(Admin admin) {
            this.adminID = admin.adminID;
            this.fullname = admin.fullname;
            this.email = admin.email;
            this.phoneNumber = admin.phoneNumber;
            this.user = admin.user;
            return this;
        }

        public Admin build() {
            return new Admin(this);
        }
    }
}