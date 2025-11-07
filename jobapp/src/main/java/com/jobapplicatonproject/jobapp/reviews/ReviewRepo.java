package com.jobapplicatonproject.jobapp.reviews;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;


@Repository
public interface ReviewRepo extends JpaRepository<Review,Long> {

   public  List<Review> findByCompanyId(Long companyid);
}
