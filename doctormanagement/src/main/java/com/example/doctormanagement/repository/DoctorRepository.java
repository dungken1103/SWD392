package com.example.doctormanagement.repository;

import com.example.doctormanagement.entity.DoctorEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DoctorRepository extends JpaRepository<DoctorEntity, String> {
    List<DoctorEntity> findByNameContainingOrSpecializationContaining(String name, String specialization);
}
