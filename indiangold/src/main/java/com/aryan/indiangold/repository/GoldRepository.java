package com.aryan.indiangold.repository;


import com.aryan.indiangold.entity.GoldEntity;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import com.aryan.indiangold.entity.GoldPurity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface GoldRepository extends JpaRepository<GoldEntity, UUID> {

    //@Query(value = "SELECT * FROM AmpcusGold WHERE item_code = :item_code", nativeQuery = true)
    //Optional<GoldEntity> getGoldByCode(@Param("item_code") String item_code);
    // @Query
    //GoldEntity findByItemCode(String item_code);
    Optional<GoldEntity> findByItemCode(String itemCode);

    boolean existsByItemCode(String itemCode);

    @Query("""
     SELECT g FROM GoldEntity g
            WHERE (:goldId IS NULL OR g.goldId = :goldId)
    
            AND (:itemCode IS NULL OR
                 LOWER(g.itemCode) LIKE
                 LOWER(CONCAT('%', :itemCode, '%')))
    
            AND (:itemName IS NULL OR
                 LOWER(g.itemName) LIKE
                 LOWER(CONCAT('%', :itemName, '%')))
    
            AND (:purity IS NULL OR g.purity = :purity)
    
            AND (:grossWeight IS NULL OR
                 g.grossWeight = :grossWeight)
    
            AND (:stoneWeight IS NULL OR
                 g.stoneWeight = :stoneWeight)
    
            AND (:purchaseRate IS NULL OR
                 g.purchesRatePerGram = :purchaseRate)
    
            AND (:active IS NULL OR g.active = :active)
""")
    List<GoldEntity> searchGold(

            @Param("goldId") UUID goldId,

            @Param("itemCode") String itemCode,

            @Param("itemName") String itemName,

            @Param("purity") GoldPurity purity,

            @Param("grossWeight") BigDecimal grossWeight,

            @Param("stoneWeight") BigDecimal stoneWeight,

            @Param("purchaseRate") BigDecimal purchaseRate,

            @Param("active") Boolean active
    );
}
