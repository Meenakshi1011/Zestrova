package com.zestrova.admin.service.impl;

import com.zestrova.admin.dto.AdminRestaurantResponse;
import com.zestrova.admin.dto.AdminUserResponse;
import com.zestrova.admin.dto.UpdateRestaurantStatusRequest;
import com.zestrova.admin.dto.UpdateUserStatusRequest;
import com.zestrova.admin.service.AdminService;
import com.zestrova.restaurant.entity.Restaurant;
import com.zestrova.restaurant.repository.RestaurantRepository;
import com.zestrova.user.entity.User;
import com.zestrova.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class AdminServiceImpl implements AdminService {

    private final UserRepository userRepository;
    private final RestaurantRepository restaurantRepository;

    @Override
    @Transactional(readOnly = true)
    public List<AdminUserResponse> getAllUsers() {

        return userRepository.findAll()
                .stream()
                .map(this::mapUser)
                .toList();
    }

    @Override
    @Transactional
    public AdminUserResponse updateUserStatus(
            UUID userId,
            UpdateUserStatusRequest request) {

        User user = userRepository.findById(userId)
                .orElseThrow(() ->
                        new RuntimeException("User not found"));

        user.setStatus(request.getStatus());

        return mapUser(
                userRepository.save(user)
        );
    }

    @Override
    @Transactional(readOnly = true)
    public List<AdminRestaurantResponse> getAllRestaurants() {

        return restaurantRepository.findAll()
                .stream()
                .map(this::mapRestaurant)
                .toList();
    }

    @Override
    @Transactional
    @org.springframework.cache.annotation.CacheEvict(cacheNames = {"restaurants", "restaurant"}, allEntries = true)
    public AdminRestaurantResponse updateRestaurantStatus(
            UUID restaurantId,
            UpdateRestaurantStatusRequest request) {

        Restaurant restaurant =
                restaurantRepository.findById(restaurantId)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Restaurant not found"
                                ));

        restaurant.setStatus(request.getStatus());

        return mapRestaurant(
                restaurantRepository.save(restaurant)
        );
    }

    private AdminUserResponse mapUser(User user) {

        return new AdminUserResponse(
                user.getId(),
                user.getFirstName(),
                user.getLastName(),
                user.getEmail(),
                user.getPhone(),
                user.getRole(),
                user.getStatus()
        );
    }

    private AdminRestaurantResponse mapRestaurant(
            Restaurant restaurant) {

        User owner = restaurant.getOwner();

        String ownerName =
                owner.getFirstName()
                        + " "
                        + owner.getLastName();

        return new AdminRestaurantResponse(
                restaurant.getId(),
                restaurant.getName(),
                restaurant.getCity(),
                restaurant.getState(),
                restaurant.getPhone(),
                restaurant.getStatus(),
                owner.getId(),
                ownerName,
                owner.getEmail()
        );
    }
}