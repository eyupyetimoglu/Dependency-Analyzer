package com.eup.dependency_analyzer.controller;

import com.eup.dependency_analyzer.dto.AnalyzeBatchRequest;
import com.eup.dependency_analyzer.dto.AnalyzeBatchResponse;
import com.eup.dependency_analyzer.dto.AnalyzeDependencyRequest;
import com.eup.dependency_analyzer.dto.AnalyzeDependencyResponse;
import com.eup.dependency_analyzer.service.DependencyService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/dependency")
public class DependencyController {

    private final DependencyService dependencyService;

    public DependencyController(DependencyService dependencyService) {
        this.dependencyService = dependencyService;
    }

    @PostMapping("/analyze")
    public AnalyzeDependencyResponse informationControl(@Valid @RequestBody AnalyzeDependencyRequest analyzeDependencyRequest){
        return dependencyService.analyze(analyzeDependencyRequest);
    }

    @PostMapping("/analyze-batch")
    public AnalyzeBatchResponse analyzeBatch(@Valid @RequestBody AnalyzeBatchRequest request){
        return dependencyService.analyzeBatch(request);
    }
}
