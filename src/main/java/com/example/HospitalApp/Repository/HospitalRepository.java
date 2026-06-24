package com.example.HospitalApp.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.HospitalApp.Entity.HospitalEntity;

@Repository
public interface HospitalRepository extends JpaRepository<HospitalEntity,Integer>{

}
