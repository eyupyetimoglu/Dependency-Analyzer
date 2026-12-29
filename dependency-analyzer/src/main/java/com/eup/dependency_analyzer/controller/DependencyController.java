package com.eup.dependency_analyzer.controller;

import com.eup.dependency_analyzer.dto.AnalyzeDependencyRequest;
import com.eup.dependency_analyzer.dto.AnalyzeDependencyResponse;
import com.eup.dependency_analyzer.service.DependencyService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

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
}
