package com.eup.dependency_analyzer.dto;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
public class AnalyzeBatchResponse {

    private int totalDependencies;
    private int dependenciesWithFinding;
    private int totalFindings;
    private List<AnalyzeDependencyResponse> results;
}
