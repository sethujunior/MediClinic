package cput.ac.za.factory;

import cput.ac.za.domain.Medication;

public class MedicationFactory {

    public static Medication createMedication(String medicationName, String descrption, Integer quantity) {
        return new Medication.Builder()
                .setMedicationName(medicationName)
                .setDescription(descrption)
                .setQuantity(quantity)
                .build();
    }
}
