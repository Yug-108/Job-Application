package com.job.jobapp.company;

import jakarta.persistence.GenerationType;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.job.jobapp.Entity.Job;
import com.job.jobapp.review.Review;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

@Entity
public class Company {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Column(unique=true)
	private String companyName;
	
	private String description;
	
	@JsonIgnore
	@OneToMany(mappedBy = "company")
	private List<Job> job;

	@JsonIgnore
	@OneToMany(mappedBy = "company")
	private List<Review> review;
	
	public List<Job> getJob() {
		return job;
	}

	public void setJob(List<Job> job) {
		this.job = job;
	}

	public Company(Long id, String companyName, String description) {
		super();
		this.id = id;
		this.companyName = companyName;
		this.description = description;
	}

	public Company() {
		super();
		// TODO Auto-generated constructor stub
	}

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

	public Company(Long id, String companyName, String description, List<Job> job) {
		super();
		this.id = id;
		this.companyName = companyName;
		this.description = description;
		this.job = job;
	}

	public List<Review> getReview() {
		return review;
	}

	public void setReview(List<Review> review) {
		this.review = review;
	}

	public Company(Long id, String companyName, String description, List<Job> job, List<Review> review) {
		super();
		this.id = id;
		this.companyName = companyName;
		this.description = description;
		this.job = job;
		this.review = review;
	}
	
	
	
}
