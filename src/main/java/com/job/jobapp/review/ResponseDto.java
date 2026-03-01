package com.job.jobapp.review;

import com.job.jobapp.company.Company;

public class ResponseDto {

	private Long id;
	
	private String comment;
	
	private String rating;
	
	private Company company;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getComment() {
		return comment;
	}

	public void setComment(String comment) {
		this.comment = comment;
	}

	public String getRating() {
		return rating;
	}

	public void setRating(String rating) {
		this.rating = rating;
	}

	public Company getCompany() {
		return company;
	}

	public void setCompany(Company company) {
		this.company = company;
	}

	public ResponseDto(Long id, String comment, String rating, Company company) {
		super();
		this.id = id;
		this.comment = comment;
		this.rating = rating;
		this.company = company;
	}

	public ResponseDto() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	
}
