package com.aryan.indiangold.service;

import com.aryan.indiangold.dto.CreateGoldRequest;
import com.aryan.indiangold.dto.GoldResponse;
import com.aryan.indiangold.dto.GoldSearchRequest;
import com.aryan.indiangold.dto.UpdateGoldRequest;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface GoldService {

    GoldResponse  createGold(CreateGoldRequest request);
    List<GoldResponse> getAllGold();
    GoldResponse getGoldByUUID(UUID goldId);
    GoldResponse  getGoldByCode(String itemCode);
    //GoldEntity getGoldByName(String itemName);
    GoldResponse  updateGold(String itemCode, UpdateGoldRequest request);
    void deleteGoldByCode(String itemCode);
    List<GoldResponse> searchGold(GoldSearchRequest request);
}
