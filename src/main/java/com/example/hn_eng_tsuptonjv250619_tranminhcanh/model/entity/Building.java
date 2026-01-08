package com.example.hn_eng_tsuptonjv250619_tranminhcanh.model.entity;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.sql.Date;
import java.time.LocalDate;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
@Entity
@Table(name = "buildingDB")
public class Building {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "building_name", length = 100, unique = true, nullable = false)
    private String buildingName;
    @Column(name = "building_area", nullable = false)
    private Double buildingArea;
    @Column(name = "area_unit", length = 10, nullable = false)
    private String areaUnit;
    @Column(name = "start_date", nullable = false)
    private LocalDate startDate;
    @Column(name = "time", length = 10, nullable = false)
    private int time;
    @Column(name = "time_unit", length = 10, nullable = false)
    private String timeUnit;
    @Column(name = "design", length = 255, nullable = false)
    private String design;
    @Column(name = "content", length = 255, nullable = false)
    private String content;
    @Column(name = "status", nullable = false)
    private Byte status = 1;



}
