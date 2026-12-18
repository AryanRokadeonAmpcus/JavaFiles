package com.aryan.indiangold.dto;

import com.aryan.indiangold.entity.GoldPurity;

import java.math.BigDecimal;

public record CreateGoldRequest(
        String itemCode,
        String itemName,
        GoldPurity purity,
        BigDecimal grossWeight,
        BigDecimal stoneWeight,
        BigDecimal purchaseRatePerGram,
        Boolean active
) {}

