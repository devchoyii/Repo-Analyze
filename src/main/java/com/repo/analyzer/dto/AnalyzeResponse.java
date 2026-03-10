package com.repo.analyzer.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AnalyzeResponse {
    
    private RepoAnalysisResponse repo;

    private CodeReviewResponse review;
    
}
