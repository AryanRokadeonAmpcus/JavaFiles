package com.aryan.indiangold.entity;

import com.aryan.indiangold.entity.GoldPurity;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.UUID;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity
@Table(name = "AmpcusGold")
public class GoldEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID goldId;

    @Column(name = "item_code",
            nullable = false,
            unique = true,
            length = 30)
    private String itemCode;

    @Column(name = "item_name",
            nullable = false,
            length = 100)
    private String itemName;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    private GoldPurity purity;

    @Column(name = "gross_weight",
            nullable = false,
            precision = 12,
            scale = 3)
    private BigDecimal grossWeight;

    @Column(name = "stone_weight",
            nullable = false,
            precision = 12,
            scale = 3)
    private BigDecimal stoneWeight;

    @Column(name = "purches_rate_per_gram",
            nullable = false,
            precision = 14,
            scale = 2)
    private BigDecimal purchesRatePerGram;

    @Column(nullable = false)
    private Boolean active = true;

    @Transient
    public BigDecimal getNetWeight() {
        if (grossWeight == null || stoneWeight == null) {
            return BigDecimal.ZERO;
        }
        return grossWeight.subtract(stoneWeight);
    }
}
