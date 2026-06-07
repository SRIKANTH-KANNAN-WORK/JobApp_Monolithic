package com.JobApp.firstJobApp.review.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.JobApp.firstJobApp.company.Company;
import com.JobApp.firstJobApp.company.CompanyService;
import com.JobApp.firstJobApp.review.Review;
import com.JobApp.firstJobApp.review.ReviewRepository;
import com.JobApp.firstJobApp.review.ReviewService;

@Service
public class ReviewServiceImpl implements ReviewService{
	
	private ReviewRepository rrp;
	private CompanyService companyService;
	
	public ReviewServiceImpl(ReviewRepository rrp,CompanyService companyService) {
		this.rrp = rrp;
		this.companyService=companyService;
	}

	@Override
	public List<Review> getAllReviews(Long companyId) {
		// TODO Auto-generated method stub
		List<Review> reviews =rrp.findByCompanyId(companyId);
		return reviews;
	}

	@Override
	public boolean addReview(Long companyId, Review review) {
		// TODO Auto-generated method stub
		Company company=companyService.getCompanyById(companyId);
		if(company!=null) {
			review.setCompany(company);
			rrp.save(review);
			return true;
		}else {
			return false;
		}
		
	}

	@Override
	public Review getReview(Long companyId, Long reviewId) {
		// TODO Auto-generated method stub
		List<Review> reviews=rrp.findByCompanyId(companyId);
		return reviews.stream()
				.filter(review -> review.getId().equals(reviewId))
				.findFirst()
				.orElse(null);
	}

	@Override
	public boolean updateReview(Long companyId, Long reviewId, Review updatedReview) {
		// TODO Auto-generated method stub
		if(companyService.getCompanyById(companyId)!= null) {
			updatedReview.setCompany(companyService.getCompanyById(companyId));
			updatedReview.setId(reviewId);
			rrp.save(updatedReview);
			return true;
		}else {
			return false;
		}
		
	}

	@Override
	public boolean deleteReview(Long companyId, Long reviewId) {
		// TODO Auto-generated method stub
		if(companyService.getCompanyById(companyId)!=null && rrp.existsById(reviewId)) {
			Review review=rrp.findById(reviewId).orElse(null);
			Company company=review.getCompany();
			company.getReviews().remove(review);
			review.setCompany(null);
			companyService.updateCompany(company, companyId);
			rrp.deleteById(reviewId);
			return true;
		}else {
			return false;
		}
	}
	
	
}
