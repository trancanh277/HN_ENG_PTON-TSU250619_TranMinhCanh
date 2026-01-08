package com.example.hn_eng_tsuptonjv250619_tranminhcanh.controller;

import com.example.hn_eng_tsuptonjv250619_tranminhcanh.model.dto.BuildingDTO;
import com.example.hn_eng_tsuptonjv250619_tranminhcanh.model.dto.DataResponse;
import com.example.hn_eng_tsuptonjv250619_tranminhcanh.model.entity.Building;
import com.example.hn_eng_tsuptonjv250619_tranminhcanh.service.BuildingService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import static org.springframework.data.jpa.domain.AbstractPersistable_.id;

@RestController
@RequestMapping("/api/buildings")
public class BuildingController {
    @Autowired
    private BuildingService buildingService;

    @GetMapping
    public ResponseEntity<DataResponse<Page<Building>>> getAllBuilding(
            @RequestParam(name = "page", defaultValue = "0") int page,
            @RequestParam(name = "size", defaultValue = "5") int size,
            @RequestParam(name = "buildingName", required = false) String buildingName,
            @RequestParam(name = "status", required = false) Byte status
    ){
        return buildingService.getAllBuilding((PageRequest.of(page, size)), buildingName, status);
    }

    @PostMapping("/add")
    public ResponseEntity<DataResponse<?>> addBuilding(@Valid @ModelAttribute BuildingDTO buildingDTO){
        return buildingService.addBuilding(buildingDTO);
    }
    @PutMapping("/edit/{id}")
    public ResponseEntity<DataResponse<?>> editBuilding(@Valid @RequestBody BuildingDTO buildingDTO, @PathVariable Long id){
        return buildingService.updateBuilding(id,buildingDTO);
    }
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<DataResponse<String>> deleteBuilding(@PathVariable Long id){
        return buildingService.deleteBuilding(id);
    }
    @GetMapping("/search")
    public ResponseEntity<DataResponse<Page<Building>>> searchBuilding(
            @RequestParam(name = "page", defaultValue = "0") int page,
            @RequestParam(name = "size", defaultValue = "5") int size,
            @RequestParam(name = "buildingName", required = false) String buildingName,
            @RequestParam(name = "status", required = false) Byte status
    ){
        return buildingService.getAllBuilding((PageRequest.of(page, size)), buildingName, status);
    }

}
