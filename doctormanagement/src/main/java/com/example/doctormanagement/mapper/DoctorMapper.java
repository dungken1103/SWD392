package com.example.doctormanagement.mapper;

import com.example.doctormanagement.entity.DoctorEntity;
import com.example.doctormanagement.model.Doctor;

public class DoctorMapper {
    public static DoctorEntity toEntity(Doctor doctor) {
        return new DoctorEntity(
                doctor.getCode(),
                doctor.getName(),
                doctor.getSpecialization(),
                doctor.getAvailability()
        );
    }

    public static Doctor toModel(DoctorEntity entity) {
        return new Doctor(
                entity.getCode(),
                entity.getName(),
                entity.getSpecialization(),
                entity.getAvailability()
        );
    }
}
