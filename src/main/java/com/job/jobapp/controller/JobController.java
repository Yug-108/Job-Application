package com.job.jobapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.job.jobapp.DTO.Mapper;
import com.job.jobapp.DTO.RequestDto;
import com.job.jobapp.DTO.ResponseDto;
import com.job.jobapp.Entity.Job;
import com.job.jobapp.company.CompnayNotFoundException;
import com.job.jobapp.exception.JobNotFoundException;
import com.job.jobapp.service.JobService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/jobs")
public class JobController {
	
	@Autowired
	private JobService service;
	
	@PostMapping
	public ResponseEntity<ResponseDto> save(@Valid @RequestBody RequestDto job) throws CompnayNotFoundException{
		return ResponseEntity.ok(service.saveJob(Mapper.dtoToJob(job)));
	}
	
	@GetMapping
	public ResponseEntity<List<ResponseDto>> getAll(){
		return ResponseEntity.ok(service.getJobs());
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<ResponseDto> getJob(@PathVariable Long id) throws JobNotFoundException, CompnayNotFoundException{
		return ResponseEntity.ok(service.getJob(id));
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<?> update(@PathVariable Long id,@Valid @RequestBody RequestDto job) throws JobNotFoundException{
		ResponseDto updatedJob = service.updateJob(id, Mapper.dtoToJob(job));
		if(updatedJob == null) {
			return  ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
		}
		return ResponseEntity.ok(updatedJob);
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<String> delete(@PathVariable Long id) throws JobNotFoundException{
		return ResponseEntity.ok(service.deleteJob(id));
	}
	
}
