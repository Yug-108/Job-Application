package com.job.jobapp.review;

public class Mapper {

	public static ResponseDto reviewToDto(Review review) {
		ResponseDto dto = new ResponseDto();
		dto.setId(review.getId());
		dto.setComment(review.getComment());
		dto.setRating(review.getRating());
		dto.setCompany(review.getCompany());
		return dto;
	}
	
	public static Review dtoToReview(RequestDto dto) {
		Review review = new Review();
		review.setComment(dto.getComment());
		review.setRating(dto.getRating());
		return review;
	}
}
