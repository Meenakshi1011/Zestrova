package com.zestrova.delivery.dto;

import com.zestrova.delivery.entity.DeliveryPartnerStatus;
import com.zestrova.delivery.entity.VehicleType;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.UUID;

@Getter
@AllArgsConstructor
public class DeliveryPartnerResponse {

    private UUID deliveryPartnerId;
    private UUID userId;
    private String fullName;
    private String phone;
    private VehicleType vehicleType;
    private String vehicleNumber;
    private DeliveryPartnerStatus status;
}