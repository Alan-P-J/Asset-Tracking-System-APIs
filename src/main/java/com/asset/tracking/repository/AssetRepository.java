package com.asset.tracking.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.asset.tracking.entity.Asset;

@Repository
public interface AssetRepository extends JpaRepository<Asset, Long> {

    @Query(value = "SELECT * FROM assets WHERE id = :id", nativeQuery = true)
    Asset getAssetById(@Param("id") Long id);

    List<Asset> findByDeletedFalse();

    Asset findByIdAndDeletedFalse(Long id);

}
