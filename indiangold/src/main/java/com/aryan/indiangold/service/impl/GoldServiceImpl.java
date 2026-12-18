package com.aryan.indiangold.service.impl;

import com.aryan.indiangold.service.GoldService;
import com.aryan.indiangold.dto.CreateGoldRequest;
import com.aryan.indiangold.dto.GoldResponse;
import com.aryan.indiangold.dto.GoldSearchRequest;
import com.aryan.indiangold.dto.UpdateGoldRequest;
import com.aryan.indiangold.entity.GoldEntity;
import com.aryan.indiangold.repository.GoldRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


import java.util.List;
import java.util.UUID;

@Service
public class GoldServiceImpl implements GoldService {
    private final GoldRepository goldRepository;

    public GoldServiceImpl(GoldRepository goldRepository) {
        this.goldRepository = goldRepository;
    }


    @Override
    @Transactional
    public GoldResponse  createGold(CreateGoldRequest request) {
        if (request == null) {
            throw new IllegalArgumentException("Gold request is required");
        }
        if (request.itemCode() == null || request.itemCode().isBlank()) {
            throw new IllegalArgumentException("Item code is required");
        }
        if (goldRepository.existsByItemCode(request.itemCode().trim())) {
            throw new IllegalArgumentException("Item code already exists");
        }

        GoldEntity goldEntity = new GoldEntity();

        goldEntity.setItemCode(request.itemCode().trim());
        goldEntity.setItemName(request.itemName());
        goldEntity.setPurity(request.purity());
        goldEntity.setGrossWeight(request.grossWeight());
        goldEntity.setStoneWeight(request.stoneWeight());
        goldEntity.setPurchesRatePerGram(request.purchaseRatePerGram());
        goldEntity.setActive(request.active() == null ? true : request.active());

        GoldEntity savedGold = goldRepository.save(goldEntity);
        return mapToResponse(savedGold);
    }

    @Override
    @Transactional(readOnly = true)
    public List<GoldResponse> getAllGold() {
        return goldRepository.findAll()
                .stream()
                .map(goldEntity -> this.mapToResponse(goldEntity))
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public GoldResponse getGoldByUUID(UUID goldId) {
        GoldEntity gold=goldRepository.findById(goldId)
                .orElseThrow(()
                        -> new RuntimeException("Invalid UUID"));
        return mapToResponse(gold);
    }
    @Override
    @Transactional(readOnly = true)
    public GoldResponse  getGoldByCode(String itemCode) {
        GoldEntity gold = goldRepository.findByItemCode(itemCode)
                .orElseThrow(()
                        -> new RuntimeException("Gold item not found"));
        return mapToResponse(gold);
    }

    @Override
    @Transactional
    public GoldResponse  updateGold(String itemCode, UpdateGoldRequest request) {
        if (itemCode == null || itemCode.isBlank()) {
            throw new IllegalArgumentException("Item code is required");
        }
        if (request == null) {
            throw new IllegalArgumentException("Gold request is required");
        }
        GoldEntity goldEntity = goldRepository.findByItemCode(itemCode)
                .orElseThrow(()
                        -> new RuntimeException("Gold item not found"));

        goldEntity.setItemName(request.itemName());
        goldEntity.setPurity(request.purity());
        goldEntity.setGrossWeight(request.grossWeight());
        goldEntity.setStoneWeight(request.stoneWeight());
        goldEntity.setPurchesRatePerGram(request.purchaseRatePerGram());

        GoldEntity updatedGold = goldRepository.save(goldEntity);
        return mapToResponse(updatedGold);
    }

    @Override
    @Transactional
    public void deleteGoldByCode(String itemCode) {
        GoldEntity gold = goldRepository.findByItemCode(itemCode)
                .orElseThrow(()
                        -> new RuntimeException("Gold item not found"));
        goldRepository.delete(gold);
    }

    @Override
    @Transactional
    public List<GoldResponse> searchGold(GoldSearchRequest request) {
        String itemCode = request.itemCode();
        String itemName = request.itemName();

        itemName = normalize(itemName);
        itemCode = normalize(itemCode);

        List<GoldEntity> goldList = goldRepository.searchGold(
                request.goldId(),
                itemCode,
                itemName,
                request.purity(),
                request.grossWeight(),
                request.stoneWeight(),
                request.purchesRatePerGram(),
                request.active()
        );
        return goldList.stream()
                .map(this::mapToResponse)
                .toList();
    }

    private String normalize(String value) {
        return value == null || value.isBlank() ? null : value.trim();
    }

    private GoldResponse mapToResponse(GoldEntity gold) {
        return new GoldResponse(
                gold.getGoldId(),
                gold.getItemCode(),
                gold.getItemName(),
                gold.getPurity(),
                gold.getGrossWeight(),
                gold.getStoneWeight(),
                gold.getNetWeight(),
                gold.getPurchesRatePerGram(),
                gold.getActive()
        );
    }
}
