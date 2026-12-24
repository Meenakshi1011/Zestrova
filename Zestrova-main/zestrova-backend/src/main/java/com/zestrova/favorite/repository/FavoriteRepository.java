package com.zestrova.favorite.repository;

import com.zestrova.favorite.entity.Favorite;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface FavoriteRepository extends JpaRepository<Favorite, UUID> {

    List<Favorite> findByUserIdOrderByCreatedAtDesc(UUID userId);

    Optional<Favorite> findByUserIdAndRestaurantId(
            UUID userId,
            UUID restaurantId
    );

    boolean existsByUserIdAndRestaurantId(
            UUID userId,
            UUID restaurantId
    );
}