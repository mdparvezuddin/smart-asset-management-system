package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.entity.Asset;
import com.example.demo.entity.MaintenanceRequest;

public interface MaintenanceRequestRepository extends JpaRepository<MaintenanceRequest, Long> {

    boolean existsByAssetAndMaintenanceStatus(Asset asset, String maintenanceStatus);
}