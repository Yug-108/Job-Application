package com.job.jobapp.company;

public class Mapper {

	public static ResponseDto companyToDto(Company company) {
		ResponseDto responseDto = new ResponseDto();
		responseDto.setCompanyName(company.getCompanyName());
		responseDto.setDescription(company.getDescription());
		responseDto.setId(company.getId());
		responseDto.setJob(company.getJob());
		responseDto.setReview(company.getReview());
		return responseDto;
	}
	
	public static Company dtoToCompany(RequestDto dto) {
		Company company = new Company();
		company.setCompanyName(dto.getCompanyName());
		company.setDescription(dto.getDescription());
		return company;
	}
}
