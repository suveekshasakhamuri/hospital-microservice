package com.example.HospitalApp.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;

@Entity
public class HospitalEntity {
	@Id
	private int hospitalID;
	
	@NotBlank
	private String hospitalName;
	
	@NotBlank
	String hospitalLocation;
	public HospitalEntity(int hospitalID, String hospitalName, String hospitalLocation) {
		super();
		this.hospitalID = hospitalID;
		this.hospitalName = hospitalName;
		this.hospitalLocation = hospitalLocation;
	}
	public HospitalEntity() {
		super();
		// TODO Auto-generated constructor stub
	}
	public int getHospitalID() {
		return hospitalID;
	}
	public void setHospitalID(int hospitalID) {
		this.hospitalID = hospitalID;
	}
	public String getHospitalName() {
		return hospitalName;
	}
	public void setHospitalName(String hospitalName) {
		this.hospitalName = hospitalName;
	}
	public String getHospitalLocation() {
		return hospitalLocation;
	}
	public void setHospitalLocation(String hospitalLocation) {
		this.hospitalLocation = hospitalLocation;
	}
	
	

}
