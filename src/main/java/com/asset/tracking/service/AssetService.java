package com.asset.tracking.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.asset.tracking.entity.Asset;
import com.asset.tracking.exception.AssetNotFoundException;
import com.asset.tracking.repository.AssetRepository;

@Service
public class AssetService {

    private final AssetRepository assetRepository;

    public AssetService(AssetRepository assetRepository) {
        this.assetRepository = assetRepository;
    }

    public Asset createAsset(Asset asset) {
        return assetRepository.save(asset);
    }

    public List<Asset> getAllAssets() {
        return assetRepository.findByDeletedFalse();
    }

    public Asset getAssetById(Long id) {
        return assetRepository.findById(id)
                .filter(asset -> !asset.isDeleted())
                .orElseThrow(() -> new AssetNotFoundException("Asset not found with id: " + id));
    }

    public Asset updateAsset(Long id, Asset updated) {
        Asset asset = getAssetById(id);
        updateAssetFields(asset, updated);
        return assetRepository.save(asset);
    }

    public void deleteAsset(Long id) {
        Asset asset = getAssetById(id);
        asset.setDeleted(true);
        assetRepository.save(asset);
    }

    private void updateAssetFields(Asset asset, Asset updated) {
        if (updated.getName() != null)
            asset.setName(updated.getName());
        if (updated.getType() != null)
            asset.setType(updated.getType());
        if (updated.getStatus() != null)
            asset.setStatus(updated.getStatus());
    }
}
