package com.zestrova.review.repository;

import com.zestrova.review.entity.Review;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface ReviewRepository extends JpaRepository<Review, UUID> {

    List<Review> findByRestaurantIdOrderByCreatedAtDesc(
            UUID restaurantId
    );

    Optional<Review> findByCustomerIdAndRestaurantId(
            UUID customerId,
            UUID restaurantId
    );

    @Query("""
            SELECT AVG(r.rating)
            FROM Review r
            WHERE r.restaurant.id = :restaurantId
            """)
    Double findAverageRatingByRestaurantId(
            @Param("restaurantId") UUID restaurantId
    );
}