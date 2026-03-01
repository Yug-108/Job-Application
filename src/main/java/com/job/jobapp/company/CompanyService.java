package com.job.jobapp.company;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.job.jobapp.Entity.Job;
import com.job.jobapp.Repo.JobRepo;
import com.job.jobapp.review.ReviewRepo;

import jakarta.transaction.Transactional;

@Service
public class CompanyService {
	
	@Autowired
	private CompanyRepo repo;
	@Autowired
	private JobRepo jobRepo;
	@Autowired
	private ReviewRepo reviewRepo;
	public ResponseDto saveCompany(Company company) {
		return Mapper.companyToDto( repo.save(company));
	}
	
	public ResponseDto getSingleCompany(Long id) throws CompnayNotFoundException {
		Company company = repo.findById(id).orElse(null);
		
		if(company==null) {
			throw new CompnayNotFoundException("Company not found with id: "+id);
		}
		return Mapper.companyToDto(company);
		
	}
	
	public List<ResponseDto> getCompanies() {
		List<Company> companies = repo.findAll();
		return companies.stream().map(m->Mapper.companyToDto(m)).toList();
	}
	
	public ResponseDto updateCompany(Long id, Company company) throws CompnayNotFoundException {
		Company updateCompany = repo.findById(id).orElse(null);
		if(updateCompany == null) {
			throw new CompnayNotFoundException("Company not found with id: "+id);
		}
		//List<Job> allJobs = jobRepo.findAll();
		//allJobs.stream().filter(j->j.getCompany().getId().equals(id)).toList();
		updateCompany.setCompanyName(company.getCompanyName());
		updateCompany.setDescription(company.getDescription());
		//updateCompany.setJob( allJobs.stream().filter(j->j.getCompany().getId().equals(id)).toList());
		
		//updateCompany.setJob(company.getJob());
		return Mapper.companyToDto( repo.save(updateCompany));
	}
	
	@Transactional
	public String deleteCompany(Long id) throws CompnayNotFoundException {
		Company company = repo.findById(id).orElse(null);
		
		if(company == null) {
			throw new CompnayNotFoundException("Company not found with id: "+id);
		}
		company.setJob(null);
		company.setReview(null);
		updateCompany(id,company );
		jobRepo.saveAll( jobRepo.findByCompanyId(id).stream().peek(j->j.setCompany(null)).collect(Collectors.toList()));
		reviewRepo.saveAll(reviewRepo.findByCompanyId(id).stream().peek(r->r.setCompany(null)).collect(Collectors.toList()));
		repo.deleteById(id);
		return "Company Deleted Successfully";
	}
	
	
}
