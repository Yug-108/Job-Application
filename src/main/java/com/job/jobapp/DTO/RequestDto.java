package com.job.jobapp.DTO;

import org.springframework.stereotype.Component;

import com.job.jobapp.company.Company;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;


@Component
public class RequestDto {

	@NotBlank(message = "Name should not be blank")
	private String name;

	@NotBlank(message = "Description should not be blank")
	private String description;

	@NotBlank(message = "Min salary should not be blank")
	private String minSalary;

	@NotBlank(message = "Max salary should not be blank")
	private String maxSalary;

	@NotBlank(message = "Location should not be blank")
	private String location;

	
	private Company company;

	public RequestDto(@NotBlank(message = "Name should not be blank") String name,
			@NotBlank(message = "Description should not be blank") String description,
			@NotBlank(message = "Min salary should not be blank") String minSalary,
			@NotBlank(message = "Max salary should not be blank") String maxSalary,
			@NotBlank(message = "Location should not be blank") String location
			) {
		super();
		this.name = name;
		this.description = description;
		this.minSalary = minSalary;
		this.maxSalary = maxSalary;
		this.location = location;
	
	}

	

	public RequestDto() {
		super();
		// TODO Auto-generated constructor stub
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



	public RequestDto(@NotBlank(message = "Name should not be blank") String name,
			@NotBlank(message = "Description should not be blank") String description,
			@NotBlank(message = "Min salary should not be blank") String minSalary,
			@NotBlank(message = "Max salary should not be blank") String maxSalary,
			@NotBlank(message = "Location should not be blank") String location,
			@NotBlank(message = "Company should not be blank") Company company) {
		super();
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
	
	
}
