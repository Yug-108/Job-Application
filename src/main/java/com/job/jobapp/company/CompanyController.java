package com.job.jobapp.company;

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
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/company")
public class CompanyController {
	
	@Autowired
	private CompanyService service;

	@PostMapping
	public ResponseEntity<ResponseDto> save(@Valid @RequestBody RequestDto dto){
		return ResponseEntity.status(HttpStatus.CREATED).body( service.saveCompany(Mapper.dtoToCompany(dto)));
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<ResponseDto> getCompany(@PathVariable Long id) throws CompnayNotFoundException{
		return ResponseEntity.ok(service.getSingleCompany(id));
	}
	
	@GetMapping
	public ResponseEntity<List<ResponseDto>> getCompanies(){
		return ResponseEntity.ok(service.getCompanies());
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<ResponseDto> updateCompany(@PathVariable("id") Long id, @RequestBody RequestDto company) throws CompnayNotFoundException{
		return ResponseEntity.ok(service.updateCompany(id, Mapper.dtoToCompany(company)));
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<String> delete(@PathVariable Long id) throws CompnayNotFoundException{
		return ResponseEntity.ok(service.deleteCompany(id));
	}
}
