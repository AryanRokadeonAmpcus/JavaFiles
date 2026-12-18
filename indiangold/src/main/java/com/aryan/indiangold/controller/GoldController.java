package com.aryan.indiangold.controller;

import com.aryan.indiangold.dto.CreateGoldRequest;
import com.aryan.indiangold.dto.GoldResponse;
import com.aryan.indiangold.dto.GoldSearchRequest;
import com.aryan.indiangold.dto.UpdateGoldRequest;
import com.aryan.indiangold.service.GoldService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/Ampcus/Gold")
public class GoldController {

    private final GoldService goldService;

    public GoldController(GoldService goldService) {
        this.goldService = goldService;
    }

    @PostMapping("/createGold")
    public GoldResponse createGold(@RequestBody CreateGoldRequest request) {
        return goldService.createGold(request);
    }

    @GetMapping("/getAllGold")
    public List<GoldResponse> getAllGold() {
        return goldService.getAllGold();
    }

    @GetMapping("/getGoldByUUID")
    public GoldResponse getGoldByUUID(@RequestParam UUID goldId) {
        return goldService.getGoldByUUID(goldId);
    }

    @GetMapping("/getGoldByCode")
    public GoldResponse getGoldByCode(@RequestParam String itemCode) {
        return goldService.getGoldByCode(itemCode);
    }

    @PutMapping("/updateGold")
    public GoldResponse updateGold(
            @RequestParam String itemCode,
            @RequestBody UpdateGoldRequest request) {
        return goldService.updateGold(itemCode,request);
    }

    @DeleteMapping("/deleteGold")
    public void deleteGold(@RequestParam String itemCode) {
        goldService.deleteGoldByCode(itemCode);
    }
    @GetMapping("/search")
    public List<GoldResponse> searchGold(@ModelAttribute  GoldSearchRequest  request) {
        return goldService.searchGold(request);
    }
}