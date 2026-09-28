package cput.ac.za.service;
import cput.ac.za.domain.Doctor;

public interface IDoctorService extends IService<Doctor,Long> {

    Doctor findByUserID(Long userID);
}
