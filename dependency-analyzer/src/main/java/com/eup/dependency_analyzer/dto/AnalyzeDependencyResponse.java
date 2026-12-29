package com.eup.dependency_analyzer.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class AnalyzeDependencyResponse {
    private String coordinates;
    private List<VulnerabilityResponse> vulnerabilities;

}
