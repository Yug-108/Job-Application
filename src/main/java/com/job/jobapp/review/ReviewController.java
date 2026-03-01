package com.job.jobapp.review;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.job.jobapp.company.CompnayNotFoundException;

@RestController
@RequestMapping("/company/{companyId}")
public class ReviewController {

    private final ReviewService service;

    public ReviewController(ReviewService service) {
        this.service = service;
    }

    // CREATE REVIEW
    @PostMapping("/review")
    public ResponseEntity<ResponseDto> save(
            @PathVariable Long companyId,
            @RequestBody RequestDto request
    ) throws CompnayNotFoundException {

        ResponseDto response =
                service.postReview(companyId, Mapper.dtoToReview(request));

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    // GET SINGLE REVIEW
    @GetMapping("/review/{reviewId}")
    public ResponseEntity<ResponseDto> getReview(
            @PathVariable Long companyId,
            @PathVariable Long reviewId
    ) throws CompnayNotFoundException {

        ResponseDto response = service.getReview(reviewId, companyId);
        return response!=null? ResponseEntity.ok(response):ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
    }

    // GET ALL REVIEWS
    @GetMapping("/review")
    public ResponseEntity<List<ResponseDto>> getReviews(
            @PathVariable Long companyId
    ) throws CompnayNotFoundException {

        List<ResponseDto> reviews = service.reviews(companyId);
        return reviews!=null? ResponseEntity.ok(reviews):ResponseEntity.status(HttpStatus.BAD_REQUEST).body(reviews);
    }

    // UPDATE REVIEW
    @PutMapping("/review/{reviewId}")
    public ResponseEntity<ResponseDto> update(
            @PathVariable Long companyId,
            @PathVariable Long reviewId,
            @RequestBody RequestDto request
    ) throws ReviewNotFound, CompnayNotFoundException {

        ResponseDto response =
                service.updateReview(companyId, reviewId, Mapper.dtoToReview(request));

        return response!=null? ResponseEntity.ok(response):ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
    }
    
    @DeleteMapping("/review/{reviewId}")
    public ResponseEntity<String> delete( @PathVariable Long companyId,
            @PathVariable Long reviewId) throws ReviewNotFound, CompnayNotFoundException{
    	
    	String response = service.deleteReview(companyId, reviewId);
    	return response!=null?ResponseEntity.ok(response):ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
    }
}