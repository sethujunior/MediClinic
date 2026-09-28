package cput.ac.za.domain;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name = "prescription")
public class Prescription {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long prescriptionID;
    @ManyToOne
    @JoinColumn(name = "patientID")
    private Patient patient;
    @ManyToOne
    @JoinColumn(name = "medicationID")
    private Medication medication;
    @ManyToOne
    @JoinColumn(name = "doctorID")
    private Doctor doctor;
    private String dosage;
    private String frequency;
    private String duration;
    private LocalDate prescriptionDate;
    private String instructions;

    public Prescription() {
    }

    public Prescription(Builder builder) {
        this.prescriptionID = builder.prescriptionID;
        this.patient = builder.patient;
        this.medication = builder.medication;
        this.doctor = builder.doctor;
        this.dosage = builder.dosage;
        this.frequency = builder.frequency;
        this.duration = builder.duration;
        this.prescriptionDate = builder.prescriptionDate;
        this.instructions = builder.instructions;

    }

    public Long getPrescriptionID() {
        return prescriptionID;
    }

    public Patient getPatient() {
        return patient;
    }

    public Medication getMedication() {
        return medication;
    }

    public Doctor getDoctor() {
        return doctor;
    }

    public String getDosage() {
        return dosage;
    }

    public String getFrequency() {
        return frequency;
    }

    public String getDuration() {
        return duration;
    }

    public LocalDate getPrescriptionDate() {
        return prescriptionDate;
    }

    public String getInstructions() {
        return instructions;
    }

    @Override
    public String toString() {
        return "Prescription{" +
                "prescriptionID=" + prescriptionID +
                ", patient=" + patient +
                ", medication=" + medication +
                ", doctor=" + doctor +
                ", dosage='" + dosage + '\'' +
                ", frequency='" + frequency + '\'' +
                ", duration='" + duration + '\'' +
                ", prescriptionDate=" + prescriptionDate +
                ", instructions='" + instructions + '\'' +
                '}';
    }

    public static class Builder {
        private Long prescriptionID;
        private Patient patient;
        private Medication medication;
        private Doctor doctor;
        private String dosage;
        private String frequency;
        private String duration;
        private LocalDate prescriptionDate;
        private String instructions;

        public Builder setPrescriptionID(Long prescriptionID) {
            this.prescriptionID = prescriptionID;
            return this;
        }
        public Builder setPatient(Patient patient) {
            this.patient = patient;
            return this;
        }
        public Builder setMedication(Medication medication) {
            this.medication = medication;
            return this;
        }

        public Builder setDoctor(Doctor doctor) {
            this.doctor = doctor;
            return this;
        }

        public Builder setDosage(String dosage) {
            this.dosage = dosage;
            return this;
        }
        public Builder setFrequency(String frequency) {
            this.frequency = frequency;
            return this;
        }
        public Builder setDuration(String duration) {
            this.duration = duration;
            return this;
        }
        public Builder setPrescriptionDate(LocalDate prescriptionDate) {
            this.prescriptionDate = prescriptionDate;
            return this;
        }
        public Builder setInstructions(String instructions) {
            this.instructions = instructions;
            return this;
        }

        public Builder copy(Prescription prescription) {
            this.prescriptionID = prescription.prescriptionID;
            this.patient = prescription.patient;
            this.medication = prescription.medication;
            this.doctor = prescription.doctor;
            this.dosage = prescription.dosage;
            this.frequency = prescription.frequency;
            this.duration = prescription.duration;
            this.prescriptionDate = prescription.prescriptionDate;
            this.instructions = prescription.instructions;
            return this;
        }
        public Prescription build() {
            return new Prescription(this);
        }

    }
}
