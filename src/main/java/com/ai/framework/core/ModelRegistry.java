package com.ai.framework.core;

import java.util.List;
import java.util.Optional;

/**
 * Registry of available models for a provider
 */
public class ModelRegistry {
    
    private final List<ModelInfo> models;
    
    public ModelRegistry(List<ModelInfo> models) {
        this.models = models;
    }
    
    public List<ModelInfo> getModels() {
        return models;
    }
    
    public Optional<ModelInfo> getModel(String modelId) {
        return models.stream()
            .filter(model -> model.getId().equals(modelId))
            .findFirst();
    }
    
    public List<ModelInfo> getModelsByCapability(String capability) {
        return models.stream()
            .filter(model -> model.getCapabilities().contains(capability))
            .toList();
    }
}