package com.example.hn_eng_tsuptonjv250619_tranminhcanh.service;

import com.example.hn_eng_tsuptonjv250619_tranminhcanh.model.dto.BuildingDTO;
import com.example.hn_eng_tsuptonjv250619_tranminhcanh.model.dto.DataResponse;
import com.example.hn_eng_tsuptonjv250619_tranminhcanh.model.entity.Building;
import com.example.hn_eng_tsuptonjv250619_tranminhcanh.repository.BuildingRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
public class BuildingService {
    @Autowired
    private CloudinaryService cloudinaryService;
    @Autowired
    private BuildingRepository buildingRepository;

    public ResponseEntity<DataResponse<Page<Building>>> getAllBuilding(Pageable pageable, String buildingName, Byte status){
        Page<Building> buildingPage = buildingRepository.findByBuildingNameOrStatus(buildingName, status, pageable);
        DataResponse<Page<Building>> dataResponse = DataResponse
                .<Page<Building>>builder()
                .success(true)
                .data(buildingPage)
                .message("Get all building successfully")
                .HttpStatus(200)
                .error(null)
                .build();
        return ResponseEntity.ok(dataResponse);
    }

    public ResponseEntity<DataResponse<?>> addBuilding(BuildingDTO buildingDTO){
        Building building = convertBuildingDTOToBuilding(buildingDTO);
        String urlImage = cloudinaryService.upload(buildingDTO.getDesignImage());
        building.setDesign(urlImage);
        Building newBuilding = buildingRepository.save(building);
        DataResponse<Building> dataResponse = DataResponse
                .<Building>builder()
                .success(true)
                .data(newBuilding)
                .message("Add building successfully")
                .HttpStatus(201)
                .error(null)
                .build();
        return  new ResponseEntity<>(dataResponse,  HttpStatus.CREATED);
    }
    public Building findBuildingById(Long id){
        return buildingRepository.findById(id).orElseThrow(() -> new RuntimeException("Building not found with id: " + id));
    }

    public ResponseEntity<DataResponse<?>> updateBuilding(Long id, BuildingDTO buildingDTO){
        Building oldBuilding = findBuildingById(id);
        if(buildingDTO!= null) {
            Building building = convertBuildingDTOToBuilding(buildingDTO);
            building.setId(oldBuilding.getId());
            if (buildingDTO.getDesignImage() == null && !buildingDTO.getDesignImage().isEmpty()) {
                String urlImage = cloudinaryService.upload(buildingDTO.getDesignImage());
                building.setDesign(urlImage);
            } else {
                building.setDesign(oldBuilding.getDesign());
            }

            try {
                Building updatedBuilding = buildingRepository.save(oldBuilding);
                DataResponse<Building> dataResponse = DataResponse
                        .<Building>builder()
                        .success(true)
                        .data(updatedBuilding)
                        .message("Update building successfully")
                        .HttpStatus(200)
                        .error(null)
                        .build();
                return new ResponseEntity<>(dataResponse, HttpStatus.OK);
            } catch (Exception e) {
                DataResponse<String> dataResponse = DataResponse
                        .<String>builder()
                        .success(false)
                        .data(null)
                        .message("Update building failed")
                        .HttpStatus(400)
                        .error(e.getMessage())
                        .build();
                return new ResponseEntity<>(dataResponse, HttpStatus.BAD_REQUEST);
            }
        }
        DataResponse<String> dataResponse = DataResponse
                .<String>builder()
                .success(false)
                .data(null)
                .message("Update building failed")
                .HttpStatus(404)
                .error("Building not found")
                .build();
        return new ResponseEntity<>(dataResponse, HttpStatus.NOT_FOUND);
    }

    public ResponseEntity<DataResponse<String>> deleteBuilding(Long id){
        Building building = findBuildingById(id);
        if (building != null) {
            try{
                buildingRepository.delete(building);
                DataResponse<String> dataResponse = DataResponse
                        .<String>builder()
                        .success(true)
                        .data("Delete building successfully")
                        .message("Delete building successfully")
                        .HttpStatus(200)
                        .error(null)
                        .build();
                return new ResponseEntity<>(dataResponse, HttpStatus.OK);
            } catch (Exception e){
                DataResponse<String> dataResponse = DataResponse
                        .<String>builder()
                        .success(false)
                        .data(null)
                        .message("Delete building failed")
                        .HttpStatus(400)
                        .error(e.getMessage())
                        .build();
                return new ResponseEntity<>(dataResponse, HttpStatus.BAD_REQUEST);
            }
        }else {
            DataResponse<String> dataResponse = DataResponse
                    .<String>builder()
                    .success(false)
                    .data(null)
                    .message("Delete building failed")
                    .HttpStatus(404)
                    .error("Building not found")
                    .build();
            return new ResponseEntity<>(dataResponse, HttpStatus.NOT_FOUND);
        }
    }

    public Building convertBuildingDTOToBuilding(BuildingDTO buildingDTO){
        String designImageUrl = null;
        if(buildingDTO.getDesignImage() != null && !buildingDTO.getDesignImage().isEmpty()){
            designImageUrl = cloudinaryService.upload(buildingDTO.getDesignImage());
        }
        return Building.builder()
                .buildingName(buildingDTO.getBuildingName())
                .buildingArea(buildingDTO.getBuildingArea())
                .areaUnit(buildingDTO.getAreaUnit())
                .startDate(buildingDTO.getStartDate())
                .time(buildingDTO.getTime())
                .timeUnit(buildingDTO.getTimeUnit())
                .design(designImageUrl)
                .content(buildingDTO.getContent())
                .status(buildingDTO.getStatus())
                .build();
    }
}
