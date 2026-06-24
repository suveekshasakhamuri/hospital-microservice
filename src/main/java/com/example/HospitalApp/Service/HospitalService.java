package com.example.HospitalApp.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.HospitalApp.DTO.HospitalDTO;
import com.example.HospitalApp.Entity.HospitalEntity;
import com.example.HospitalApp.Repository.HospitalRepository;

@Service
public class HospitalService {
	
	@Autowired
	HospitalRepository hospitalRepo;
	
	public HospitalEntity createHospital(HospitalEntity hospitalDetails)
	{
		return hospitalRepo.save(hospitalDetails);
	}
	
	public List<HospitalEntity> readAllHospitals(){
		return hospitalRepo.findAll();
	}
	
	public HospitalDTO readParticularHospital(int id) {
		HospitalEntity hospitalInfo = hospitalRepo.findById(id).orElse(null);
		
		HospitalDTO dto=new HospitalDTO();
		dto.setHospitalID(hospitalInfo.getHospitalID());
		dto.setHospitalName(hospitalInfo.getHospitalName());
		dto.setHospitalLocation(hospitalInfo.getHospitalLocation());
		
		return dto;
	}
	
	public void deleteParticularHospital(int id) {
		hospitalRepo.deleteById(id);
	}
	

}
