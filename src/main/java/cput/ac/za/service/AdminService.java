package cput.ac.za.service;

import cput.ac.za.domain.Admin;
import cput.ac.za.repository.AdminRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AdminService implements IAdmin{

    public AdminRepository adminRepository;

    public AdminService(AdminRepository adminRepository) {
        this.adminRepository = adminRepository;
    }

    @Override
    public Admin create(Admin admin) {
        return adminRepository.save(admin);
    }

    @Override
    public Admin read(Long aLong) {
        return adminRepository.findById(aLong).orElse(null);
    }

    @Override
    public Admin update(Admin admin) {
        return adminRepository.save(admin);
    }

    @Override
    public boolean delete(Long aLong) {
        adminRepository.deleteById(aLong);
        return true;
    }

    @Override
    public List<Admin> getAll() {
        return adminRepository.findAll();
    }
}
