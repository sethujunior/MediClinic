package cput.ac.za.factory;

import cput.ac.za.domain.Doctor;
import cput.ac.za.domain.User;

public class DoctorFactory {

    public static Doctor createDoctor(Long doctorID, String fullNmae, String email, String phoneNumber, User user) {

        return new Doctor.Builder()
                .setDoctorID(doctorID)
                .setFullname(fullNmae)
                .setEmail(email)
                .setPhoneNumber(phoneNumber)
                .setUser(user)
                .build();
    }
}
