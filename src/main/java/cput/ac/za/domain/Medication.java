package cput.ac.za.domain;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name = "medication")
public class Medication {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long medicationID;
    private String medicationName;
    private String description;
    private int quantity;
    @JsonIgnore
    @OneToMany(mappedBy = "medication")
    private List<Prescription> prescriptions;

    public Medication() {
    }

    public Medication(Builder builder) {
        this.medicationID = builder.medicationID;
        this.medicationName = builder.medicationName;
        this.description = builder.description;
        this.quantity = builder.quantity;
        this.prescriptions = builder.prescriptions;
    }

    public Long getMedicationID() {
        return medicationID;
    }

    public String getMedicationName() {
        return medicationName;
    }

    public String getDescription() {
        return description;
    }

    public int getQuantity() {
        return quantity;
    }

    public List<Prescription> getPrescriptions() {
        return prescriptions;
    }

    @Override
    public String toString() {
        return "Medication{" +
                "medicationID=" + medicationID +
                ", medicationName='" + medicationName + '\'' +
                ", description='" + description + '\'' +
                ", quantity=" + quantity +
                '}';
    }

    public static class Builder {

        private Long medicationID;
        private String medicationName;
        private String description;
        private int quantity;
        private List<Prescription> prescriptions;

        public Builder setMedicationID(Long medicationID) {
            this.medicationID = medicationID;
            return this;
        }

        public Builder setMedicationName(String medicationName) {
            this.medicationName = medicationName;
            return this;
        }

        public Builder setDescription(String description) {
            this.description = description;
            return this;
        }

        public Builder setQuantity(int quantity) {
            this.quantity = quantity;
            return this;
        }
        public Builder setPrescriptions() {
            this.prescriptions = prescriptions;
            return this;
        }

        public Builder copy(Medication medication) {
            this.medicationID = medication.medicationID;
            this.medicationName = medication.medicationName;
            this.description = medication.description;
            this.quantity = medication.quantity;
            this.prescriptions = medication.prescriptions;
            return this;
        }

        public Medication build() {
            return new Medication(this);
        }
    }
}
