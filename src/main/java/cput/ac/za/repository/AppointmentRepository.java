package cput.ac.za.repository;

import cput.ac.za.domain.Appointment;
import cput.ac.za.domain.Doctor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Repository
public interface AppointmentRepository extends JpaRepository<Appointment, Long> {

    boolean existsByDoctorAndDateAndTime(Doctor doctor, LocalDate date, LocalTime time);
    List<Appointment> findByPatient_patientID(Long aLong);
    List<Appointment> findByDoctor_doctorID(Long aLong);

}
