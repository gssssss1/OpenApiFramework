package com.ai.framework.core;

import java.util.List;
import java.util.Map;

public class ModerationResponse {
    private String id;
    private String model;
    private List<ModerationResult> results;
    
    public ModerationResponse() {}
    
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getModel() { return model; }
    public void setModel(String model) { this.model = model; }
    public List<ModerationResult> getResults() { return results; }
    public void setResults(List<ModerationResult> results) { this.results = results; }
    
    public static class ModerationResult {
        private boolean flagged;
        private Map<String, Boolean> categories;
        private Map<String, Double> categoryScores;
        
        public boolean isFlagged() { return flagged; }
        public void setFlagged(boolean flagged) { this.flagged = flagged; }
        public Map<String, Boolean> getCategories() { return categories; }
        public void setCategories(Map<String, Boolean> categories) { this.categories = categories; }
        public Map<String, Double> getCategoryScores() { return categoryScores; }
        public void setCategoryScores(Map<String, Double> categoryScores) { this.categoryScores = categoryScores; }
    }
}