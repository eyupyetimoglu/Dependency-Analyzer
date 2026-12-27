package com.eup.dependency_analyzer.service;

import com.eup.dependency_analyzer.dto.AnalyzeDependencyRequest;
import com.eup.dependency_analyzer.dto.AnalyzeDependencyResponse;
import org.springframework.stereotype.Service;

@Service
public class DependencyService {

    public AnalyzeDependencyResponse  analyze(AnalyzeDependencyRequest request){
        String coordinates = String.join(":",request.getGroupId(),request.getArtifactId(),request.getVersion());
        return new AnalyzeDependencyResponse(coordinates) ;
    }
}
