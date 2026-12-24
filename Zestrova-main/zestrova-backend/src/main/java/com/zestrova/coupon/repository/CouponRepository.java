package com.zestrova.coupon.repository;

import com.zestrova.coupon.entity.Coupon;
import com.zestrova.coupon.entity.CouponStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface CouponRepository extends JpaRepository<Coupon, UUID> {

    Optional<Coupon> findByCodeIgnoreCase(String code);

    boolean existsByCodeIgnoreCase(String code);

    long countByStatus(CouponStatus status);
}