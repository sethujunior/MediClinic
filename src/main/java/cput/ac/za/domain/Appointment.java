package cput.ac.za.domain;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Table(name = "appointment")
public class Appointment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long appointmentID;
    @ManyToOne
    @JoinColumn(name = "patient_id")
    private Patient patient;
    @ManyToOne
    @JoinColumn(name = "doctor_id")
    private Doctor doctor;
    private LocalDate date;
    private LocalTime time;
    private String description;
    @Enumerated(EnumType.STRING)
    private Status status;

    public Appointment() {
    }
    public Appointment(Builder builder) {
        this.appointmentID = builder.appointmentID;
        this.patient = builder.patient;
        this.doctor = builder.doctor;
        this.date = builder.date;
        this.time = builder.time;
        this.description = builder.description;
        this.status = builder.status;
    }

    public Long getAppointmentID() {
        return appointmentID;
    }

    public Patient getPatient() {
        return patient;
    }

    public Doctor getDoctor() {
        return doctor;
    }

    public LocalDate getDate() {
        return date;
    }

    public LocalTime getTime() {
        return time;
    }

    public String getDescription() {
        return description;
    }

    public Status getStatus() {
        return status;
    }

    @Override
    public String toString() {
        return "Appointment{" +
                "appointmentID=" + appointmentID +
                ", date=" + date +
                ", time='" + time + '\'' +
                ", description='" + description + '\'' +
                ", status=" + status +
                '}';
    }

    public static class Builder {
        private Long appointmentID;
        private Patient patient;
        private Doctor doctor;
        private LocalDate date;
        private LocalTime time;
        private String description;
        private Status status;

        public Builder setAppointmentID(Long appointmentID) {
            this.appointmentID = appointmentID;
            return this;
        }

        public Builder setPatient(Patient patient) {
            this.patient = patient;
            return this;
        }

        public Builder setDoctor(Doctor doctor) {
            this.doctor = doctor;
            return this;
        }
        public Builder setDate(LocalDate date) {
            this.date = date;
            return this;
        }
            public Builder setTime(LocalTime time) {
            this.time = time;
            return this;
        }
        public Builder setDescription(String description) {
            this.description = description;
            return this;
        }
        public Builder setStatus(Status status) {
            this.status = status;
            return this;
        }
        public Builder copy(Appointment appointment) {
            this.appointmentID = appointment.getAppointmentID();
            this.doctor = appointment.getDoctor();
            this.patient = appointment.getPatient();
            this.date = appointment.getDate();
            this.time = appointment.getTime();
            this.description = appointment.getDescription();
            this.status = appointment.getStatus();
            return this;
        }
        public Appointment build() {
            return new Appointment(this);
        }
    }
}
