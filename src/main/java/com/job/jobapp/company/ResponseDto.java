package com.job.jobapp.company;

import java.util.List;

import com.job.jobapp.Entity.Job;
import com.job.jobapp.review.Review;

public class ResponseDto {

	private Long id;
	private String companyName;
	
	private String description;
	private List<Job> job;
	private List<Review> review;
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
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
	public List<Job> getJob() {
		return job;
	}
	public void setJob(List<Job> job) {
		this.job = job;
	}
	public ResponseDto(Long id, String companyName, String description, List<Job> job) {
		super();
		this.id = id;
		this.companyName = companyName;
		this.description = description;
		this.job = job;
	}
	public ResponseDto() {
		super();
		// TODO Auto-generated constructor stub
	}
	public List<Review> getReview() {
		return review;
	}
	public void setReview(List<Review> review) {
		this.review = review;
	}
	public ResponseDto(Long id, String companyName, String description, List<Job> job, List<Review> review) {
		super();
		this.id = id;
		this.companyName = companyName;
		this.description = description;
		this.job = job;
		this.review = review;
	}
	
	
}
