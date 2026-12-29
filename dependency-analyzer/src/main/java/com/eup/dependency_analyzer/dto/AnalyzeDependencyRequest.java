package com.eup.dependency_analyzer.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class AnalyzeDependencyRequest {
    @NotBlank(message = "groupId must not be blank")
    private String groupId;
    @NotBlank(message = "artifactId must not be blank")
    private String artifactId;
    @NotBlank(message = "version must not be blank")
    private String version;

}
