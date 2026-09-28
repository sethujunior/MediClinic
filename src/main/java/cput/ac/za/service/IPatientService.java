package cput.ac.za.service;

import cput.ac.za.domain.Patient;

import java.util.List;

public interface IPatientService extends IService<Patient,Long>{

    Patient findByUserID(Long userID);
    List<Patient> findDistinctByAppointments_Doctor_DoctorID(Long doctorID);

}
