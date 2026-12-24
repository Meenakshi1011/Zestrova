package com.zestrova.favorite.entity;

import com.zestrova.common.entity.BaseEntity;
import com.zestrova.restaurant.entity.Restaurant;
import com.zestrova.user.entity.User;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(
        name = "favorites",
        uniqueConstraints = {
                @UniqueConstraint(
                        name = "uk_favorite_user_restaurant",
                        columnNames = {"user_id", "restaurant_id"}
                )
        }
)
@Getter
@Setter
@NoArgsConstructor
public class Favorite extends BaseEntity {

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "restaurant_id", nullable = false)
    private Restaurant restaurant;
}