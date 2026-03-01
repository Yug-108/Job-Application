package com.job.jobapp.DTO;

import org.springframework.stereotype.Component;

import com.job.jobapp.company.Company;

@Component
public class ResponseDto {

	private String id;
	private String name;
	
	
	private String description;
	
	
	private String minSalary;
	
	
	private String maxSalary;
	
	
	private String location;

	private Company company;
	
	
	
	public ResponseDto(String id, String name, String description, String minSalary, String maxSalary, String location,
			Company company) {
		super();
		this.id = id;
		this.name = name;
		this.description = description;
		this.minSalary = minSalary;
		this.maxSalary = maxSalary;
		this.location = location;
		this.company = company;
	}









	public Company getCompany() {
		return company;
	}









	public void setCompany(Company company) {
		this.company = company;
	}









	public ResponseDto() {
		super();
		// TODO Auto-generated constructor stub
	}


	






	public ResponseDto(String id, String name, String description, String minSalary, String maxSalary, String location
			) {
		super();
		this.id = id;
		this.name = name;
		this.description = description;
		this.minSalary = minSalary;
		this.maxSalary = maxSalary;
		this.location = location;
		
	}





	public String getName() {
		return name;
	}


	public void setName(String name) {
		this.name = name;
	}


	public String getDescription() {
		return description;
	}


	public void setDescription(String description) {
		this.description = description;
	}


	public String getMinSalary() {
		return minSalary;
	}


	public void setMinSalary(String minSalary) {
		this.minSalary = minSalary;
	}


	public String getMaxSalary() {
		return maxSalary;
	}


	public void setMaxSalary(String maxSalary) {
		this.maxSalary = maxSalary;
	}


	public String getLocation() {
		return location;
	}


	public void setLocation(String location) {
		this.location = location;
	}


	public String getId() {
		return id;
	}


	public void setId(String id) {
		this.id = id;
	}
	
	
}


