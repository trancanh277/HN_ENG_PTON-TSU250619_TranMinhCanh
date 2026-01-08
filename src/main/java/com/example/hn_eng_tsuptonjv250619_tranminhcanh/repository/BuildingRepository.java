package com.example.hn_eng_tsuptonjv250619_tranminhcanh.repository;

import com.example.hn_eng_tsuptonjv250619_tranminhcanh.model.entity.Building;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface BuildingRepository extends JpaRepository<Building, Long> {
    @Query("select b from Building b where " +
    "(:buildingName is null or b.buildingName like %:buildingName%) and " +
    "(:status is null or b.status = :status)")
    Page<Building> findByBuildingNameOrStatus(@Param("buildingName") String buildingName,
                                             @Param("status") Byte status,
                                             Pageable pageable);
}
