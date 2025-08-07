package com.klef.repository;

import com.klef.model.Review;
import com.klef.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.time.LocalDateTime;

@Repository
public interface ReviewRepository extends JpaRepository<Review, Long> {
    List<Review> findByDoctor(User doctor);
    List<Review> findByPatient(User patient);
    List<Review> findByDoctorOrderByCreatedAtDesc(User doctor);
    
    // Additional useful queries
    List<Review> findByDoctorAndRatingGreaterThanEqual(User doctor, double rating);
    List<Review> findByDoctorAndCreatedAtBetween(User doctor, LocalDateTime startDate, LocalDateTime endDate);
    double findAverageRatingByDoctor(User doctor);
} 