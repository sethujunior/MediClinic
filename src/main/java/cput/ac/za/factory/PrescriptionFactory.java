package cput.ac.za.factory;

import cput.ac.za.domain.Medication;
import cput.ac.za.domain.Patient;
import cput.ac.za.domain.Prescription;

import java.time.LocalDate;

public class PrescriptionFactory {

    public static Prescription createPrescription(Long prescriptionID, Patient patient, Medication medication, String dosage, String frequency, String duration, LocalDate date,String instructions) {

        return new Prescription.Builder()
                .setPrescriptionID(prescriptionID)
                .setPatient(patient)
                .setMedication(medication)
                .setDosage(dosage)
                .setFrequency(frequency)
                .setDuration(duration)
                .setPrescriptionDate(date)
                .setInstructions(instructions)
                .build();
    }

}
