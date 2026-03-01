package com.job.jobapp.review;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.job.jobapp.company.Company;
import com.job.jobapp.company.CompanyRepo;
import com.job.jobapp.company.CompnayNotFoundException;

@Service
public class ReviewService {

	@Autowired
	private ReviewRepo repo;
	
	@Autowired
	private CompanyRepo companyRepo;
	
	public ResponseDto postReview(Long id ,Review review) throws CompnayNotFoundException {
		Company com = companyRepo.findById(id).orElseThrow(()->new CompnayNotFoundException("Company not found with id: "+id));
		review.setCompany(com);
		return Mapper.reviewToDto( repo.save(review));
	}
	
	public ResponseDto getReview(Long reviewId, Long companyId) throws CompnayNotFoundException{
		companyRepo.findById(companyId).orElseThrow(()->new CompnayNotFoundException("Company not found with id: "+companyId));
		List<Review> reviews = repo.findAll();
		List<Review> review =reviews.stream().filter(f->f.getCompany().getId().equals(companyId)).filter(f->f.getId().equals(reviewId)).toList();
		if(review.size()>0) {
			return Mapper.reviewToDto(review.get(0));
		}
		else {
			return null;
		}
		
	}
	
	public List<ResponseDto> reviews(Long companyId) throws CompnayNotFoundException{
		companyRepo.findById(companyId).orElseThrow(()->new CompnayNotFoundException("Company not found with id: "+companyId));
		List<Review> reviews = repo.findAll();
		List<Review> review =reviews.stream().filter(f->f.getCompany().getId().equals(companyId)).toList();
		if(review.size()>0) {
			return review.stream().map(m->Mapper.reviewToDto(m)).toList();
		}
		else {
			return null;
		}
	}
	
	public ResponseDto updateReview(Long companyId, Long reviewId, Review review) throws ReviewNotFound, CompnayNotFoundException {
		companyRepo.findById(companyId).orElseThrow(()->new CompnayNotFoundException("Company not found with id: "+companyId));
		Review update =repo.findById(reviewId).orElseThrow(()->new ReviewNotFound("Review not Found with id: "+reviewId));
		if(update.getCompany().getId().equals(companyId)) {
			update.setComment(review.getComment());
			update.setRating(review.getRating());
			return Mapper.reviewToDto( repo.save(update));
		}
		else {
			return null;
		}
	}
	
	public String deleteReview(Long companyId, Long reviewId) throws ReviewNotFound, CompnayNotFoundException {
		companyRepo.findById(companyId).orElseThrow(()->new CompnayNotFoundException("Company not found with id: "+companyId));
		Review review =repo.findById(reviewId).orElseThrow(()->new ReviewNotFound("Review not Found with id: "+reviewId));
		if(review.getCompany().getId().equals(companyId)) {
			
			repo.deleteById(reviewId);
			return "Review Deleted Successfully";
		}
		else {
			return "Review not deleted";
		}
	}
}
