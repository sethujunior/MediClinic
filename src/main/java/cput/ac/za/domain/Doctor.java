package cput.ac.za.domain;

import jakarta.persistence.*;

@Entity
@Table(name = "doctor")
public class Doctor {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long doctorID;
    private String fullname;
    private String email;
    private String phoneNumber;
    @OneToOne
    @JoinColumn(name = "userID")
    private User user;

    public Doctor() {
    }

    public Doctor(Builder builder) {
        this.doctorID = builder.doctorID;
        this.fullname = builder.fullname;
        this.email = builder.email;
        this.phoneNumber = builder.phoneNumber;
        this.user = builder.user;
    }

    public Long getDoctorID() {
        return doctorID;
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
        return "Doctor{" +
                "doctorID=" + doctorID +
                ", fullname='" + fullname + '\'' +
                ", email='" + email + '\'' +
                ", phoneNumber='" + phoneNumber + '\'' +
                ", user=" + user +
                '}';
    }

    public static class Builder {
        private Long doctorID;
        private String fullname;
        private String email;
        private String phoneNumber;
        private User user;

        public Builder setDoctorID(Long doctorID) {
            this.doctorID = doctorID;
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

        public Builder copy(Doctor doctor) {
            this.doctorID = doctor.doctorID;
            this.fullname = doctor.fullname;
            this.email = doctor.email;
            this.phoneNumber = doctor.phoneNumber;
            this.user = doctor.user;
            return this;
        }
        public Doctor build() {
            return new Doctor(this);
        }

    }
}
