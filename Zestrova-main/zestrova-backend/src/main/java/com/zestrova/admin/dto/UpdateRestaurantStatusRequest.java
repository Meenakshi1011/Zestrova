package com.zestrova.admin.dto;

import com.zestrova.restaurant.entity.RestaurantStatus;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UpdateRestaurantStatusRequest {

    @NotNull(message = "Restaurant status is required")
    private RestaurantStatus status;
}