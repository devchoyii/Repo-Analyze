package com.repo.analyzer.dto;

import java.util.List;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CodeReviewResponse {
    
    private String summary;
    private List<String> issues;
    private List<String> suggestions;
    private List<String> questions;
}
