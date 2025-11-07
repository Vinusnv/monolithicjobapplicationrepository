package com.jobapplicatonproject.jobapp.reviews;


import com.jobapplicatonproject.jobapp.companies.Company;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/review/{companyid}")
public class ReviewController {

    @Autowired
    private ReviewService reviewService;

    @GetMapping("/getAllReviews")
    public ResponseEntity<List<Review>> getAllReviews(@PathVariable Long companyid){
        return new ResponseEntity<>(reviewService.getAllReviews(companyid), HttpStatus.OK);
    }

    @PostMapping("/addReviews")
    public ResponseEntity<String> addReviews(@PathVariable Long companyid, @RequestBody Review review) {

        boolean isReviewSaved = reviewService.addReviews(companyid, review);
        if (isReviewSaved) {
            return new ResponseEntity<>("Review added successfully", HttpStatus.CREATED);
        } else {
            return new ResponseEntity<>("Review not added successfully", HttpStatus.NOT_FOUND);
        }

    }

    @GetMapping("/reviewById/{id}")
    public ResponseEntity<Review> getReviewById(@PathVariable Long id) {

        Review review = reviewService.getReviewById(id);

        if (review != null) {
            return new ResponseEntity<>(review, HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);

    }

@PutMapping("reviewUpdate/{id}")
    public ResponseEntity<String> updateReview(@PathVariable Long id,@RequestBody Review review){

     reviewService.updateReview(id, review);

     return new ResponseEntity<>("Review updated succesfully",HttpStatus.OK);

}

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteCompany(@PathVariable Long id) {
        String result = reviewService.deleteReview(id);
        if (result.contains("not found")) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(result);
        }
        return ResponseEntity.ok(result);

    }


}
