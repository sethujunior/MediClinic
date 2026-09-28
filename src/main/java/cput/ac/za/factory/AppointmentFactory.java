package cput.ac.za.factory;

import cput.ac.za.domain.Appointment;
import cput.ac.za.domain.Doctor;
import cput.ac.za.domain.Status;

import java.time.LocalDate;
import java.time.LocalTime;

public class AppointmentFactory {

    public static Appointment createAppointment(Long appointmentId, Doctor doctor, LocalDate date, LocalTime time, String description, Status status) {
        return new Appointment.Builder()
                .setAppointmentID(appointmentId)
                .setDoctor(doctor)
                .setDate(date)
                .setTime(time)
                .setDescription(description)
                .setStatus(status)
                .build();
    }

}
