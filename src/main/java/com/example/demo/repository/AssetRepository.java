package com.example.demo.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.entity.Asset;

public interface AssetRepository extends JpaRepository<Asset, Long> {

    long countByAssetStatus(String assetStatus);

    long countByConditionStatus(String conditionStatus);

    Optional<Asset> findByAssetCodeIgnoreCase(String assetCode);

    Optional<Asset> findBySerialNumberIgnoreCase(String serialNumber);
}