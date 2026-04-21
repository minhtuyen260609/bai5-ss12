package com.example.bai5ss12.services;

import com.example.bai5ss12.models.Doctor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class DoctorService {

    private final List<Doctor> doctors = new ArrayList<>();

    public List<Doctor> findAll() {
        return doctors;
    }

    public void add(Doctor d) {
        doctors.add(d);
    }

    public Doctor findById(String id) {
        return doctors.stream().filter(d -> d.getId().equals(id)).findFirst().orElse(null);
    }

    public void update(Doctor doctor) {
        Doctor old = findById(doctor.getId());
        if (old != null) {
            doctors.remove(old);
            doctors.add(doctor);
        }
    }

    public Doctor findByPhone(String phone) {
        return doctors.stream().filter(d -> d.getPhone().equals(phone)).findFirst().orElse(null);
    }
}
