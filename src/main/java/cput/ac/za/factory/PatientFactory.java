package cput.ac.za.factory;

import cput.ac.za.domain.Patient;
import cput.ac.za.domain.User;

public class PatientFactory {

    public static Patient createPatient(Long patientID, String fullname, String email, String phoneNumber, User user) {

        return new Patient.Builder()
                .setPatientID(patientID)
                .setFullname(fullname)
                .setEmail(email)
                .setPhoneNumber(phoneNumber)
                .setUser(user)
                .build();
    }
}
