package com.job.jobapp.company;

import jakarta.validation.constraints.NotBlank;

public class RequestDto {

	@NotBlank(message = "Company name should not be blank")
	private String companyName;
	
	@NotBlank(message = "description should not be blank")
	private String description;

	public RequestDto(@NotBlank(message = "Company name should not be blank") String companyName,
			@NotBlank(message = "description should not be blank") String description) {
		super();
		this.companyName = companyName;
		this.description = description;
	}

	public RequestDto() {
		super();
		// TODO Auto-generated constructor stub
	}

	public String getCompanyName() {
		return companyName;
	}

	public void setCompanyName(String companyName) {
		this.companyName = companyName;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}
	
	
}
