package cput.ac.za.domain;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name = "patient")
public class Patient {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long patientID;
    private String fullname;
    private String email;
    private String phoneNumber;
    @OneToOne
    @JoinColumn(name = "userID")
    private User user;
    @OneToMany(mappedBy = "patient")
    @JsonIgnore
    private List<Appointment> appointments;


    public Patient() {
    }
    public Patient(Builder builder) {
        this.patientID = builder.patientID;
        this.fullname = builder.fullname;
        this.email = builder.email;
        this.phoneNumber = builder.phoneNumber;
        this.user = builder.user;
        this.appointments = builder.appointments;
    }

    public Long getPatientID() {
        return patientID;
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
    public List<Appointment> getAppointments() {
        return appointments;
    }

    @Override
    public String toString() {
        return "Patient{" +
                "patientID=" + patientID +
                ", fullname='" + fullname + '\'' +
                ", email='" + email + '\'' +
                ", phoneNumber='" + phoneNumber + '\'' +
                ", user=" + user +
                '}';
    }

    public static class Builder {
        private Long patientID;
        private String fullname;
        private String email;
        private String phoneNumber;
        private User user;
        private List<Appointment> appointments;

        public Builder setPatientID(Long patientID) {
            this.patientID = patientID;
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

        public Builder setAppointments(List<Appointment> appointments) {
            this.appointments = appointments;
            return this;
        }


        public Builder copy(Patient patient) {
            this.patientID = patient.getPatientID();
            this.fullname = patient.getFullname();
            this.email = patient.getEmail();
            this.phoneNumber = patient.getPhoneNumber();
            this.user = patient.getUser();
            this.appointments = patient.getAppointments();
            return this;
        }
        public Patient build() {
            return new Patient(this);
        }

    }
}
