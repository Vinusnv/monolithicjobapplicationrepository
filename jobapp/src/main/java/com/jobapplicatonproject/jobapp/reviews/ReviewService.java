package com.jobapplicatonproject.jobapp.reviews;

import java.util.List;

public interface ReviewService {

    public Review getReviewById(Long id);

    public List<Review> getAllReviews(Long companyid);

    public boolean  addReviews(Long companyid,Review review);

    public String updateReview(Long id, Review review);

    public String deleteReview(Long id);
}
