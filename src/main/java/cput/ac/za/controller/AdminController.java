package cput.ac.za.controller;


import cput.ac.za.domain.Admin;
import cput.ac.za.service.IAdmin;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin")
public class AdminController {

    private IAdmin adminservice;

    public AdminController(IAdmin adminservice) {
        this.adminservice = adminservice;
    }

    @PostMapping("/create")
    public Admin create(@RequestBody Admin admin) {
        return  adminservice.create(admin);
    }

    @GetMapping("/read/{id}")
    public Admin read(@PathVariable Long id) {
        return adminservice.read(id);
    }

    @PutMapping("/update")
    public Admin update(@RequestBody Admin admin) {
        return adminservice.update(admin);
    }

    @DeleteMapping("/delete/{id}")
    public void delete(@PathVariable Long id) {
        adminservice.delete(id);
    }

    @GetMapping("/all")
    public List<Admin> getAll() {
        return adminservice.getAll();
    }
}
