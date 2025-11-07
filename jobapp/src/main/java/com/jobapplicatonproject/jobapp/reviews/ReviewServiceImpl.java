package com.jobapplicatonproject.jobapp.reviews;


import com.jobapplicatonproject.jobapp.companies.Company;
import com.jobapplicatonproject.jobapp.companies.CompanyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ReviewServiceImpl implements ReviewService{

    @Autowired
    private ReviewRepo reviewRepo;

    @Autowired
    private CompanyService companyService;

    @Override
    public Review getReviewById(Long id) {

        Review result = reviewRepo.findById(id).orElse(null);
    return result;

    }

    @Override
    public List<Review> getAllReviews(Long companyid) {

        List<Review>  reviews = reviewRepo.findByCompanyId(companyid);
        return reviews;
    }

    @Override
    public boolean addReviews(Long companyid, Review review) {

        Company company= companyService.getCompanyById(companyid);
        if(company!=null){
            review.setCompany(company);
            reviewRepo.save(review);
            return true;
        }
        else {
            return false;
        }
    }

    @Override
    public String updateReview(Long id, Review review) {
        Optional<Review> review1 = reviewRepo.findById(id);
        if (review1.isPresent()) {
            Review review2 = review1.get();
            review2.setTitle(review.getTitle());
            review2.setDescription(review.getDescription());
            review2.setRating(review.getRating());
            reviewRepo.save(review2);
            return "Review details updated successfully: " + review2;
        }
        return "No Review Found for this Company";
    }

    @Override
    public String deleteReview(Long id) {
            if (!reviewRepo.existsById(id)) {
                return "Review not found";
            }

            try {
                reviewRepo.deleteById(id);
                return "Review deleted successfully";
            } catch (DataIntegrityViolationException ex) {
                return "Cannot delete Review because it has associated company";
            } catch (Exception ex) {
                return "Error deleting Review";
            }
        }
    }

