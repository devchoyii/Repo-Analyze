package com.repo.analyzer.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.repo.analyzer.dto.AnalyzeRequest;
import com.repo.analyzer.dto.CodeReviewResponse;
import com.repo.analyzer.service.AiService;
import com.repo.analyzer.service.CodeReaderService;
import com.repo.analyzer.service.GithubService;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
public class AnalyzerController {

    private final GithubService githubService;
    private final CodeReaderService codeReaderService;
    private final AiService aiService;
    
    @PostMapping("/analyze")
    public CodeReviewResponse analyze(@RequestBody AnalyzeRequest request) {
        
        String repoPath = githubService.cloneRepo(request.getRepoUrl());

        var files = codeReaderService.findJavaFiles(repoPath);
        
        String code = codeReaderService.readCode(files);

        return aiService.analyzeCode(code);
    }
    
    
}
