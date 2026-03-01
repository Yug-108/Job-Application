package com.job.jobapp.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.job.jobapp.DTO.Mapper;
import com.job.jobapp.DTO.ResponseDto;
import com.job.jobapp.Entity.Job;
import com.job.jobapp.Repo.JobRepo;
import com.job.jobapp.company.Company;
import com.job.jobapp.company.CompanyRepo;
import com.job.jobapp.company.CompnayNotFoundException;
import com.job.jobapp.exception.JobNotFoundException;

@Service
public class JobService {

	@Autowired
	private JobRepo repo;	
	
	@Autowired
	private CompanyRepo companyRepo;
	
	
	public ResponseDto saveJob(Job job) throws CompnayNotFoundException {
			job.setCompany( companyRepo.findById(job.getCompany().getId()).orElseThrow(() -> new CompnayNotFoundException("Company can not be found with id: "+job.getCompany().getId())));
			return Mapper.jobToDto( repo.save(job));
		
		
	}
	
	public List<ResponseDto> getJobs(){
		List<Job>  jobs = repo.findAll();	
		return jobs.stream().map(m-> Mapper.jobToDto(m)).toList();
	}
	
	public ResponseDto getJob(Long id) throws JobNotFoundException, CompnayNotFoundException {
		Job job = repo.findById(id).orElse(null);
		if(job==null) {
			throw new JobNotFoundException("Job not found with id: "+id);
		}
		return Mapper.jobToDto(job);
	}
	
	public ResponseDto updateJob(Long id, Job job) throws JobNotFoundException {
		Optional<Job> opupdateJob = repo.findById(id);
		if(opupdateJob.isPresent()) {
			Job updateJob =  opupdateJob.get();
			updateJob.setName(job.getName());
			updateJob.setDescription(job.getDescription());
			updateJob.setMaxSalary(job.getMaxSalary());
			updateJob.setMinSalary(job.getMaxSalary());
			updateJob.setLocation(job.getLocation());
			updateJob.setCompany(job.getCompany());
			return Mapper.jobToDto(repo.save(updateJob)) ;
		}
		else {
			throw new JobNotFoundException("Job not found with id: "+id);
		}
	}
	
	public String deleteJob(Long id) throws JobNotFoundException {
		Job job = repo.findById(id).orElse(null);
		if(job==null) {
			throw new JobNotFoundException("Job not found with id: "+id);
		}
		repo.deleteById(id);
		return "Job deleted successfully with id: "+id;
	}
	
}
