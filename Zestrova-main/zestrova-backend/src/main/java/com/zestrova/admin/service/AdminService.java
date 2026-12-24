package com.zestrova.admin.service;

import com.zestrova.admin.dto.AdminRestaurantResponse;
import com.zestrova.admin.dto.AdminUserResponse;
import com.zestrova.admin.dto.UpdateRestaurantStatusRequest;
import com.zestrova.admin.dto.UpdateUserStatusRequest;

import java.util.List;
import java.util.UUID;

public interface AdminService {

    List<AdminUserResponse> getAllUsers();

    AdminUserResponse updateUserStatus(
            UUID userId,
            UpdateUserStatusRequest request
    );

    List<AdminRestaurantResponse> getAllRestaurants();

    AdminRestaurantResponse updateRestaurantStatus(
            UUID restaurantId,
            UpdateRestaurantStatusRequest request
    );
}