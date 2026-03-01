package com.job.jobapp.DTO;

import org.springframework.stereotype.Component;

import com.job.jobapp.Entity.Job;

@Component
public class Mapper {

	public static Job dtoToJob(RequestDto dto) {
		
		Job job = new Job();
		job.setName(dto.getName());
		job.setDescription(dto.getDescription());
		job.setLocation(dto.getLocation());
		job.setMinSalary(dto.getMinSalary());
		job.setMaxSalary(dto.getMaxSalary());
		job.setCompany(dto.getCompany());
		return job;
	}
	
	public static ResponseDto jobToDto(Job job) {
		ResponseDto responseDto = new ResponseDto();
		responseDto.setName(job.getName());
		responseDto.setId(job.getId().toString());
		responseDto.setDescription(job.getDescription());
		responseDto.setLocation(job.getLocation());
		responseDto.setMaxSalary(job.getMaxSalary());
		responseDto.setMinSalary(job.getMinSalary());
		responseDto.setCompany(job.getCompany());
		return responseDto;
	}

}
