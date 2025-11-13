package com.example.doctormanagement.service;

import com.example.doctormanagement.entity.DoctorEntity;
import com.example.doctormanagement.mapper.DoctorMapper;
import com.example.doctormanagement.model.Doctor;
import com.example.doctormanagement.repository.DoctorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class DoctorService {

    @Autowired
    private DoctorRepository doctorRepository;

    public List<Doctor> getAllDoctors() {
        return doctorRepository.findAll().stream()
                .map(DoctorMapper::toModel)
                .collect(Collectors.toList());
    }

    public void addDoctor(Doctor doctor) throws Exception {
        if (doctorRepository.existsById(doctor.getCode()))
            throw new Exception("Doctor code duplicate");
        doctorRepository.save(DoctorMapper.toEntity(doctor));
    }

    public void updateDoctor(Doctor doctor) throws Exception {
        if (!doctorRepository.existsById(doctor.getCode()))
            throw new Exception("Doctor code doesn’t exist");
        doctorRepository.save(DoctorMapper.toEntity(doctor));
    }

    public void deleteDoctor(String code) throws Exception {
        if (!doctorRepository.existsById(code))
            throw new Exception("Doctor code doesn’t exist");
        doctorRepository.deleteById(code);
    }

    public List<Doctor> searchDoctor(String keyword) {
        return doctorRepository.findByNameContainingOrSpecializationContaining(keyword, keyword)
                .stream()
                .map(DoctorMapper::toModel)
                .collect(Collectors.toList());
    }
}
