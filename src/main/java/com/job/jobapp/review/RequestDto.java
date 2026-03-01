package com.job.jobapp.review;

import jakarta.validation.constraints.NotBlank;

public class RequestDto {

	@NotBlank(message = "Comment should not be blank")
	private String comment;
	@NotBlank(message = "Rating should not be blank")
	private String rating;
	public String getComment() {
		return comment;
	}
	public void setComment(String comment) {
		this.comment = comment;
	}
	public String getRating() {
		return rating;
	}
	public void setRating(String rating) {
		this.rating = rating;
	}
	public RequestDto(@NotBlank(message = "Comment should not be blank") String comment,
			@NotBlank(message = "Rating should not be blank") String rating) {
		super();
		this.comment = comment;
		this.rating = rating;
	}
	public RequestDto() {
		super();
		// TODO Auto-generated constructor stub
	}

	
	
	
}
