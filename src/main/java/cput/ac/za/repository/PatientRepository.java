package cput.ac.za.repository;

import cput.ac.za.domain.Patient;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PatientRepository extends JpaRepository<Patient, Long> {

    Optional<Patient> findByUser_UserID(Long userID);
    List<Patient> findDistinctByAppointments_Doctor_DoctorID(Long doctorID);

}
