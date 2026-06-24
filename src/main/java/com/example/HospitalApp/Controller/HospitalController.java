package com.example.HospitalApp.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.HospitalApp.DTO.HospitalDTO;
import com.example.HospitalApp.Entity.HospitalEntity;
import com.example.HospitalApp.Service.HospitalService;

@RestController
@RequestMapping("/hospital")
public class HospitalController {
	@Autowired
	HospitalService hospitalService;
	
	@PostMapping("/create")
	public String createHospital(@RequestBody HospitalEntity hospitalDetails)
	{
		hospitalService.createHospital(hospitalDetails);
		return "Hospital record created successfully";
	}
	
	@GetMapping("/all")
	public List<HospitalEntity> readAllHospitals()
	{
		return hospitalService.readAllHospitals();
	}
	
	@GetMapping("/id/{id}")
	public HospitalDTO readParticularHospital(@PathVariable int id)
	{
		return hospitalService.readParticularHospital(id);
	}
	
	@DeleteMapping("/delete/{id}")
	public String deleteParticularHospital(@PathVariable int id)
	{
		hospitalService.deleteParticularHospital(id);
		return "Hospital record deleted successfully";
	}

}
