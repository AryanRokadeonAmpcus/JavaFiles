package com.aryan.indiangold.dto;

import com.aryan.indiangold.entity.GoldPurity;

import java.math.BigDecimal;
import java.util.UUID;

public record GoldResponse(
        UUID goldId,
        String itemCode,
        String itemName,
        GoldPurity purity,
        BigDecimal grossWeight,
        BigDecimal stoneWeight,
        BigDecimal netWeight,
        BigDecimal purchaseRatePerGram,
        Boolean active
) {}

