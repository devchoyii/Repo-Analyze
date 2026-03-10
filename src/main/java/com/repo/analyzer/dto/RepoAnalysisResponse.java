package com.repo.analyzer.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RepoAnalysisResponse {
   
    private String language;
    private String framework;
    private String buildTool;
    private String architecture;
}
